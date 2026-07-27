public class Main {

    public static void main(String[] args) {

        Library library = new Library();

        Book b1 = new Book(101, "Java Programming", "James Gosling");
        Book b2 = new Book(102, "Python Basics", "Guido van Rossum");
        Book b3 = new Book(103, "Data Structures", "Mark Allen");

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        User user = new User(1, "Mukund");

        System.out.println("===== USER DETAILS =====");
        user.displayUser();

        System.out.println();

        library.displayBooks();

        System.out.println("Issuing Book ID 102");
        library.issueBook(102);

        System.out.println();

        library.displayBooks();

        System.out.println("Returning Book ID 102");
        library.returnBook(102);

        System.out.println();

        library.displayBooks();
    }
}