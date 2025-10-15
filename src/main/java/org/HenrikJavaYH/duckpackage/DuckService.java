package org.HenrikJavaYH.duckpackage;

import reactor.core.publisher.Mono;

public interface DuckService {
    Mono<Duck> getRandomDuck();
}
