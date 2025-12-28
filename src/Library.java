import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Library {
    private String libraryName;
    private String city;
    private List<Book> books = new ArrayList<>();

    public Library(String libraryName, String city) {
        this.libraryName = libraryName;
        this.city = city;
    }

    // Добавить книгу
    public void addBook(Book book) {
        books.add(book);
    }

    // Показать все книги
    public void showAllBooks() {
        books.forEach(System.out::println);
    }

    // Поиск по автору
    public void findBooksByAuthor(String author) {
        books.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .forEach(System.out::println);
    }

    // Поиск по названию
    public void findBookByTitle(String title) {
        books.stream()
                .filter(b -> b.getTitle().equalsIgnoreCase(title))
                .forEach(System.out::println);
    }

    // Фильтр: книги после 2010 года
    public void filterBooksAfter2010() {
        books.stream()
                .filter(b -> b.getYear() > 2010)
                .forEach(System.out::println);
    }

    // Сортировка по году
    public void sortBooksByYear() {
        books.sort(Comparator.comparingInt(Book::getYear));
    }

    public void showLibraryInfo() {
        System.out.println("Library: " + libraryName + ", City: " + city);
    }
}
