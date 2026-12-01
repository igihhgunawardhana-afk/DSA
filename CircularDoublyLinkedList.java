public class CircularDoublyLinkedList<T> {
    private static class Node<T> {
        T data;
        Node<T> next;
        Node<T> prev;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> head;
    private int size;

    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            head.next = head;
            head.prev = head;
        } else {
            Node<T> tail = head.prev;
            newNode.next = head;
            newNode.prev = tail;
            tail.next = newNode;
            head.prev = newNode;
        }
        size++;
    }

    public void addFirst(T data) {
        add(data);
        head = head.prev;
    }

    public T removeFirst() {
        if (head == null) return null;
        T removed = head.data;
        if (size == 1) {
            head = null;
        } else {
            Node<T> tail = head.prev;
            head = head.next;
            head.prev = tail;
            tail.next = head;
        }
        size--;
        return removed;
    }

    public T removeLast() {
        if (head == null) return null;
        if (size == 1) return removeFirst();
        Node<T> tail = head.prev;
        T removed = tail.data;
        tail.prev.next = head;
        head.prev = tail.prev;
        size--;
        return removed;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void displayForward() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node<T> current = head;
        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (current != head);
        System.out.println();
    }

    public void displayBackward() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node<T> current = head.prev;
        Node<T> tail = current;
        do {
            System.out.print(current.data + " ");
            current = current.prev;
        } while (current != tail);
        System.out.println();
    }

    public static void main(String[] args) {
        CircularDoublyLinkedList<Integer> list = new CircularDoublyLinkedList<>();
        list.add(10);
        list.add(20);
        list.addFirst(5);
        list.displayForward();
        list.displayBackward();
        list.removeFirst();
        list.removeLast();
        list.displayForward();
    }
}
