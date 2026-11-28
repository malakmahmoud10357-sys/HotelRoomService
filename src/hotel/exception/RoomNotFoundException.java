package hotel.exception;

public class RoomNotFoundException extends HotelException {

    public RoomNotFoundException() {
        super("Room not found");
    }

    public RoomNotFoundException(String message) {
        super(message);
    }

}