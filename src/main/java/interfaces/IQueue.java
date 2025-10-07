package interfaces;

import excepciones.QueueException;

public interface IQueue<T> {
    void enqueue(T element);
    T dequeue() throws QueueException;
    T front() throws QueueException;
    boolean isEmpty();
    int size();
}