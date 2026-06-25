package com.atlassian.platform.requests.domain.model.valueobjects;

public record Justification(String value) {

    public Justification{
        if (value == null || value.isBlank()) throw new IllegalArgumentException("value cannot be null or empty");
        if (value.length() <25 || value.length() > 500) throw new IllegalArgumentException("value can have between 25 and 500 characters");
    }

}
