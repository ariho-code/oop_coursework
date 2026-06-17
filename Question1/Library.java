import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library() {
        books = new ArrayList<Book>();
        members = new ArrayList<Member>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    // lend a book only if it is free
    public void lendBook(Member member, Book book, String borrowDate, String dueDate) {
        if (book.isAvailable() == false) {
            System.out.println("Sorry, the book \"" + book.getTitle() + "\" is already on loan.");
            return;
        }
        Loan loan = new Loan(member, book, borrowDate, dueDate);
        member.addLoan(loan);
        book.setAvailable(false);
        System.out.println(member.getName() + " borrowed \"" + book.getTitle() + "\".");
    }

    public void returnBook(Member member, Book book) {
        Loan found = null;
        for (Loan loan : member.getLoans()) {
            if (loan.getBook() == book) {
                found = loan;
                break;
            }
        }
        if (found == null) {
            System.out.println(member.getName() + " did not borrow \"" + book.getTitle() + "\".");
            return;
        }
        member.removeLoan(found);
        book.setAvailable(true);
        System.out.println(member.getName() + " returned \"" + book.getTitle() + "\".");
    }

    public Book searchByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    public void printState() {
        System.out.println("---- Library State ----");
        System.out.println("Books:");
        for (Book book : books) {
            System.out.println("  " + book);
        }
        System.out.println("Members:");
        for (Member member : members) {
            System.out.println("  " + member);
        }
        System.out.println("-----------------------");
    }
}
