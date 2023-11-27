package mancala;
public class NoSuchPlayerException extends Exception{
    public static final long serialVersionUID = 12345678;
    /**
     * constructore to initialize the exception
    */
    public NoSuchPlayerException(){
        super();
    }

    /**
     * constructore to initialize the exception with a message
     * @param message the message to give the message
    */
    public NoSuchPlayerException(final String message){
        super(message);
    }
}
