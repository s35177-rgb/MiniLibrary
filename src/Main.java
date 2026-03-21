public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("Harry Potter", "J.K. Rowling", 320, true);
        Book book2 = new Book("1984", "George Orwell", 250, true);
        Book book3 = new Book("The Hobbit", "J.R.R. Tolkien", 310, true);

        book1.printInfo();
        book2.printInfo();
        book3.printInfo();

        book1.borrow();
        book1.printInfo();

        book1.returnBook();
        book1.printInfo();
    }
}
