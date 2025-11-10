import java.util.ArrayList;

public class LibryManagment {
    private ArrayList<Book> Book_Array = new ArrayList<Book>();

    public void add_Book(Book book) {
        this.Book_Array.add(book);
        System.out.println("book added succesfully");
    }

    public void displayAllInformation() {
        for (Book book : this.Book_Array) {
            book.book_details();
        }

        System.out.println();
    }

    public void removebook(int ID) {
        boolean found = false;

        for (Book book : this.Book_Array) {
            if (book.getID() == ID) {
                this.Book_Array.remove(book);
                System.out.println("Book has removed successfully");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("The book has not found with id " + ID +" to remove!");
        }

    }

    public void searchbook(int ID) {
        boolean found = false;

        for (Book book : this.Book_Array) {
            if (book.getID() == ID) {
                System.out.println("Book has found in the collection");
                found = true;
                break;
            } else {
                System.out.println("Book has not found in the collection");
            }
        }
    }
}


