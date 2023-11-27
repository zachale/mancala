//started with 134/145 errors
package mancala;
public class KalahRules extends GameRules {

    public static final long serialVersionUID = 12345678;
    private final MancalaDataStructure board;
    private int deposited = 0;

    /**
     * Constructor to initialize the game board.
     */
    public KalahRules(){
        super();
        board = getDataStructure();
    }

    @Override
    public int moveStones(final int startPit, final int playerNum) throws InvalidMoveException{
        int capturedStones;
        
        setPlayer(playerNum);
       
        int stoppingPoint = getNumStones(startPit) + startPit;

        while(stoppingPoint > 12){
            stoppingPoint -= 12;
        }

        setBonusMove(false);

        inputCheck(startPit, playerNum);
        
        distributeStones(startPit);            
        
        stoppingPoint -= deposited;

        while(stoppingPoint <= 0){
            stoppingPoint += 12;
        }

        if(hasBonus()){
            capturedStones = 0;
        } else {
            capturedStones = capture(stoppingPoint);
        }
            
        return deposited + capturedStones;
    }    

    private void inputCheck(final int startPit, final int playerNum) throws InvalidMoveException{
        if(playerNum == 2 && startPit <= 6){
            throw new InvalidMoveException();
        } else if(playerNum == 1 && startPit >= 7){
            throw new InvalidMoveException();
        }
    }
    
    private int capture(final int stoppingPoint) {
        int capturedStones;

        if(getNumStones(stoppingPoint) == 1 && getPlayer() == 2 && stoppingPoint > 6){
            capturedStones = captureStones(stoppingPoint);
        } else if (getNumStones(stoppingPoint) == 1 && getPlayer() == 1 && stoppingPoint < 7){
            capturedStones = captureStones(stoppingPoint);
        } else {
            capturedStones = 0;
        }

        if(capturedStones!=0){
            board.addToStore(getPlayer(), capturedStones+1);
        }

        return capturedStones + 1;
        
    }
    
    @Override
    public int distributeStones(final int startingPoint) {
        int counter;
        final int numStones = board.removeStones(startingPoint);
        
        board.setIterator(startingPoint, getPlayer(), false);
        for(counter = 1; counter <= numStones; counter++){
            final Countable bucket = board.next();
            if(counter+1 > numStones && bucket.getClass().isInstance(new Store())){
                setBonusMove(true);
            }
            if(bucket.getClass().isInstance(new Store())){
                deposited++;
            }
            bucket.addStone();
        }   

        return counter;
    }

    @Override
    public int captureStones(final int stoppingPoint){

        final int oppositePit = -stoppingPoint + 13;
        int capturedStones;


        if(getNumStones(oppositePit) == 0){
            capturedStones = 0;
        } else {
            capturedStones = board.removeStones(oppositePit);
            board.removeStones(stoppingPoint);
        }

        

        return capturedStones;
    }


    

    
}
