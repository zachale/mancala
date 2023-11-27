package mancala;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;

public class MancalaGame implements Serializable{
    public static final long serialVersionUID = 12345678;

    final private ArrayList<Player> players = new ArrayList<>();
    private int current = 1;
    final private int rules = 0;
    private GameRules gameBoard;
    private static final int one = 1;
    private static final int two = 2;

    /**
     * Constructor to initialize the mancala game.
     */
    public MancalaGame(){
        this(1);      
    }

    /**
     * Constructor to initialize the mancala game.
     * @param rules the rules to initialize the game with
     */
    public MancalaGame(final int newRules){
        if(newRules == two){
            gameBoard = new AyoRules();
        } else {
            gameBoard = new KalahRules();
        }
    }

    /**
     *  get the current rule set (1,2)
     * @return the current rule set
     */
    public int getRules(){
        return rules;
    }

    /**
     * Override the current players
     * @param PlayerOne the first player
     * @param PlayerTwo the second player
     */
    public void setPlayers(final Player onePlayer, final Player twoPlayer){
        players.add(onePlayer);
        players.add(twoPlayer);
        gameBoard.registerPlayers(onePlayer, twoPlayer);
        setCurrentPlayer(1);
    } 

    /**
     * get the current player list
     * @return ArrayList of players
     */
    public ArrayList<Player> getPlayers(){
        return players;
    }

    /**
     * get the current player
     * @return the current player (1,2)
     */
    public int getCurrentPlayer(){
        return current;
    }

    /**
     * set the current player
     * @param player player you want to set as the current one
     */
    public void setCurrentPlayer(final int player){
        current = player;
    }

    /**
     * set the rules to another one
     * @param rules the rules you want to change the game too
     */
    public void setBoard(final GameRules theBoard){
        gameBoard = theBoard;
    }

    /**
     * get the current GameRules
     * @return a GameRules
     */
    public GameRules getBoard(){
        return gameBoard;
    }


    /**
     * get if its the bonus turn
     * @return the value of bonus turn (true, false)
     */
    public boolean isBonus(){
        return gameBoard.hasBonus();
    }

    /**
     * get the number of stones in a pit
     * @param pitNum the pit you want target
     */
    public int getNumStones(final int pitNum) throws PitNotFoundException{
        if(pitNum < 1 || pitNum > 12){
            throw new PitNotFoundException();
        }
        return gameBoard.getNumStones(pitNum);
    }

    /**
     * make a move
     * @param startPit the pit you want start your move at
     * @return the number of pits on the current players side
     */
    public int move(final int startPit) throws InvalidMoveException {

        int result;

        gameBoard.moveStones(startPit, current);

        result = sum(current);

        if(result == -1){
            throw new InvalidMoveException();
        }        
        return result;
    }

    
    private int sum(final int player) {
        int total = 0;
        final int start = (int)Math.pow((double)7,(double) player-1);

        try {
            for(int i = start; i < start+6; i++){
                total += getNumStones(i);
            }
        } catch (PitNotFoundException e) {
            total = -1;
        }
        
        return total;
    }

    /**
     * get the number of stones in the players store
     * @param player the player you want to target
     */
    public int getStoreCount(final Player player) throws NoSuchPlayerException{
        if(players.contains(player)){
            return player.getStoreCount();
        } else{
            throw new NoSuchPlayerException();
        }
    }


    /**
     * get the winner
     * @return the winning Player if null, its a draw
     */
    public Player getWinner() throws GameNotOverException{

        Player winner;
        if(isGameOver()){

            clearSides();
            winner = chooseWinner();

        }   else{
            throw new GameNotOverException();
        }

        return winner;
        
    }

    
    private Player chooseWinner(){
        Player winner = null;
        try{
            if(getStoreCount(players.get(0)) > getStoreCount(players.get(1))){
                winner = players.get(0);
            } else if(getStoreCount(players.get(1)) > getStoreCount(players.get(0))){
                winner = players.get(1);
            } 
            

        } catch(NoSuchPlayerException e){
            isGameOver();
        }
        return winner;
    }

    /**
     * clears the board
     */
    public void clearSides(){
        gameBoard.clearStones();
    }

    /**
     * check if the game is over
     * @return true if the game is over
     */
    public boolean isGameOver(){

        boolean state;

        if(gameBoard.isSideEmpty(1) || gameBoard.isSideEmpty(12)){
            state = true;
        } else {
            state = false;
        }

        return state;
        
    }

    /**
     * get if the current player has a bonus turn
     * @return true if the current player has a bonus
    */
    public boolean hasBonus(){
        return gameBoard.hasBonus();
    }
   
    @ Override
    public String toString(){
        final StringBuilder builder = new StringBuilder();
        builder.append(gameBoard);
        return builder.toString();
    }
}
