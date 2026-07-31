package org.tracker.exception;

public class CannotDeleteInProgressTaskException extends RuntimeException {
    public CannotDeleteInProgressTaskException(String message) {
        super(message);
    }
}
