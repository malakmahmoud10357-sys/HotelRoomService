package hotel.exception;

public class RoomNotAvailableException extends HotelException {

    public RoomNotAvailableException() {
        super("Room is not available");
    }

    public RoomNotAvailableException(String message) {
        super(message);
    }

}