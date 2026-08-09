package libraryPOC;

public class Magazine extends LibraryItem{
    private int edition;

    public Magazine(String title, String code, int edition){
        super(title, code);
        this.edition = edition;
    }

    @Override
    protected String getType() {
        return "MAGAZINE";
    }

    /**
     * Marks this magazine as loaned.
     *
     * @throws ItemAlreadyLoanedException if this magazine has already been loaned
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
    public void returnItem() {
        loaned = false;
    }

    @Override
    public boolean isLoaned() {
        return this.loaned;
    }
    
    @Override
    protected void displayInfo() {
        super.displayInfo();
        System.out.println("Edition: " + edition);
    }
}
