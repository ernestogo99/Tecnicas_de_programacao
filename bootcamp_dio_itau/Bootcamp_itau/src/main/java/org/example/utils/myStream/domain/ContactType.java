package org.example.utils.myStream.domain;

public enum ContactType {
    EMAIL("email"),
    PHONE("phone");

    private final String description;

    ContactType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
