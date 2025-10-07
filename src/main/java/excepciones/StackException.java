package excepciones;

public class StackException extends Exception{

    public StackException(String message) {
        super(message);
    }
    
    public StackException(){
        super("Error en la operacion de pila");
    }
}
