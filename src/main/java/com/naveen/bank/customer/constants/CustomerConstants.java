package com.naveen.bank.customer.constants;

public final class CustomerConstants {

    private CustomerConstants() {
        throw new IllegalStateException("Utility class");
    }

    /*
     * Application
     */
    public static final String APPLICATION_NAME = "customer-service";
    public static final String API_VERSION = "v1";

    /*
     * Customer ID Prefix
     */
    public static final String CUSTOMER_ID_PREFIX = "CUST";

    /*
     * Customer Status
     */
    public static final String ACTIVE = "ACTIVE";
    public static final String INACTIVE = "INACTIVE";
    public static final String BLOCKED = "BLOCKED";
    public static final String CLOSED = "CLOSED";

    /*
     * Customer Type
     */
    public static final String INDIVIDUAL = "INDIVIDUAL";
    public static final String BUSINESS = "BUSINESS";
    public static final String CORPORATE = "CORPORATE";

    /*
     * Validation Messages
     */
    public static final String CUSTOMER_NOT_FOUND =
            "Customer not found.";

    public static final String CUSTOMER_ALREADY_EXISTS =
            "Customer already exists.";

    public static final String EMAIL_ALREADY_EXISTS =
            "Email already exists.";

    public static final String MOBILE_ALREADY_EXISTS =
            "Mobile number already exists.";

    public static final String PAN_ALREADY_EXISTS =
            "PAN number already exists.";

    public static final String AADHAAR_ALREADY_EXISTS =
            "Aadhaar number already exists.";

    /*
     * Kafka Topics
     */
    public static final String CUSTOMER_CREATED_TOPIC =
            "customer-created";

    public static final String CUSTOMER_UPDATED_TOPIC =
            "customer-updated";

    public static final String CUSTOMER_DELETED_TOPIC =
            "customer-deleted";

    /*
     * API Endpoints
     */
    public static final String CUSTOMER_BASE_URL =
            "/api/v1/customers";

}