package mancala;

import java.io.Serializable;

/**
 * Abstract class representing the rules of a Mancala game.
 * KalahRules and AyoRules will subclass this class.
 */
public abstract class GameRules implements Serializable {

    public static final long serialVersionUID = 12345678;
    final private MancalaDataStructure gameBoard;
    private int currentPlayer = 1; // Player number (1 or 2)
    private boolean gotBonus = false;
    public static final int SIZE = 12;


    /**
     * Constructor to initialize the game board.
     */
    public GameRules() {
        gameBoard = new MancalaDataStructure();
        gameBoard.setUpPits();
    }

    /**
     * Get the number of stones in a pit.
     *
     * @param pitNum The number of the pit.
     * @return The number of stones in the pit.
     */
    public int getNumStones(final int pitNum) {
        return gameBoard.getNumStones(pitNum);
    }

    /**
     * Get the game data structure.
     *
     * @return The MancalaDataStructure.
     */
    MancalaDataStructure getDataStructure() {
        return gameBoard;
    }

    /**
     * Check if a side (player's pits) is empty.
     *
     * @param pitNum The number of a pit in the side.
     * @return True if the side is empty, false otherwise.
     */
    public boolean isSideEmpty(final int pitNum) {
        int point;
        boolean state = true;

        point = Math.round((float)pitNum / 12);
        point *= 6;
        point += 1;

        
        for(int i = point; i < point+6; i++){
            if(getNumStones(i) != 0){
                state = false;
            }
            
        }

        return state;

    }

    /**
     * Set the current player.
     *
     * @param playerNum The player number (1 or 2).
     */
    public void setPlayer(final int playerNum) {
        currentPlayer = playerNum;
    }

    /**
     * get the current player
     * @return the current player (1 or 2)
     */
    public int getPlayer(){
        return currentPlayer;
    }

    /**
     * Perform a move and return the number of stones added to the player's store.
     *
     * @param startPit  The starting pit for the move.
     * @param playerNum The player making the move.
     * @return The number of stones added to the player's store.
     * @throws InvalidMoveException If the move is invalid.
     */
    public abstract int moveStones(int startPit, int playerNum) throws InvalidMoveException;

    /**
     * Distribute stones from a pit and return the number distributed.
     *
     * @param startPit The starting pit for distribution.
     * @return The number of stones distributed.
     */
    abstract int distributeStones(int startPit);

    /**
     * Capture stones from the opponent's pit and return the number captured.
     *
     * @param stoppingPoint The stopping point for capturing stones.
     * @return The number of stones captured.
     */
    abstract int captureStones(int stoppingPoint);

    /**
     * Register two players and set their stores on the board.
     *
     * @param one The first player.
     * @param two The second player.
     */
    public void registerPlayers(final Player one, final Player two) {
        // this method can be implemented in the abstract class.
        final Store store1 = new Store(1);
        final Store store2 = new Store(2);

        one.setStore(store1);
        two.setStore(store2);

        gameBoard.setStore(store1,1);
        gameBoard.setStore(store2, 2);

        /* make a new store in this method, set the owner
         then use the setStore(store,playerNum) method of the data structure*/
    }

    /**
     * Reset the game board by setting up pits and emptying stores.
     */
    public void resetBoard() {
        gameBoard.setUpPits();
        gameBoard.emptyStores();
    }

    /**
     * Allows you to set whether the current player should get a bonus turn
     * @param state the desired bonus turn state
     */
    public void setBonusMove(final boolean state){
        gotBonus = state;
    }

    /**
     * Register two players and set their stores on the board.
     *
     * @return boolean: If the current player gets a bonus turn.
     */
    public boolean hasBonus(){
        return gotBonus;
    }

    /**
     * Clears stones from all sides of the board and adds them to their respective stores
     */
    public void clearStones(){
        for(int j = 1; j < 3; j++){
            gameBoard.setIterator(12/j, j, false);
            int sum = 0;

            for(int i = 0; i < 6; i++){
                final Countable next = gameBoard.next();
                
                sum  += next.removeStones();
                
            }
            gameBoard.addToStore(j,sum);
        }
    }

    
    private String getTopRowString(final int counter){
        String result;
        if(counter == 0){
            result = "" + gameBoard.next().getStoneCount();
        } else {
            final int next = gameBoard.next().getStoneCount();
            result = getTopRowString(counter - 1) + " " + next;
        }
        return result;
    }

    /**
     * Creates a string to represent the board!
     *
     * @return a string that represents the board
     */
    @Override
    public String toString(){

        final StringBuilder builder = new StringBuilder();
        gameBoard.resetSkip();
        builder.append("---------------------\n");
        gameBoard.setIterator(6, 2, false);
        builder.append(getTopRowString(5));
        builder.append("\n");
        gameBoard.setIterator(12, 1, false);
        for(int i = 0; i < 6; i++){
            final Countable temp = gameBoard.next();
            builder.append( temp.getStoneCount() + " ");
        }
        final int store1 = gameBoard.getStoreCount(1);
        final int store2 = gameBoard.getStoreCount(2);
        builder.append("\n");
        builder.append(store1 + "\n" + store2);
        builder.append("\n");

        
        return builder.toString();
    }
}
