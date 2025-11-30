package controllers;

import FileControlle.WorkWithFile;
import models.Book;
import views.BookView;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.logging.*;

public class BookController {
    private List<Book> books = new ArrayList<>();
    private final BookView bookView = new BookView();
    private Logger logger = Logger.getLogger(BookController.class.getName());
    private ResourceBundle messages;

    public BookController() {
        try {
            // Логування: консоль + файл
            Handler consoleHandler = new ConsoleHandler();
            consoleHandler.setLevel(Level.INFO);

            Handler fileHandler = new FileHandler("app.log", true);
            fileHandler.setLevel(Level.INFO);

            logger.addHandler(consoleHandler);
            logger.addHandler(fileHandler);
            logger.setUseParentHandlers(false);

            logger.info("Logger initialized successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Встановлення мови
    public void setLanguage(String langCode) {
        Locale locale = new Locale(langCode);
        messages = ResourceBundle.getBundle("location.messages", locale);
    }

    public <T> void GetBookBy(T sortValue, String sortBy) {
        List<Book> sortedBooks = new ArrayList<>();
        switch (sortBy) {
            case "author" -> books.stream()
                    .filter(b -> sortValue instanceof String value && b.getAuthor().equalsIgnoreCase(value))
                    .forEach(sortedBooks::add);
            case "publisher" -> books.stream()
                    .filter(b -> sortValue instanceof String value && b.getPublisher().equalsIgnoreCase(value))
                    .forEach(sortedBooks::add);
            case "year" -> books.stream()
                    .filter(b -> sortValue instanceof Integer value && b.getYear() < value)
                    .forEach(sortedBooks::add);
        }
        logger.info("Filtered books by " + sortBy + ": " + sortedBooks.size() + " found.");
        bookView.displayBooksList(sortedBooks);
    }

    public void SortBooksPublisher() {
        books.sort(Comparator.comparing(Book::getPublisher));
        logger.info("Books sorted by publisher.");
        bookView.displayBooksList(books);
    }

    private void PressEnterKey(Scanner sc) {
        bookView.Ask(messages.getString("ask.enter"));
        sc.nextLine();
    }

    public void start() {
        Scanner sc = new Scanner(System.in);

        // Вибір мови
        bookView.Ask("Select language (ua/en)");
        String lang = sc.nextLine();
        setLanguage(lang.equalsIgnoreCase("ua") ? "ua" : "en");

        String choice;
        String path;

        logger.info("Application started.");

        while (true) {
            bookView.Ask(messages.getString("ask.filePath"));
            path = sc.nextLine();
            if (Files.exists(Paths.get(path))) {
                WorkWithFile fileWork = new WorkWithFile();
                bookView.Ask("1. Read normal file\n2. Read serialized file");
                choice = sc.nextLine();
                switch (choice) {
                    case "1" -> books = fileWork.BookReader(path);
                    case "2" -> books = fileWork.BookReaderSerial(path);
                }

                if (books != null) {
                    logger.info("File read successfully: " + path);
                    bookView.Ask("File loaded!");
                    break;
                } else {
                    logger.warning("Error reading file: " + path);
                    bookView.Ask("Error reading file.");
                }
            } else {
                logger.warning("File does not exist: " + path);
                bookView.Ask("Error reading file.");
            }
        }

        do {
            bookView.PrintMenu(messages);
            choice = sc.nextLine();

            switch (choice) {
                case "1" -> {
                    bookView.displayBooksList(books);
                    logger.info("Displayed all books.");
                    PressEnterKey(sc);
                }
                case "2" -> {
                    bookView.Ask(messages.getString("menu.showByAuthor"));
                    String author = sc.nextLine();
                    GetBookBy(author, "author");
                    PressEnterKey(sc);
                }
                case "3" -> {
                    bookView.Ask(messages.getString("menu.showByPublisher"));
                    String publisher = sc.nextLine();
                    GetBookBy(publisher, "publisher");
                    PressEnterKey(sc);
                }
                case "4" -> {
                    bookView.Ask(messages.getString("menu.showAfterYear"));
                    int year = Integer.parseInt(sc.nextLine());
                    GetBookBy(year, "year");
                    PressEnterKey(sc);
                }
                case "5" -> {
                    SortBooksPublisher();
                    PressEnterKey(sc);
                }
                case "6" -> {
                    bookView.Ask("File save path:");
                    path = sc.nextLine();
                    WorkWithFile fileWork = new WorkWithFile();
                    boolean success = false;

                    bookView.Ask("1. Save normal file\n2. Save serialized file");
                    choice = sc.nextLine();
                    switch (choice) {
                        case "1" -> success = fileWork.SaveToFile(path, books);
                        case "2" -> success = fileWork.SaveToFileSerial(path, books);
                    }

                    if (success) {
                        logger.info("File saved successfully: " + path);
                        bookView.Ask("File saved.");
                    } else {
                        logger.warning("Error saving file: " + path);
                        bookView.Ask("Error saving file.");
                    }
                }
                case "7" -> {
                    bookView.Ask("Title: ");
                    String inputTitle = sc.nextLine();
                    bookView.Ask("Author: ");
                    String inputAuthor = sc.nextLine();
                    bookView.Ask("Publisher: ");
                    String inputPublisher = sc.nextLine();
                    bookView.Ask("Year: ");
                    int inputYear = Integer.parseInt(sc.nextLine());
                    bookView.Ask("Pages: ");
                    int inputPages = Integer.parseInt(sc.nextLine());
                    bookView.Ask("Price: ");
                    double inputPrice = Double.parseDouble(sc.nextLine());

                    Book inputBook = new Book(inputTitle, inputAuthor, inputPublisher, inputYear, inputPages, inputPrice);
                    if (!books.contains(inputBook)) {
                        books.add(inputBook);
                        logger.info("Book added: " + inputBook.getTitle());
                        bookView.Ask("Book added.");
                    } else {
                        logger.warning("Book already exists: " + inputBook.getTitle());
                        bookView.Ask("Book already exists!");
                    }
                }
                case "8" -> {
                    bookView.displayBooksList(books);
                    bookView.Ask("Enter book number to delete: ");
                    int input = Integer.parseInt(sc.nextLine());
                    if (input <= books.size()) {
                        Book removedBook = books.remove(input - 1);
                        logger.info("Book removed: " + removedBook.getTitle());
                        bookView.Ask("Book deleted.");
                    } else {
                        logger.warning("Invalid book number: " + input);
                        bookView.Ask("Invalid value!");
                    }
                }
            }
        } while (!choice.equals("0"));

        logger.info("Application terminated.");
        bookView.Ask("Application finished.");
    }
}
