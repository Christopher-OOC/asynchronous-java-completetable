package org.javalord.sec09;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class Lec01ThreadLocal {

    private static final Logger log = LoggerFactory.getLogger(Lec01ThreadLocal.class.getName());
    private static final ThreadLocal<String> SESSION_TOKEN = new InheritableThreadLocal<>();

    static void main(String[] args) {

    }

    public static void processIncomingRequest() {
        authenticate();
        controller();
    }

    private static void authenticate() {
        var token = UUID.randomUUID().toString();
        log.info("authenticate() token={}", token);
        SESSION_TOKEN.set(token);
    }

    private static void controller() {
        log.info("controller() token={}", SESSION_TOKEN.get());
        service();
    }

    private static void service() {
        log.info("service token={}", SESSION_TOKEN.get());
        callExternalService();
    }

    private static void callExternalService() {
        log.info("callExternalService() token={}", SESSION_TOKEN.get());
    }
}
