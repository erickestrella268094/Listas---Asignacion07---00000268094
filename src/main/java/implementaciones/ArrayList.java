package implementaciones;

import excepciones.ListException;
import interfaces.IList;

public class ArrayList<T> implements IList<T> {

    private T[] data;
    private int size;
    private static final int DEFAULT_CAPACITY = 10;

    @SuppressWarnings("unchecked")
    public ArrayList() {
        data = (T[]) new Object[DEFAULT_CAPACITY];
        size = 0;
    }

    @Override
    public void add(T o) {
        if (size == data.length) expandCapacity();
        data[size++] = o;
    }

    @Override
    public T get(int i) throws ListException {
        if (isEmpty() || i < 0 || i >= size) throw new ListException("Indice invalido o lista vacia");
        return data[i];
    }

    @Override
    public void set(T o, int i) throws ListException {
        if (isEmpty() || i < 0 || i >= size) throw new ListException("Indice invalido o lista vacia");
        data[i] = o;
    }

    @Override
    public boolean remove(T o) throws ListException {
        if (isEmpty()) throw new ListException("Lista vacia");
        int index = indexOf(o);
        if (index == -1) return false;
        for (int j = index; j < size - 1; j++) data[j] = data[j + 1];
        data[--size] = null;
        return true;
    }

    @Override
    public int indexOf(T o) {
        for (int i = 0; i < size; i++) {
            if (data[i].equals(o)) return i;
        }
        return -1;
    }

    @Override
    public void clear() {
        for (int i = 0; i < size; i++) data[i] = null;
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

    @SuppressWarnings("unchecked")
    private void expandCapacity() {
        T[] newData = (T[]) new Object[data.length * 2];
        System.arraycopy(data, 0, newData, 0, size);
        data = newData;
    }
}





