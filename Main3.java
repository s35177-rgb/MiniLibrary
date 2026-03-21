public class Main3 {
    public static void main(String[] args) {
        Book book1 = new Book("Harry Potter", "J.K. Rowling", 320, true);
        Book book2 = new Book("The Hobbit", "J.R.R. Tolkien", 250, true);
        Book book3 = new Book("1984", "George Orwell", 310, false);

        Library library = new Library(10);

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        library.printAvailableBooks();

        Book foundBook = library.findBookByTitle("The Hobbit");
        if (foundBook != null) {
            System.out.println("Book found:");
            foundBook.printInfo();
        } else {
            System.out.println("Book not found.");
        }

        int availableCount = library.countAvailableBooks();
        System.out.println("Number of available books: " + availableCount);
    }
}