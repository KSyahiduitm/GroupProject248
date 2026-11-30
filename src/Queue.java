package src;
import java.util.Objects;

public class Queue<E> {
    public LinkedList<E> ownList;
    private int size;

    Queue(E[] initialList, int len) {
        this.ownList = new LinkedList<>();
        for (int i = 0; i < len; i++) {
            ownList.insertAtBack(initialList[i]);
            size++;
        }
    }

    Queue()
    {
        this.ownList = new LinkedList<>();
        size = 0;
    }

    public E getCurrent() {
        return ownList.getFirst();
    }

    public E dequeue() {
        size--;
        return this.ownList.remove(0);
    }

    public E enqueue(E value) {
        size++;
        return ownList.insertAtBack(value);
    }

    // TODO: delete before submission
    public LinkedList<E> getLinkedListDupe(Debug.DebugToken token) {
        Objects.requireNonNull(token, "Unauthorized access: valid DebugToken required.");
        return ownList.duplicateSelf();
    }

    public int size() {
        return this.size;
    }
}
