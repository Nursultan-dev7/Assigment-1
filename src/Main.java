public class Main {
    public static void main(String[] args) {

        Book book1 = new Book("Маленький принц", "Антуан де Сент-Экзюпери", 1943);
        Book book2 = new Book("Властелин колец", "Дж. Р. Р. Толкин ", 1958);

        User user = new User("Nursultan", 1);

        Library library = new Library("Национальная академическая библиотека Республики Казахстан", "Astana");

        library.showLibrary();
        user.displayUser();

        book1.getInfo();
        book2.getInfo();

        if (book1.getYear() == book2.getYear()) {
            System.out.println("Books were published in the same year");
        } else {
            System.out.println("Books were published in different years");
        }
    }
}
