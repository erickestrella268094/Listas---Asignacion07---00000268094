package implementaciones;

import interfaces.IStack;
import excepciones.StackException;

public class ArrayListStack<T> extends ArrayList<T> implements IStack<T> {

    public ArrayListStack() {
        super();
    }

    @Override
    public void push(T element) {
        add(element);
    }

    @Override
    public T pop() throws StackException {
        if (isEmpty()) throw new StackException("La pila está vacia");
        try {
            int lastIndex = size() - 1;
            T value = get(lastIndex);
            remove(value); // actualiza el tamaño internamente
            return value;
        } catch (Exception e) {
            throw new StackException("Error al desapilar");
        }
    }

    @Override
    public T peek() throws StackException {
        if (isEmpty()) throw new StackException("La pila está vacia");
        try {
            return get(size() - 1);
        } catch (Exception e) {
            throw new StackException("Error al obtener cima");
        }
    }
}
    

