package org.javalord.sec09;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class Lec03ScopedValues {

    private static final Logger log = LoggerFactory.getLogger(Lec03ScopedValues.class.getName());
    private static final ScopedValue<String> SESSION_TOKEN = ScopedValue.newInstance();

    static void main(String[] args) {

        processIncomingRequest();
    }

    public static void processIncomingRequest() {
        var token = authenticate();
        ScopedValue.where(SESSION_TOKEN, authenticate()).run(Lec03ScopedValues::controller);
        ScopedValue.where(SESSION_TOKEN, authenticate()).run(Lec03ScopedValues::controller);
    }

    private static String authenticate() {
        var token = UUID.randomUUID().toString();
        log.info("authenticate() token={}", token);

        return token;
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
