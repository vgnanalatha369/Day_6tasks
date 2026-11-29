class Main {

    public static void main(String[] args) {

        LibraryDAO dao = new LibraryDAO();

        // Creating Book objects
        Book b1 = new Book(
            101, "Java Programming", "James Gosling", 5
        );

        Book b2 = new Book(
            102, "Python Programming", "Guido", 3
        );

        Book b3 = new Book(
            103, "DBMS", "Korth", 0
        );

        // ADD BOOKS
        dao.addBook(b1);
        dao.addBook(b2);
        dao.addBook(b3);

        // DISPLAY ALL BOOKS
        dao.displayBooks();

        // SEARCH BOOK
        dao.searchBook(101);

        // REGISTER STUDENT
        LibraryMember s1 =
            new StudentMember(201, "Ravi");

        // REGISTER FACULTY
        LibraryMember f1 =
            new FacultyMember(202, "Priya");

        dao.registerMember(s1);
        dao.registerMember(f1);

        // ISSUE BOOK
        dao.issueBook(101);

        // RETURN BOOK
        dao.returnBook(102);

        // DISPLAY AVAILABLE BOOKS
        dao.displayAvailableBooks();
    }
}