package hotel.exception;

public class RecordNotFoundException extends HotelException {

    public RecordNotFoundException() {
        super("Record not found");
    }

    public RecordNotFoundException(String message) {
        super(message);
    }

}