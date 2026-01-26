import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        BookDAO.insertBook("Divergent", "Veronica Roth", 2011);

        BookDAO.getBooks();

        BookDAO.updateBookYear(1, 1955);

        BookDAO.deleteBook(2);



        Book book1 = new Book("Маленький принц", "Антуан де Сент-Экзюпери", 1943);
        Book book2 = new Book("Властелин колец", "Дж. Р. Р. Толкин", 1958);
        Book book3 = new Book("Хоббит 2", "Дж. Р. Р. Толкин", 1937);
        Book book4 = new Book("Гарри Поттер и философский камень", "Дж. К. Роулинг", 1997);
        Book book5 = new Book("Код да Винчи", "Дэн Браун", 2003);
        Book book6 = new Book("Голодные игры", "Сьюзен Коллинз", 2008);
        Book book7 = new Book("Дивергент", "Вероника Рот", 2011);
        Book book8 = new Book("Виноваты звёзды", "Джон Грин", 2012);

        Library library = new Library(
                "Национальная академическая библиотека Республики Казахстан",
                "Astana"
        );

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);
        library.addBook(book5);
        library.addBook(book6);
        library.addBook(book7);
        library.addBook(book8);

        Person user = new LibraryUser("Nursultan", 1, "Premium");

        library.showLibraryInfo();
        user.displayInfo();

        Scanner scanner = new Scanner(System.in);

        System.out.println("\nВыберите действие:");
        System.out.println("1 - Показать все книги");
        System.out.println("2 - Найти книгу по названию");
        System.out.println("3 - Найти книги по автору");
        System.out.println("4 - Показать книги после 2010 года");
        System.out.println("0 - Выход");

        int choice;
        do {
            System.out.print("\nВаш выбор: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    library.showAllBooks();
                    break;

                case 2:
                    System.out.print("Введите название книги: ");
                    String title = scanner.nextLine();
                    library.findBookByTitle(title);
                    break;

                case 3:
                    System.out.print("Введите автора: ");
                    String author = scanner.nextLine();
                    library.findBooksByAuthor(author);
                    break;

                case 4:
                    library.filterBooksAfter2010();
                    break;

                case 0:
                    System.out.println("Выход из программы.");
                    break;

                default:
                    System.out.println("Неверный выбор.");
            }
        } while (choice != 0);

        scanner.close();
    }
}
