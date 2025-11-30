package views;

import models.Book;

import java.util.List;
import java.util.ResourceBundle;

public class BookView {

    public void displayBooksList(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books found.");
        } else {
            books.forEach(book -> System.out.printf("%-5s : %s%n", books.indexOf(book) + 1, book));
        }
    }

    public void Ask(String title) {
        System.out.println(title);
    }

    public void PrintMenu(ResourceBundle messages){
        System.out.println("\n=== MENU ===");
        System.out.println("1. " + messages.getString("menu.showBooks"));
        System.out.println("2. " + messages.getString("menu.showByAuthor"));
        System.out.println("3. " + messages.getString("menu.showByPublisher"));
        System.out.println("4. " + messages.getString("menu.showAfterYear"));
        System.out.println("5. " + messages.getString("menu.sortByPublisher"));
        System.out.println("6. " + messages.getString("menu.saveFile"));
        System.out.println("7. " + messages.getString("menu.addBook"));
        System.out.println("8. " + messages.getString("menu.deleteBook"));
        System.out.println("0. " + messages.getString("menu.exit"));
        System.out.println(messages.getString("ask.enter"));
    }
}
