package models;
import java.io.Serializable;
import java.util.Objects;

public class Book implements Serializable {
    private final String title;
    private final String author;
    private final String publisher;
    private final int year;
    private final int pages;
    private final double price;

    public Book(String title, String author, String publisher, int year, int pages, double price) {
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.year = year;
        this.pages = pages;
        this.price = price;
    }

    public String getTitle() {return title;}
    public String getAuthor() {return author;}
    public String getPublisher() {return publisher;}
    public int getYear() {return year;}
    public int getPages() {return pages;}
    public double getPrice() {return price;}

    public String toString(){
        return String.format("Назва='%s', Автор='%s', Видавництво='%s', Рік=%d, Сторінок=%d, Ціна=%.2f грн",
                title, author, publisher, year, pages, price);
    }

    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(title, book.title) &&
                Objects.equals(author, book.author) &&
                Objects.equals(publisher, book.publisher) &&
                year == book.year && pages == book.pages &&
                price == book.price;
    }
}

