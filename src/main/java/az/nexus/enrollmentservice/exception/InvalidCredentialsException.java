package az.nexus.enrollmentservice.exception;

public class InvalidCredentialsException extends StudentServiceException {
    public InvalidCredentialsException(String message) {
        super(message);
    }
}