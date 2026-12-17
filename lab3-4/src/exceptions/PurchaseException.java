package exceptions;

public class PurchaseException extends Exception{
    private final String reason;

    public PurchaseException(String reason) {
        this.reason = reason;
    }

    @Override
    public String getMessage() {
        return reason;
    }

}
