package org.javalord.sec07;

import org.javalord.sec07.aggregator.AggregatorService;
import org.javalord.sec07.aggregator.ProductDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.IntStream;

public class Lec04AggregatorDemo {

    private static final Logger log = LoggerFactory.getLogger(Lec04AggregatorDemo.class.getName());

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        var executor = Executors.newVirtualThreadPerTaskExecutor();
        var executorService = Executors.newThreadPerTaskExecutor(Thread.ofVirtual().name("").factory());

        var aggregator = new AggregatorService(executor);

        List<Future<ProductDto>> futures = IntStream
                .range(1, 50)
                .mapToObj(id -> executor.submit(() -> aggregator.getProductDto(id)))
                .toList();

        var list = futures
                .stream()
                .map(Lec04AggregatorDemo::toProductDto)
                .toList();

//        log.info("list of futures: {}", list);
        list.forEach(System.out::println);

        log.info("ending...");
    }

    private static ProductDto toProductDto(Future<ProductDto> future) {
        try {
            return future.get();
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
}
