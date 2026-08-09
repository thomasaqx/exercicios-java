package libraryPOC;

public class Book extends LibraryItem {
    private String author;


    public Book(String title, String code, String author) {
        super(title, code);
        this.author = author;
    }

    @Override
    protected String getType() {
        return "BOOK";
    }


    /**
     * Marks this book as loaned.
     *
     * @throws ItemAlreadyLoanedException if this book has already been loaned
     */
    @Override
    public void loan() throws ItemAlreadyLoanedException {
        if (isLoaned()) {
            throw new ItemAlreadyLoanedException("The item '" + title + "' is already loaned!");
        } else {
            loaned = true;
        }
    }

    @Override
    public boolean isLoaned() {
        return loaned;
    }

    @Override
    public void returnItem() {
        loaned = false;
    }

    @Override
    protected void displayInfo() {
        super.displayInfo();
        System.out.println("Autor: " + author);
    }
}
