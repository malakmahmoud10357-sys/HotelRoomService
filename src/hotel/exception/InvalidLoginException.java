package hotel.exception;

public class InvalidLoginException extends HotelException {

    public InvalidLoginException() {
        super("Invalid username or password");
    }

    public InvalidLoginException(String message) {
        super(message);
    }

}