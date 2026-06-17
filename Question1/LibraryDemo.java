public class LibraryDemo {
    public static void main(String[] args) {
        Library library = new Library();

        // make two members
        Member john = new Member("M1", "John");
        Member mary = new Member("M2", "Mary");
        library.registerMember(john);
        library.registerMember(mary);

        // make three books
        Book b1 = new Book("111", "Java Basics", "James G");
        Book b2 = new Book("222", "Maths Made Easy", "Ann K");
        Book b3 = new Book("333", "Story Time");
        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        System.out.println("BEFORE any borrowing:");
        library.printState();
        System.out.println();

        library.lendBook(john, b1, "01/06/2026", "15/06/2026");
        library.lendBook(mary, b2, "01/06/2026", "15/06/2026");
        // this one is rejected because b1 is already out
        library.lendBook(mary, b1, "02/06/2026", "16/06/2026");
        System.out.println();

        System.out.println("AFTER borrowing:");
        library.printState();
        System.out.println();

        library.returnBook(john, b1);
        System.out.println();

        System.out.println("AFTER John returned the book:");
        library.printState();
    }
}
