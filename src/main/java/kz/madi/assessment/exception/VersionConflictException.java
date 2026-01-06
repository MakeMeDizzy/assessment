package kz.madi.assessment.exception;

import java.util.UUID;

public class VersionConflictException extends RuntimeException {
    public VersionConflictException(UUID messageId,
                                    Long expected,
                                    Long actual){
        super("Version conflict for message: " + messageId + ". Expected=" + expected + ", actual=" + actual);
    }
}
