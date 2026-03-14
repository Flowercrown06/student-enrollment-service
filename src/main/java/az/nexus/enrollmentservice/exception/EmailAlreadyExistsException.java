package az.nexus.enrollmentservice.exception;

public class EmailAlreadyExistsException extends StudentServiceException {
    public EmailAlreadyExistsException(String message) {
        super(message);
    }
}