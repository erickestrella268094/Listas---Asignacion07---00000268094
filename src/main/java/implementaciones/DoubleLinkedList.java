package implementaciones;

import interfaces.IDoubleList;
import excepciones.ListException;

public class DoubleLinkedList<T> implements IDoubleList<T> {

    private class Node {
        T data;
        Node next;
        Node prev;

        Node(T data) {
            this.data = data;
        }
    }

    private Node head, tail;
    private int size;

    public DoubleLinkedList() {
        head = tail = null;
        size = 0;
    }

    @Override
    public void add(T o) {
        Node newNode = new Node(o);
        if (head == null) head = tail = newNode;
        else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    @Override
    public T get(int i) throws ListException {
        if (i < 0 || i >= size) throw new ListException("Indice invalido");
        Node current = head;
        for (int j = 0; j < i; j++) current = current.next;
        return current.data;
    }

    @Override
    public void set(T o, int i) throws ListException {
        if (i < 0 || i >= size) throw new ListException("Indice invalido");
        Node current = head;
        for (int j = 0; j < i; j++) current = current.next;
        current.data = o;
    }

    @Override
    public boolean remove(T o) throws ListException {
        if (isEmpty()) throw new ListException("Lista vacia");
        Node current = head;
        while (current != null) {
            if (current.data.equals(o)) {
                if (current == head) head = current.next;
                if (current == tail) tail = current.prev;
                if (current.prev != null) current.prev.next = current.next;
                if (current.next != null) current.next.prev = current.prev;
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
    public int lastIndexOf(T o) {
        Node current = tail;
        int index = size - 1;
        while (current != null) {
            if (current.data.equals(o)) return index;
            current = current.prev;
            index--;
        }
        return -1;
    }

    @Override
    public T removeLast() throws ListException {
        if (isEmpty()) throw new ListException("Lista vacia");
        T data = tail.data;
        if (head == tail) head = tail = null;
        else {
            tail = tail.prev;
            tail.next = null;
        }
        size--;
        return data;
    }

    @Override
    public void clear() {
        head = tail = null;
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






