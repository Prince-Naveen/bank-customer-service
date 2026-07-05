package com.naveen.bank.customer.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public final class CustomerUtil {

    private CustomerUtil() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Generate Customer Number
     * Example: CUST-3F8A9C21
     */
    public static String generateCustomerId() {

        return "CUST-" +
                UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();
    }

    /**
     * Generate UUID
     */
    public static UUID generateUUID() {

        return UUID.randomUUID();
    }

    /**
     * Current Date Time
     */
    public static LocalDateTime currentDateTime() {

        return LocalDateTime.now();
    }

    /**
     * Format Current Date Time
     */
    public static String currentDateTimeAsString() {

        return LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    /**
     * Check Null or Empty
     */
    public static boolean isNullOrEmpty(String value) {

        return value == null || value.trim().isEmpty();
    }

    /**
     * Trim String
     */
    public static String trim(String value) {

        return value == null ? null : value.trim();
    }

}