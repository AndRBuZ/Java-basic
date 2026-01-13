// Исходил из логики что сравниваем содержание книги, а не физическую обложку.
// По-этому исключил pages из сравнеия в equals() и hashCode()

import java.util.Objects;

public class Book {
    private String title;
    private final int pages;
    private final int yearOfPublication;

    public Book(String name, int pages, int yearOfPublication) {
        this.title = name;
        this.pages = pages;
        this.yearOfPublication = yearOfPublication;
    }

    public int getPages() {
        return this.pages;
    }

    public boolean isPublishedAfter2000() {
        return this.yearOfPublication > 2000;
    }

    public int getYearOfPublication() {
        return this.yearOfPublication;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Book book = (Book) object;
        return yearOfPublication == book.yearOfPublication && Objects.equals(title, book.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, yearOfPublication);
    }

    @Override
    public String toString() {
        return "Название: " + title +
                " Кол-во страниц: " + pages +
                " Год публикации: " + yearOfPublication;
    }
}
