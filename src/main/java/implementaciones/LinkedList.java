package implementaciones;

import excepciones.ListException;
import interfaces.IList;

public class LinkedList<T> implements IList<T> {

    private class Node {
        T data;
        Node next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node head;
    private int size;

    public LinkedList() {
        head = null;
        size = 0;
    }

    @Override
    public void add(T o) {
        Node newNode = new Node(o);
        if (head == null) head = newNode;
        else {
            Node current = head;
            while (current.next != null) current = current.next;
            current.next = newNode;
        }
        size++;
    }

    @Override
    public T get(int i) throws ListException {
        if (isEmpty() || i < 0 || i >= size) throw new ListException("Indice invalido o lista vacia");
        Node current = head;
        for (int j = 0; j < i; j++) current = current.next;
        return current.data;
    }

    @Override
    public void set(T o, int i) throws ListException {
        if (isEmpty() || i < 0 || i >= size) throw new ListException("Indice invalido o lista vacia");
        Node current = head;
        for (int j = 0; j < i; j++) current = current.next;
        current.data = o;
    }

    @Override
    public boolean remove(T o) throws ListException {
        if (isEmpty()) throw new ListException("Lista vacía");
        if (head.data.equals(o)) {
            head = head.next;
            size--;
            return true;
        }
        Node current = head;
        while (current.next != null) {
            if (current.next.data.equals(o)) {
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    @Override
    public int indexOf(T o) {
        Node current = head;
        int index = 0;
        while (current != null) {
            if (current.data.equals(o)) return index;
            current = current.next;
            index++;
        }
        return -1;
    }

    @Override
    public void clear() {
        head = null;
        size = 0;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }
}





