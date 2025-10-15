package org.HenrikJavaYH.duckpackage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class DuckController {
    private final DuckService duckService;

    @Autowired
    public DuckController(@Qualifier("defaultDuckService") DuckService duckService) {
        this.duckService = duckService;
    }

    @GetMapping("/duck")
    public Mono<ResponseEntity<Duck>> getRandomDuck() {
        return duckService.getRandomDuck()
                .map(duckJson -> ResponseEntity.ok().body(duckJson))
                .switchIfEmpty(Mono.just(
                        ResponseEntity.badRequest().build()
                ));
    }
}
