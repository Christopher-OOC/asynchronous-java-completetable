package org.javalord.sec09;

import org.javalord.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

public class Lec05SuccessOrFailure {

    private static final Logger log = LoggerFactory.getLogger(Lec05SuccessOrFailure.class.getName());

    public static void main(String[] args) {

    }

    private static String getDeltaAirfare() {
        var random = ThreadLocalRandom.current().nextInt(100, 1000);
        log.info("Delta Airfare: {}", random);
        CommonUtils.sleep("Delta", Duration.ofSeconds(1));
        return "Delta Airfare-: " + random;
    }

    private static String getFrontierAirfare() {
        var random = ThreadLocalRandom.current().nextInt(100, 1000);
        log.info("Frontier Airfare: {}", random);
        CommonUtils.sleep("Frontier", Duration.ofSeconds(2));
        return "Frontier Airfare-: " + random;
    }
}
