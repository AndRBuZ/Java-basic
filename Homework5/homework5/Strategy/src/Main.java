import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Book> books = List.of(
            new Book(100),
            new Book(150),
            new Book(200)
        );

        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();


        switch (number) {
            case 1:
                Sorting AscSort = new Sorting();
                AscSort.setStrategy(new SortByAscending());
                AscSort.executeStrategy(books);
                break;
            case 2:
                Sorting DesSort = new Sorting();
                DesSort.setStrategy(new SortByDescending());
                DesSort.executeStrategy(books);
                break;
        }
    }
}
