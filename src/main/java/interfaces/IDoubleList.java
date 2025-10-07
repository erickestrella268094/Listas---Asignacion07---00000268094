package interfaces;

import excepciones.ListException;

public interface IDoubleList<T> extends IList<T>{
    int lastIndexOf(T o);
    T removeLast() throws ListException;
}
