package src;

import java.util.function.BiFunction;

// 3rd process
class SearchUtility {
    public static<E> E searchQueue(Queue<E> list, E target, BiFunction<E, E, Boolean> condition)
    {
        Queue<E> temp = new Queue<E>();
        E value;
        E returnValue = null;
        boolean flag = false;
        while(
            (value = list.dequeue()) != null
        )
        {
            temp.enqueue(value);
            if ( condition.apply(value, target) )
            {
                returnValue = value;
                flag = true;
                break;
            }
        }


        if (!flag)
            value = null;

        while(
            (value = list.dequeue()) != null
        )
        {
            temp.enqueue(value);
        }

        while(
            (value = temp.dequeue()) != null
        )
        {
            list.enqueue(value);
        }

        return returnValue;
    }
    
    public static<E> E searchLinkedList(LinkedList<E> list, E target, BiFunction<E, E, Boolean> condition)
    {
        E value;
        while (
            (value = list.getNext()) != null
        )
        {
            if (condition.apply(value, target))
            {
                list.getFirst();
                return value;
            }
        }

        return null;
    }
}