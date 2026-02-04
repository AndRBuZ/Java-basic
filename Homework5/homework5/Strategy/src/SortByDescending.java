import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public class SortByDescending implements SortingStrategy {
    @Override
    public List<Book> sort(Collection<Book> books) {
        return books.stream().sorted(Comparator.comparing(Book::getPrice).reversed()).toList();
    }
}
