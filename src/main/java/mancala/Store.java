package mancala;
import java.io.Serializable;
public class Store implements Serializable, Countable{
    
    public static final long serialVersionUID = 12345678;

    private int owner = 0;
    private int totalStones = 0;

    /**
     * constructor to initialize the store
    */
    public Store(){

    }
    /**
     * constructor to initialize the store
     * @param player the player you want to set as the owner
    */
    public Store(final int player){
        setOwner(player);
    }

    /**
     * set the owner of the store
     * @param player the player to use as the owner
    */
    public void setOwner(final int player){
        owner = player;
    }
    /**
     * get the owner of the store
     * @return the owner of the store
    */
    public int getOwner(){
        return owner;
    }
    @Override
    public void addStone(){
        totalStones += 1;
    }
    @Override
    public void addStones(final int amount){
        totalStones += amount;
    }
    @Override
    public int removeStones(){
        final int stones = getStoneCount();
        resetStones();
        return stones;
    }
    private void resetStones(){
        totalStones = 0;
    }
    @Override
    public int getStoneCount(){
        return totalStones;
    }
    /**
     * get the total stones 
     * @return the total stones in the store
    */
    public int getTotalStones(){
        return totalStones;
    }

    /**
     * empty the store
     * @return the total of stones removed
    */
    public int emptyStore(){
        final int stones = getTotalStones();
        addStones(-getTotalStones());
        return stones;
    }
    

    @Override
    public String toString(){
        String result;
        if(owner == 0){
            result = ""+totalStones;
        } else{
            result = "Player " + owner+ " store: " + totalStones;
        }
        return result;
    }
}
