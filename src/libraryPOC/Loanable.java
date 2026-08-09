package libraryPOC;

public interface Loanable {
    void loan () throws ItemAlreadyLoanedException;
    void returnItem () throws ItemAlreadyLoanedException;
    boolean isLoaned();



}
