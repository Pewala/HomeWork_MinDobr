import java.util.Scanner;
import java.util.ArrayList;

class Book {
    String title;
    String author;
    String ISBN;
    boolean isAvailable;

    // конструктор книги
    public Book(String title, String author, String ISBN) {
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
        this.isAvailable = true;
    }
}

class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    // добавить книгу
    public void addBook() {
        System.out.print("Введите название книги: ");
        String title = scanner.nextLine();

        System.out.print("Введите автора книги: ");
        String author = scanner.nextLine();

        System.out.print("Введите ISBN книги: ");
        String ISBN = scanner.nextLine();

        Book newBook = new Book(title, author, ISBN);
        books.add(newBook);
        System.out.println("Книга добавлена в библиотеку");
    }

    // взять книгу
    public void borrowBook() {
        System.out.print("Введите ISBN книги, которую хотите взять: ");
        String ISBN = scanner.nextLine();

        boolean bookFound = false;
        for (Book book : books) {
            if (book.ISBN.equals(ISBN)) {
                bookFound = true;
                if (book.isAvailable) {
                    book.isAvailable = false;
                    System.out.println("Книга" + book.title + "взята");
                } else {
                    System.out.println("Книга уже взята");
                }
                break;
            }
        }
    }

    // вернуть книгу
    public void returnBook() {
        System.out.print("Введите ISBN книги, которую хотите вернуть: ");
        String ISBN = scanner.nextLine();

        boolean bookFound = false;

        for (Book book : books) {
            if (book.ISBN.equals(ISBN)) {
                bookFound = true;
                if (!book.isAvailable) {
                    book.isAvailable = true;
                    System.out.println("Вы вернули книгу" + book.title);
                } else {
                    System.out.println("Эта книга есть в библиотеке");
                }
                break;
            }
        }
    }

    // доступные книги
    public void listAvailableBooks() {
        System.out.println("Доступные книги в библиотеке: ");
        boolean foundAvailable = false;

        for (Book book : books) {
            if (book.isAvailable) {
                System.out.println("____________");
                System.out.println("Название: " + book.title);
                System.out.println("Автор: " + book.author);
                System.out.println("ISBN: " + book.ISBN);
                System.out.println("____________");
                foundAvailable = true;
            }
        }
    }

    public void showMenu() {
        System.out.println("Меню действий библиотеки");
        System.out.println("1 - добавить книгу");
        System.out.println("2 - взять книгу");
        System.out.println("3 - вернуть книгу");
        System.out.println("4 - показать все доступные книги");
        System.out.print("Выберите действие: ");
    }

    public void processOption(int option) {
        switch (option) {
            case 1:
                addBook();
                break;
            case 2:
                borrowBook();
                break;
            case 3:
                returnBook();
                break;
            case 4:
                listAvailableBooks();
                break;
            default:
                System.out.println("Такого действия нет!");
        }
    }

    // запуск
    public void run() {
        int option;
        do {
            showMenu();
            option = scanner.nextInt();
            scanner.nextLine(); // очистка буфера
            processOption(option);
        } while (option != 4);
        scanner.close();
    }
}

public class LibraryMain {
    public static void main(String[] args) {
        Library library = new Library();
        library.run();
    }
}