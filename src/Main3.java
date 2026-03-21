public class Main3 {
    public static void main(String[] args) {
        Book book1 = new Book("Harry Potter", "J.K. Rowling", 320, true);
        Book book2 = new Book("The Hobbit", "J.R.R. Tolkien", 250, true);
        Book book3 = new Book("1984", "George Orwell", 310, false);

        Reader reader1 = new Reader("Maria", "Podolich", "C001", 0);

        Library library = new Library(10);

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        System.out.println("Before borrowing:");
        library.printAvailableBooks();

        library.borrowBook("Harry Potter", reader1);

        System.out.println();
        System.out.println("After borrowing:");
        library.printAvailableBooks();

        reader1.printData();

        library.returnBook("Harry Potter", reader1);

        System.out.println();
        System.out.println("After returning:");
        library.printAvailableBooks();

        reader1.printData();
    }
}
