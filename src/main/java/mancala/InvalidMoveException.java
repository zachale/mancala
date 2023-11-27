package mancala;
public class InvalidMoveException extends Exception{
    public static final long serialVersionUID = 12345678;

    /**
     * Constructor to initialize the exception.
     * @param message message to show in exception
     */
    public InvalidMoveException(final String message){
        super(message);
    }

    /**
     * Constructor to initialize the exception.
     */
    public InvalidMoveException(){
        super();
    }

    /**
     * Constructor to initialize the exception.
     * @param e throwable to initialize the constructor
     */
    public InvalidMoveException(final Throwable exception){
        super(exception);
    }
}
