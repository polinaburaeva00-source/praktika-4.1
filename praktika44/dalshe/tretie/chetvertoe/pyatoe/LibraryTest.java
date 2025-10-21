package praktika44.dalshe.tretie.chetvertoe.pyatoe;

// LibraryTest.java
public class LibraryTest {
    public static void main(String[] args) {
        // Создаем массив читателей
        Reader[] readers = new Reader[2];
        readers[0] = new Reader("Петров П. П.", "0001", "Факультет математики", "01.01.1990", "123-456-789");
        readers[1] = new Reader("Иванов И. И.", "0002", "Факультет физики", "02.02.1992", "987-654-321");

        // Создаем книги
        Book book1 = new Book("Приключения", "Author A");
        Book book2 = new Book("Словарь", "Author B");
        Book book3 = new Book("Энциклопедия", "Author C");

        // Тестируем методы takeBook для первого читателя
        readers[0].takeBook(3);
        readers[0].takeBook("Приключения", "Словарь", "Энциклопедия");
        readers[0].takeBook(book1, book2, book3);

        // Тестируем методы returnBook для первого читателя
        readers[0].returnBook(2);
        readers[0].returnBook("Приключения", "Словарь");
        readers[0].returnBook(book1, book3);

        // Тестируем методы takeBook для второго читателя
        readers[1].takeBook(1);
        readers[1].takeBook("Наука", "История");
        readers[1].takeBook(new Book("Атлас", "Author D"), new Book("Справочник", "Author E"));

        // Тестируем методы returnBook для второго читателя
        readers[1].returnBook(1);
        readers[1].returnBook("Наука");
        readers[1].returnBook(new Book("Атлас", "Author D"));
    }
}



