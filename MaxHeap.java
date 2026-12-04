import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class MaxHeap<T> {
    private final List<T> items = new ArrayList<>();
    private final Comparator<? super T> comparator;

    public MaxHeap(Comparator<? super T> comparator) {
        this.comparator = Objects.requireNonNull(comparator, "comparator");
    }

    public void add(T item) {
        items.add(Objects.requireNonNull(item, "item"));
        siftUp(items.size() - 1);
    }

    public T peekMax() {
        return items.isEmpty() ? null : items.get(0);
    }

    public T removeMax() {
        if (items.isEmpty()) {
            return null;
        }

        T maximum = items.get(0);
        T lastItem = items.remove(items.size() - 1);
        if (!items.isEmpty()) {
            items.set(0, lastItem);
            siftDown(0);
        }
        return maximum;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int size() {
        return items.size();
    }

    private void siftUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / 2;
            if (comparator.compare(items.get(index), items.get(parentIndex)) <= 0) {
                return;
            }
            swap(index, parentIndex);
            index = parentIndex;
        }
    }

    private void siftDown(int index) {
        int size = items.size();
        while (true) {
            int leftChild = 2 * index + 1;
            int rightChild = leftChild + 1;
            int largest = index;

            if (leftChild < size
                    && comparator.compare(items.get(leftChild), items.get(largest)) > 0) {
                largest = leftChild;
            }
            if (rightChild < size
                    && comparator.compare(items.get(rightChild), items.get(largest)) > 0) {
                largest = rightChild;
            }
            if (largest == index) {
                return;
            }

            swap(index, largest);
            index = largest;
        }
    }

    private void swap(int firstIndex, int secondIndex) {
        T temporary = items.get(firstIndex);
        items.set(firstIndex, items.get(secondIndex));
        items.set(secondIndex, temporary);
    }
}
