package mancala;
public class GameNotOverException extends Exception {
    public static final long serialVersionUID = 12345678;

    /**
     * Constructor to initialize the exception.
     * @param message the message that the exception with have
     */
    public GameNotOverException(final String message){
        super(message);
    }
    /**
     * Constructor to initialize the exception.
     */
    public GameNotOverException(){
        super();
    }

    
}
