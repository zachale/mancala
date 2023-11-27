//started with 134/145 errors
package mancala;
public class AyoRules extends GameRules {

    public static final long serialVersionUID = 12345678;
    private final MancalaDataStructure board;
    private int deposited = 0;

    /**
     * Constructor to initialize the game board.
     */
    public AyoRules(){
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
        }else {
            capturedStones = capture(stoppingPoint);
        }

        return deposited + capturedStones;
    }   
    
    private void inputCheck(final int startPit, final int playerNum) throws InvalidMoveException{
        if(playerNum == 2 && startPit < 7){
            throw new InvalidMoveException();
        } else if(playerNum == 1 && startPit > 6){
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
            board.addToStore(getPlayer(), capturedStones);
        }

        return capturedStones;
        
    }
    
    @Override
    public int distributeStones(final int startingPoint) {
        int counter = 0;
        int point = startingPoint;
        Countable bucket = new Pit();
        int numStones;

        do{
            
            if(counter == 0){
                numStones = board.removeStones(startingPoint);

            } else {
                
                numStones = bucket.removeStones();

            }
            if(point != SIZE){
                point %= SIZE;
            }

            board.setIterator(point, getPlayer(), true);
            for(int i = 1; i <= numStones; i++){
                bucket = board.next();
                point += bucketIsStoreHandler(bucket,numStones, i);
        
                bucket.addStone();

                if(bucket.getClass().isInstance(new Store())){
                    deposited++;
                }

                counter++; 
            }  

            if(bucket.getClass().isInstance(new Store())){
                break;
            }

        }while(bucket.getStoneCount() > 1);

        return counter;
    }

    private int bucketIsStoreHandler(final Countable bucket, final int numStones, final int index){
        int result;
        if(index+1 > numStones && bucket.getClass().isInstance(new Store())){
            result = 1;
        } else if (!bucket.getClass().isInstance(new Store())){
            result = 1;
        } else {
            result = 0;
        }
        return result;
    }

    @Override
    public int captureStones(final int stoppingPoint){

        final int oppositePit = -stoppingPoint + 13;
        int result;


        if(getNumStones(oppositePit) == 0){
            result = 0;
        } else{
            result = board.removeStones(oppositePit);
        }

        return result;
    }


    

    
}
