/**
 * Implements a generic queue.
 * 
 * @author Mason Hayward
 * @version 12/6/2026
 */
public class Queue<E> implements QueueInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;
        private Node<E> previous;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
            this.previous = null;
        }
    }

    private Node<E> head;
    private Node<E> tail;

    public Queue()
    {
        head = null;
        tail = null;
    }

    public void enqueue(E element) {
        Node<E> newNode = new Node<>(element, null);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        }
        else {
            newNode.previous = tail;
            tail.next = newNode;
            tail = newNode;
        }
    }

    public E dequeue() {
        E result = null;
        if (!isEmpty()) {
            result = head.value;
            head = head.next;
            if (head == null) {
                tail = null;
            }
            else {
                head.previous = null;
            }
        }
        return result;
    }

    public E getFront() {
        E result = null;
        if (!isEmpty()) {
            result = head.value;
        }
        return result;
    }

    public boolean isEmpty() {
        boolean result = false;
        if (head == null) {
            result = true;
        }
        return result;
    }

    public void clear() {
        head = null;
        tail = null;
    }

    public String toString() {
        String result = "";
        Node<E> finger = head;

        while (finger != null) {
            if (finger != head) {
                result += " ";
            }
            result += finger.value;
            finger = finger.next;
        }
        return result;
    }
}
