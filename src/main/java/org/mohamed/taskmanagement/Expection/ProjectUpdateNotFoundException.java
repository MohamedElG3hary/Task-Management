package org.mohamed.taskmanagement.Expection;

public class ProjectUpdateNotFoundException extends RuntimeException {
    public ProjectUpdateNotFoundException() {
    }

    public ProjectUpdateNotFoundException(String message) {
        super(message);
    }

    public ProjectUpdateNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public ProjectUpdateNotFoundException(Throwable cause) {
        super(cause);
    }

    public ProjectUpdateNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
