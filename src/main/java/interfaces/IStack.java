package interfaces;

import excepciones.StackException;

public interface IStack<T> {
    
    void push(T element);//Apilar
    T pop() throws StackException;//Desapilar
    T peek() throws StackException;//Ver cima
    boolean isEmpty();//Esta vacia?
    int size();//Tamaño
}
