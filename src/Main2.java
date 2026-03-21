public class Main2 {
    public static void main(String[] args) {
        Reader reader1 = new Reader("Maria", "Podolich", "C001", 0);
        Reader reader2 = new Reader("Anna", "Kowalska", "C002", 1);
        reader1.printData();
        reader2.printData();

        reader1.increaseBorrowedCount();
        reader1.printData();

        reader2.decreaseBorrowedCount();
        reader2.printData();
    }
}
