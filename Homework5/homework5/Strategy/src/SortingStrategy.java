import java.util.Collection;
import java.util.List;

public interface SortingStrategy {
    List<Book> sort(Collection<Book> collection);
}
