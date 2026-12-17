package exceptions;

public class CapacityException extends Exception {
    private final int capacity;

    public CapacityException(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public String getMessage() {
        return "Платочек заполнен. Его вместимость: " + capacity + " акций.";
    }
}
