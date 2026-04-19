package org.javalord.sec08;

import org.javalord.sec08.aggregator.AggregatorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

public class Lec06AllOf {

    private static final Logger log = LoggerFactory.getLogger(Lec06AllOf.class.getName());

     static void main(String[] args) throws ExecutionException, InterruptedException {
        var executor = Executors.newVirtualThreadPerTaskExecutor();
        var aggregator = new AggregatorService(executor);

        var futures = IntStream
                .rangeClosed(1, 50)
                .mapToObj(id -> CompletableFuture.supplyAsync(() -> aggregator.getProductDto(id)))
                .toList();

        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        var list = futures
                .stream()
                .map(CompletableFuture::join)
                .toList();

        list.forEach(v -> log.info(v.toString()));

        log.info("ending...");
    }
}
