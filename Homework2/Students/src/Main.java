import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Book> bookList1 = Arrays.asList(
                new Book("Same but diff year", 100, 1855),
                new Book("asd", 120, 1753),
                new Book("zxc", 140, 1723),
                new Book("Page diff", 200, 2008),
                new Book("Same", 500, 2015)
        );

        List<Book> bookList2 = Arrays.asList(
                new Book("Same but diff year", 300, 1988),
                new Book("lkj", 120, 1943),
                new Book("tgh", 364, 2001),
                new Book("Page diff", 324, 2008),
                new Book("Same", 500, 2015)
        );

        List<Book> bookList3 = Arrays.asList(
                new Book("Same but diff year", 300, 2020),
                new Book("knv", 120, 1943),
                new Book("yhg", 425, 2007),
                new Book("Page diff", 534, 2008),
                new Book("Same", 500, 2015)
        );


        Student student1 = new Student("Sam", "Brown", bookList1);
        Student student2 = new Student("Bob", "White", bookList2);
        Student student3 = new Student("Tom", "Black", bookList3);

        List<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);
        students.add(student3);


        students.stream().peek(System.out::println)
                .map(Student::getBooks)
                .flatMap(List::stream)
                .sorted(Comparator.comparing(Book::getPages))
                .distinct()
                .filter(Book::isPublishedAfter2000)
                .limit(3).map(Book::getYearOfPublication)
                .findAny()
                .ifPresentOrElse(System.out::println, () -> System.out.println("Книга не найдена"));
    }
}
