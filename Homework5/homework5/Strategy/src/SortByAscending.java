import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public class SortByAscending implements SortingStrategy {
    @Override
    public List<Book> sort(Collection<Book> books) {
        return books.stream().sorted(Comparator.comparing(Book::getPrice)).toList();
    }
}
