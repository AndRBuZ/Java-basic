// Важно что бы размер массива elements был равен степени 2

public class HashSet<T> {
    private final int DEFAULT_CAPACITY = 16;
    private Node<T>[] elements;
    private int size;

    public HashSet() {
        size = 0;
        elements = new Node[DEFAULT_CAPACITY];
    }

    private int indexCalculation(T obj) {
        return obj.hashCode() & (elements.length - 1);
    }

    public int getSize() {
        return size;
    }


    public boolean add(T obj) {
        if (size >= elements.length * 0.75) {
            resize();
        }

        if (elements[indexCalculation(obj)] == null) {
            elements[indexCalculation(obj)] = new Node<>(obj, null);
            size++;
        } else {
            Node<T> current = elements[indexCalculation(obj)];

            while (current != null) {
                if (current.value.equals(obj)) return false;

                if (current.next == null) break;
                current = current.next;
            }

            current.next = new Node<>(obj, null);
            size++;
        }
        return true;
    }

    public boolean remove(T obj) {
        int index = indexCalculation(obj);

        Node<T> current = elements[index];
        Node<T> prev = null;

        while (current != null) {
            if (current.value.equals(obj)) {
                if (prev == null) {
                    elements[index] = current.next;
                } else {
                    prev.next = current.next;
                }

                return true;
            }

            prev = current;
            current = current.next;
            size--;
        }
        return false;
    }

    private void resize() {
        int newSize = elements.length * 2;
        Node<T>[] newElements = new Node[newSize];

        for (Node<T> element : elements) {
            while (element != null) {
                int newIndex = indexCalculation(element.value);
                Node<T> next = element.next;
                element.next = newElements[newIndex];
                newElements[newIndex] = element;
                element = next;
            }
        }
        elements = newElements;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        boolean first = true;

        for (Node<T> element : elements) {
            if (element != null) {
                Node<T> current = element;

                while (current != null) {
                    if (!first) {
                        sb.append(", ");
                    } else {
                        first = false;
                    }
                    sb.append(current);
                    current = current.next;
                }
            }
        }
        sb.append(" ]");
        return sb.toString();
    }

    static class Node<T> {
        T value;
        Node<T> next;

        Node(T value, Node<T> next) {
            this.value = value;
            this.next = next;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }
    }
}
