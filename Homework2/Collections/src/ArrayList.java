import java.util.Arrays;

public class ArrayList<T> {
    private final int DEFAULT_CAPACITY = 10;
    private Object[] objects;
    private int size;

    public ArrayList() {
        size = 0;
        objects = new Object[DEFAULT_CAPACITY];
    }

    public boolean add(T object) {
        increaseCapacity(size + 1);
        objects[size] = object;
        this.size++;
        return true;
    }

    public void add(int index, T object) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Некорректный индекс: " + index);
        }

        increaseCapacity(size + 1);

        System.arraycopy(objects, index, objects, index + 1, size - index);
        objects[index] = object;
        size++;
    }

    private void increaseCapacity(int minCapacity) {
        if (minCapacity > objects.length) {
            int newCapacity = Math.max(objects.length * 3 / 2, minCapacity);
            objects = Arrays.copyOf(objects, newCapacity);
        }
    }

    @SuppressWarnings("unchecked")
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Некорректный индекс: " + index);
        }

        return (T) objects[index];
    }

    public boolean remove(int index) {
        if (index < 0 || index >= size) return false;

        System.arraycopy(objects, index + 1, objects, index, size - index - 1);
        size--;
        objects[size] = null;
        return true;
    }

    public boolean addAll(T[] elements) {
        int numOfElements = elements.length;

        if (numOfElements == 0) return false;

        increaseCapacity(size + numOfElements);

        System.arraycopy(elements, 0, objects, size, numOfElements);
        size += numOfElements;
        return true;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        for (int i = 0; i < size; i++) {
            if (objects[i] != null) {
                sb.append(objects[i].toString());
                if (i < size - 1) {
                    sb.append(", ");
                }
            }
        }
        sb.append(" ]");
        return sb.toString();
    }
}
