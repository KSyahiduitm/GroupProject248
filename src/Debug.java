package src;
import java.util.Objects;

public class Debug {
    
    public static final class DebugToken {
        private DebugToken() {}
    }

    public static<E> void printQ(Queue<E> ll)
    {
        LinkedList<E> list = ll.getLinkedListDupe(new DebugToken());
        E current = (E) list.getNext();
        while (!Objects.equals(current, null))
        {
            IO.println(current.toString());
            try {
                current = (E) list.getNext();
            } catch (Exception e) {
                break;
            }
        }
    }

    public static <E> void printLL(LinkedList<E> ll)
    {
        ll.getFirst();
        E current;

        while ((current = ll.getNext()) != null)
        {
            IO.println(current.toString());
        }

        ll.getFirst(); // reset cursor back to head for the next caller
    }

    // to print the linked list of the queue itself
    public static <E> void printLL(Queue<E> q)
    {
        LinkedList<E> ll = q.getLinkedListDupe(new DebugToken());
        E current;
        while (!((current = (E) ll.getNext()) == null))
        {
            IO.println(current.toString());
            current = (E) ll.getNext();
            
        }

        ll.getFirst();
    }
}