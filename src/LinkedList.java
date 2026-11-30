package src;
import java.util.function.BiFunction;

public class LinkedList<E>  {
    public Node<E> head;
    private Node<E> tail; // to make some implementation easier
    private Node<E> current;

    private int size;

    LinkedList(E[] initialList, int size) {
        if (initialList == null || size <= 0) {
            return;
        }
        Node<E> current = new Node<E>(initialList[0], null);
        head = current;
        for (int i = 1; i < size; i++) {
            Node<E> newNode = new Node<E>(initialList[i], null);
            current.next = newNode;
            current = newNode;
        }
        this.size = size;
        this.current = head;
        tail = current;
    }

    LinkedList() {
        head = null;
        current = head;
        tail = head;
    }

    E getFirst() {
        if (head == null) {
            return null;
        }
        current = head;
        return head.data;
    }

    E getNext() {
        if (current == null)
            return null;    
        E temp = current.data;
        current = current.next;
        return temp;
    }

    E set(int index, E value) {
        if (index < 0) {
            return null;
        }
        Node<E> temp = head;
        int i = 0;
        while (i < index) {
            if (temp == null)
                return null;
            temp = temp.next;
            i++;
        }
        if (temp == null) {
            return null;
        }
        temp.data = value;
        return value;
    }

    E insert(int index, E value) {
        if (index < 0 || index > size) {
            return null;
        }
        if (index == 0) {
            return insertFront(value);
        }
        Node<E> next = head;
        Node<E> cTail = head;
        int i = 0;
        while (i < index) {
            cTail = next;
            next = next.next;
            i++;
        }
        Node<E> newNode = new Node<E>(value, next);
        cTail.next = newNode;
        if (next == null) {
            tail = newNode;
        }
        size++;
        return value;
    }

    E insertAtBack(E value) {
        Node<E> newTail = new Node<E>(value, null);
        if (head == null)
        {
            tail = newTail;
            head = newTail;
            current = head;
            size++;
            return value;
        }
        tail.next = newTail;
        tail = newTail;
        size++;
        return value;
    }

    E insertFront(E value) {
        Node<E> newHead = new Node<E>(value, this.head);
        if (head == null) {
            tail = newHead;
        }
        head = newHead;
        size++;
        return value;
    }

    // this covers all edge cases
    E remove(int index) {
        if (head == null || index < 0 || index >= size) {
            return null;
        }
        if (index == 0) {
            E data = head.data;
            if (this.current == head) {
                this.current = head.next;
            }
            this.head = head.next;
            if (this.head == null) {
                this.tail = null;
            }
            size--;
            return data;
        }
        Node<E> current = head;
        int i = 0;
        while (i < index - 1) {
            current = current.next;
            i++;
        }
        Node<E> target = current.next;
        E removedData = target.data;
        if (this.current == target) {
            this.current = target.next;
        }
        current.next = target.next;
        if (target == tail) {
            tail = current;
        }
        size--;
        return removedData;
    }

    public int size() {
        return this.size;
    }

    static private<E> Node<E> copyNode(Node<E> target)
    {
        return new Node<E>(target.data, target.next);
    } 

    // this uses insertion sort and mutates the internal linked list nodes.
    public void SortInPlace(BiFunction<E, E, Boolean> comparator) {
        if (size < 2)
            return;

        Node<E> dummy = new Node<E>(null, head);
        Node<E> lastSorted = head;
        Node<E> currentNode = head.next;

        while (currentNode != null) {
            if (comparator.apply(lastSorted.data, currentNode.data)) {
                // Already in the correct position
                lastSorted = currentNode;
            } else {
                // Find insertion position in sorted portion
                Node<E> previousNode = dummy;
                while (previousNode.next != lastSorted &&
                    comparator.apply(previousNode.next.data, currentNode.data)) {
                    previousNode = previousNode.next;
                }

                // Remove currentNode from its current position
                lastSorted.next = currentNode.next;

                // Insert currentNode at the correct position
                currentNode.next = previousNode.next;
                previousNode.next = currentNode;
            }

            currentNode = lastSorted.next;
        }

        current = head;
        head = dummy.next;
        tail = lastSorted;
    }

    //  TODO: remove before submission
    LinkedList<E> duplicateSelf()
    {
        LinkedList<E> newList = new LinkedList<>();
        E value;
        while ((value = this.getNext()) != null)
        {
            newList.insertAtBack(value);
        }
        this.getFirst();
        return newList;
    }
}
