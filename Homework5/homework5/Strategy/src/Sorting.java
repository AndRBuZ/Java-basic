import java.util.Collection;
import java.util.List;

public class Sorting {
    private SortingStrategy strategy;

    public void setStrategy(SortingStrategy strategy) {
        this.strategy = strategy;
    }

    public void executeStrategy(Collection<Book> collection) {
        List<Book> sorted = strategy.sort(collection);
        for (Book book : sorted) {
            System.out.println(book.getPrice());
        }
    }
}
