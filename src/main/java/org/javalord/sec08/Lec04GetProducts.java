package org.javalord.sec08;

import org.javalord.sec08.externalservice.Client;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.*;

public class Lec04GetProducts {

    private static final Logger log = LoggerFactory.getLogger(Lec04GetProducts.class);

    static void main(String[] args) throws ExecutionException, InterruptedException {

        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            CompletableFuture<String> product1 = CompletableFuture.supplyAsync(() -> Client.getProduct(1), executor);
            CompletableFuture<String> product2 = CompletableFuture.supplyAsync(() -> Client.getProduct(2), executor);
            Future<String> product3 = CompletableFuture.supplyAsync(() -> Client.getProduct(3), executor);

            log.info("product-1: {}", product1.get());
            log.info("product-2: {}", product2.get());
            log.info("product-3: {}", product3.get());
        }
    }
}
