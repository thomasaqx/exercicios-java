package libraryPOC;

public abstract class LibraryItem implements Loanable {
    protected String title;
    protected String code;
    protected boolean loaned;

    public LibraryItem(String title, String code) {
        this.title = title;
        this.code = code;
    }

    protected abstract String getType();

    protected void displayInfo() {
        System.out.println("Type: " + this.getType()
                + " Title: " + this.title
                + " Code: " + this.code
                + " Status: " + this.isLoaned());
    }


}
