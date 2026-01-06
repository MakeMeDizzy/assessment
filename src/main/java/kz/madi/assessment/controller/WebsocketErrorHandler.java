package kz.madi.assessment.controller;

import kz.madi.assessment.dto.ErrorResponse;
import kz.madi.assessment.exception.NotFoundException;
import kz.madi.assessment.exception.VersionConflictException;
import kz.madi.assessment.model.Error;
import org.springframework.messaging.handler.annotation.MessageExceptionHandler;
import org.springframework.messaging.simp.annotation.SendToUser;
import org.springframework.stereotype.Controller;

import static kz.madi.assessment.model.Error.*;

@Controller
public class WebsocketErrorHandler {

    @MessageExceptionHandler({
            IllegalArgumentException.class,
            NotFoundException.class,
            VersionConflictException.class
    })
    @SendToUser("/queue/errors")
    public ErrorResponse handleKnown(RuntimeException ex) {
        Error code = mapError(ex);
        return ErrorResponse.of(code.name().toUpperCase(), ex.getMessage());
    }

    @MessageExceptionHandler(Exception.class)
    @SendToUser("/queue/errors")
    public ErrorResponse handleUnknown(Exception ex) {
        return ErrorResponse.of(
                INTERNAL_SERVER_ERROR.name().toUpperCase(),
                INTERNAL_SERVER_ERROR.getDescription()
        );
    }


    private Error mapError(RuntimeException ex) {
        if (ex instanceof VersionConflictException) return VERSION_CONFLICT;
        if (ex instanceof NotFoundException) return NOT_FOUND;
        if (ex instanceof IllegalArgumentException) return BAD_REQUEST;
        return INTERNAL_SERVER_ERROR;
    }

}
