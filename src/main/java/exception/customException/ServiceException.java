package exception.customException;

public class ServiceException extends RuntimeException {
    public ServiceException(String message) {
        super(message);
    }
}
