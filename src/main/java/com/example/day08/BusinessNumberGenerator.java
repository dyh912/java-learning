package com.example.day08;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class BusinessNumberGenerator {

    private static final String INBOUND_PREFIX = "RK";

    private static final String OUTBOUND_PREFIX = "CK";

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMdd");

    private static int inboundSequence = 0;

    private static int outboundSequence = 0;

    private BusinessNumberGenerator() {
        // 工具类不允许创建对象
    }

    public static String generateInboundNumber() {

        inboundSequence++;

        return buildNumber(
                INBOUND_PREFIX,
                inboundSequence
        );
    }

    public static String generateOutboundNumber() {

        outboundSequence++;

        return buildNumber(
                OUTBOUND_PREFIX,
                outboundSequence
        );
    }

    private static String buildNumber(
            String prefix,
            int sequence) {

        String currentDate =
                LocalDate.now().format(DATE_FORMATTER);

        String sequenceText =
                String.format("%04d", sequence);

        return prefix
                + currentDate
                + sequenceText;
    }
}