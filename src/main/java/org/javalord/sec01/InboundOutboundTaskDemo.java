package org.javalord.sec01;

import java.util.concurrent.CountDownLatch;

public class InboundOutboundTaskDemo {

    private static final int MAX_PLATFORM = 5;
    private static final int MAX_VIRTUAL = 5;

    static void main() throws InterruptedException {
        virtualThreadDemo();
    }

    private static void platformThreadDemo1() {
        for (int i = 0; i < MAX_PLATFORM; i++) {
            final int index = i;
            Thread thread = new Thread(() -> Task.isIntensive(index));
            thread.start();
        }
    }

    private static void platformThreadDemo2() {
        Thread.Builder.OfPlatform builder = Thread.ofPlatform().name("chris", 1);

        for (int i = 0; i < MAX_PLATFORM; i++) {
            final int index = i;
            Thread thread = builder.unstarted(() -> Task.isIntensive(index));
            thread.start();
        }
    }

    private static void platformThreadDemo3() {
        Thread.Builder.OfPlatform builder = Thread.ofPlatform().daemon().name("chris", 1);

        for (int i = 0; i < MAX_PLATFORM; i++) {
            final int index = i;
            Thread thread = builder.unstarted(() -> Task.isIntensive(index));
            thread.start();
        }
    }

    private static void platformThreadDemo4() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(MAX_PLATFORM);
        Thread.Builder.OfPlatform builder = Thread
                .ofPlatform()
                .daemon()
                .name("chris", 1);

        for (int i = 0; i < MAX_PLATFORM; i++) {
            final int index = i;
            Thread thread = builder.unstarted(() -> {
                Task.isIntensive(index);
                latch.countDown();
            });
            thread.start();
        }

        latch.await();
    }

    private static void virtualThreadDemo() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(MAX_VIRTUAL);

        Thread.Builder.OfVirtual builder = Thread
                .ofVirtual()
                .name("virtual-", 1);

        for (int i = 0; i < MAX_VIRTUAL; i++) {
            final int index = i;
            Thread thread = builder.unstarted(() -> {
                Task.isIntensive(index);
                latch.countDown();
            });
            thread.start();
        }

        latch.await();
    }
}
