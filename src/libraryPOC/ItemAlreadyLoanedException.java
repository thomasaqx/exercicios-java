package libraryPOC;

public class ItemAlreadyLoanedException extends Exception {
    public ItemAlreadyLoanedException(String message) {
        super(message);
    }
}
