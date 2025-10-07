package interfaces;

import excepciones.ListException;

public interface IList<T> {
    void add(T o);
    T get(int i) throws ListException;
    void set(T o, int i) throws ListException;
    boolean remove(T o) throws ListException;
    int indexOf(T o);
    void clear();
    boolean isEmpty();
    int size();
}
