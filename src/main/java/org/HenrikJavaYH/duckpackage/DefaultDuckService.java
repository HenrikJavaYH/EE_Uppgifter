package org.HenrikJavaYH.duckpackage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service("defaultDuckService")
public class DefaultDuckService implements DuckService {


        private final WebClient webClient;

        @Autowired
        public DefaultDuckService(WebClient webClientDuckBuilder) {
            this.webClient = webClientDuckBuilder;
        }

        @Override
        public Mono<Duck> getRandomDuck() {
            return webClient.get()
                    .uri("/random")
                    .retrieve()
                    .onStatus(
                            httpStatus -> httpStatus.is4xxClientError(),
                            clientResponse -> Mono.error(new RuntimeException("Duck not found!"))
                    )
                    .onStatus(
                            httpStatus -> httpStatus.is5xxServerError(),
                            clientResponse -> Mono.error(new RuntimeException("Server error fetching duck!"))
                    )
                    .bodyToMono(Duck.class);
        }
}
