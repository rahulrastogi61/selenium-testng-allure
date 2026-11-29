package com.example.data;

/** Plain data holders deserialized from JSON (Java records = immutable, no boilerplate). */
public final class Models {
    private Models() {}

    public record User(String username, String password) {}

    public record LoginCase(String description, String username, String password, String expectedError) {
        @Override public String toString() { return description; }
    }

    public record CheckoutCase(String description, String firstName, String lastName, String postalCode,
                               String expectedError) {
        @Override public String toString() { return description; }
    }
}
