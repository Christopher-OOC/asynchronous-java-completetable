package org.javalord.sec08;

import org.javalord.sec08.aggregator.AggregatorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;

public class Lec05AggregatorDemo {

    private static final Logger log = LoggerFactory.getLogger(Lec05AggregatorDemo.class);

    static void main(String[] args) throws ExecutionException, InterruptedException {
        var executor = Executors.newVirtualThreadPerTaskExecutor();
        var aggregator = new AggregatorService(executor);

        log.info("Product = {}", aggregator.getProductDto(59));
    }
}
