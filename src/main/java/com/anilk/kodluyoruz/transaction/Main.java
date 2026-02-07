package com.anilk.kodluyoruz.transaction;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        purchaseBook();
    }

    private static void purchaseBook() {
        var cfg = BookstoreConfiguration.class;
        try (var context = new AnnotationConfigApplicationContext(cfg)) {
            var bookShop = context.getBean(BookShop.class);
            bookShop.purchase("0001", "user1");
        }
    }
}