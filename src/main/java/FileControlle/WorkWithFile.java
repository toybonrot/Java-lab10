package FileControlle;

import models.Book;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class WorkWithFile {

    public List<Book> BookReader(String path) {
        List<Book> books = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(";");
                String title = data[0];
                String author = data[1];
                String publisher = data[2];
                int year = Integer.parseInt(data[3]);
                int pages = Integer.parseInt(data[4]);
                double price = Double.parseDouble(data[5]);
                books.add(new Book(title, author, publisher, year, pages, price));
            }
            return books;
        } catch (IOException e){
            return null;
        }
    }

    public List<Book> BookReaderSerial(String path) {
        try (ObjectInputStream ios = new ObjectInputStream(new FileInputStream(path))){
            Object o =  ios.readObject();
            if (o instanceof List<?>) {
                return (List<Book>) o;
            }
        }
        catch (IOException  | ClassNotFoundException e){
            return null;
        }
        return null;
    }

    public boolean SaveToFile(String path, List<Book> books) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            for (Book b : books) {
                String[] data = {b.getTitle(), b.getAuthor(), b.getPublisher(),
                        String.valueOf(b.getYear()), String.valueOf(b.getPages()),
                        String.valueOf(b.getPrice())};
                for (String s : data) {
                    writer.write(s + ";");
                }
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public boolean SaveToFileSerial(String path, List<Book> books) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(books);
        }
        catch (IOException e) {
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String path;
        String longestLine = "";

        while (true){
            System.out.println("Шлях до файлу: ");
            path = sc.nextLine();
            try (BufferedReader br = new BufferedReader(new FileReader(path))) {
                String line;

                while ((line = br.readLine()) != null) {
                    String[] words = line.split("[ ;:]");
                    if (words.length > longestLine.length()) {
                        longestLine = line;
                    }
                }
                break;
            }
            catch (IOException e){
                System.out.println("Помилка читання!");
            }
        }

        System.out.println("Рядок з максимальною кількістю слів:\n" + longestLine);
    }
}
