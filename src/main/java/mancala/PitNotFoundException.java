package mancala;
public class PitNotFoundException extends Exception{
     /**
     * constructore to initialize the exception
    */
    public PitNotFoundException(){
        super();
    }
     /**
     * constructore to initialize the exception with an exception
     * @param message the message you want to apply
    */
    public PitNotFoundException(final String message){
        super(message);
    }
}
