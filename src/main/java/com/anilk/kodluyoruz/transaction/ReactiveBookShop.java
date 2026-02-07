package com.anilk.kodluyoruz.transaction;

import reactor.core.publisher.Mono;

public interface ReactiveBookShop {
    Mono<Void> purchase(String isbn, String username);

}
