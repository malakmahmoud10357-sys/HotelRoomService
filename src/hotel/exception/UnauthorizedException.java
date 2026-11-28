package hotel.exception;

public class UnauthorizedException extends HotelException {

    public UnauthorizedException() {
        super("Access denied: please login first");
    }

    public UnauthorizedException(String message) {
        super(message);
    }

}