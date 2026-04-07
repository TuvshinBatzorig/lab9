public class LibraryMain {
    public static void main(String[] args) {

        Library lib = new Library();

        lib.addBook(new Book("Сүүн Зам", 2020));
        lib.addBook(new Book("Хуучин ном", 1990));

        Library.BookShelf shelf = lib.new BookShelf(2000);

        for (Book b : shelf) {
            System.out.println(b);
        }
    }
}
