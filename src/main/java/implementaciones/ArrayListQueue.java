package implementaciones;

import interfaces.IQueue;
import excepciones.QueueException;

public class ArrayListQueue<T> extends ArrayList<T> implements IQueue<T> {

    public ArrayListQueue(int capacity) {
        super(); // puedes adaptar para usar capacidad si lo deseas
    }

    @Override
    public void enqueue(T element) {
        add(element);
    }

    @Override
    public T dequeue() throws QueueException {
        if (isEmpty()) throw new QueueException("La cola está vacia");
        T value = null;
        try {
            value = get(0);
            remove(value);
        } catch (Exception e) {
            throw new QueueException("Error al desencolar");
        }
        return value;
    }

    @Override
    public T front() throws QueueException {
        if (isEmpty()) throw new QueueException("La cola esta vacia");
        try {
            return get(0);
        } catch (Exception e) {
            throw new QueueException("Error al obtener frente");
        }
    }

    @Override
    public boolean isEmpty() {
        return super.isEmpty();
    }

    @Override
    public int size() {
        return super.size();
    }
    
    
}




