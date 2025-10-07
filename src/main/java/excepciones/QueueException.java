package excepciones;

public class QueueException extends Exception{
        
    public QueueException(String message) {
        super(message);
    }
    
    public QueueException(){
        super("Error en la operacion de pila");
    }


}
