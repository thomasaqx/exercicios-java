package libraryPOC;

public class LibrarySystem {
    public static void main(String[] args) {
        // Create library
        Library library = new Library();
        
        System.out.println("========================================");
        System.out.println("   LIBRARY MANAGEMENT SYSTEM - POC");
        System.out.println("========================================\n");
        
        // Create items
        Book book1 = new Book("Clean Code", "L001", "Robert Martin");
        Book book2 = new Book("Effective Java", "L002", "Joshua Bloch");
        Magazine mag1 = new Magazine("JavaMagazine", "M001", 150);
        Magazine mag2 = new Magazine("InfoWorld", "M002", 200);
        
        // Add items to library
        System.out.println("--- ADDING ITEMS TO COLLECTION ---");
        library.addItem(book1);
        library.addItem(book2);
        library.addItem(mag1);
        library.addItem(mag2);
        
        // List complete collection
        System.out.println("\n=== COMPLETE COLLECTION ===");
        library.listCollection();
        
        // Test 1: Loan a book (SUCCESS)
        System.out.println("--- TEST 1: LOANING BOOK L001 ---");
        try {
            book1.loan();
            System.out.println("✓ Book '" + book1.title + "' loaned successfully!\n");
        } catch (ItemAlreadyLoanedException e) {
            System.out.println("✗ Error: " + e.getMessage() + "\n");
        }
        
        // Test 2: Try to loan the same book again (ERROR)
        System.out.println("--- TEST 2: TRYING TO LOAN L001 AGAIN ---");
        try {
            book1.loan();
            System.out.println("✓ Book loaned successfully!\n");
        } catch (ItemAlreadyLoanedException e) {
            System.out.println("✗ Error: " + e.getMessage() + "\n");
        }
        
        // Test 3: Loan a magazine
        System.out.println("--- TEST 3: LOANING MAGAZINE M001 ---");
        try {
            mag1.loan();
            System.out.println("✓ Magazine '" + mag1.title + "' loaned successfully!\n");
        } catch (ItemAlreadyLoanedException e) {
            System.out.println("✗ Error: " + e.getMessage() + "\n");
        }
        
        // List available items only
        System.out.println("=== AVAILABLE ITEMS (Not Loaned) ===");
        library.listAvailable();
        
        // Test 4: Return the book
        System.out.println("--- TEST 4: RETURNING BOOK L001 ---");
        book1.returnItem();
        System.out.println("✓ Book '" + book1.title + "' returned successfully!\n");
        
        // Test 5: Find item by code
        System.out.println("--- TEST 5: SEARCHING FOR CODE L002 ---");
        LibraryItem found = library.findByCode("L002");
        if (found != null) {
            System.out.println("✓ Item found:");
            found.displayInfo();
        } else {
            System.out.println("✗ Item not found!");
        }
        
        System.out.println("\n--- TEST 6: SEARCHING FOR INVALID CODE ---");
        LibraryItem notFound = library.findByCode("X999");
        if (notFound != null) {
            System.out.println("✓ Item found:");
            notFound.displayInfo();
        } else {
            System.out.println("✗ Item with code 'X999' not found!\n");
        }
        
        // Final state: List available items
        System.out.println("=== FINAL STATE: AVAILABLE ITEMS ===");
        library.listAvailable();
        
        System.out.println("========================================");
        System.out.println("         TESTS COMPLETED!");
        System.out.println("========================================");
    }
}
