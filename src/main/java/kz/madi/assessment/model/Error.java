package kz.madi.assessment.model;

import lombok.Getter;

@Getter
public enum Error {
    INTERNAL_SERVER_ERROR("Unexpected error"),
    VERSION_CONFLICT("Version conflict"),
    NOT_FOUND("Not found"),
    BAD_REQUEST("Bad request"),
    ;

    private final String description;

    Error(String description) {
        this.description = description;
    }
}
