package org.javalord.sec03;

import org.javalord.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.CountDownLatch;

public class CPUTaskDemo {

    private static final Logger log = LoggerFactory.getLogger(CPUTaskDemo.class);
    private static final int TASKS_COUNT = 2 * Runtime.getRuntime().availableProcessors();

    static void main(String[] args) throws InterruptedException {
        demo(Thread.ofPlatform());
    }

    private static void demo(Thread.Builder builder) throws InterruptedException {
        var latch = new CountDownLatch(TASKS_COUNT);
        for (int i = 1; i <= TASKS_COUNT; i++) {
            builder.start(() -> {
                Task.cpuIntensive(45);
                latch.countDown();
            });
        }

        latch.await();
    }

}
