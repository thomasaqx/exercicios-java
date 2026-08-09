package libraryPOC;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<LibraryItem> collection;

    public Library() {
        this.collection = new ArrayList<>();
    }

    public void addItem(LibraryItem item) {
        collection.add(item);
        System.out.println("Item '" + item.title + "' added to collection");
    }

    public void listCollection() {
        for (LibraryItem item : collection) {
            item.displayInfo();
            System.out.println();
        }
    }

    public void listAvailable() {
        for (LibraryItem item : collection) {
            if (!item.isLoaned()) {
                item.displayInfo();
                System.out.println();
            }
        }
    }

    public LibraryItem findByCode(String code) {
        for (LibraryItem item : collection) {
            if (item.code.equals(code)) {
                return item;
            }
        }
        return null;
    }
}
