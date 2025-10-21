package praktika44.dalshe.tretie.chetvertoe.pyatoe;

public class Reader {
    private String fullName;
    private String ticketNumber;
    private String faculty;
    private String birthDate;
    private String phone;

    public Reader(String fullName, String ticketNumber, String faculty, String birthDate, String phone) {
        this.fullName = fullName;
        this.ticketNumber = ticketNumber;
        this.faculty = faculty;
        this.birthDate = birthDate;
        this.phone = phone;
    }

    // Метод взять книги с количеством
    public void takeBook(int count) {
        System.out.println(fullName + " взял " + count + " книги.");
    }

    // Метод взять книги с названиями
    public void takeBook(String... bookTitles) {
        System.out.print(fullName + " взял книги: ");
        for (String title : bookTitles) {
            System.out.print(title + " ");
        }
        System.out.println();
    }

    // Метод взять книги с объектами класса Book
    public void takeBook(Book... books) {
        System.out.print(fullName + " взял книги: ");
        for (Book book : books) {
            System.out.print(book.getTitle() + " ");
        }
        System.out.println();
    }

    // Метод вернуть книги с количеством
    public void returnBook(int count) {
        System.out.println(fullName + " вернул " + count + " книги.");
    }

    // Метод вернуть книги с названиями
    public void returnBook(String... bookTitles) {
        System.out.print(fullName + " вернул книги: ");
        for (String title : bookTitles) {
            System.out.print(title + " ");
        }
        System.out.println();
    }

    // Метод вернуть книги с объектами класса Book
    public void returnBook(Book... books) {
        System.out.print(fullName + " вернул книги: ");
        for (Book book : books) {
            System.out.print(book.getTitle() + " ");
        }
        System.out.println();
    }
}

