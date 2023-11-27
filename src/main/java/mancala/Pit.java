package mancala;

import java.io.Serializable;

public class Pit implements Serializable, Countable{
    public static final long serialVersionUID = 12345678; 

    private int totalStones;

     /**
     * constructore to initialize the pit
    */
    public Pit(){
        totalStones = 0;
    }
     /**
     * get the stone count
     * @return the stone count
    */
    public int getStoneCount(){
        return totalStones;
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
    public String toString(){
        return ""+totalStones;
    }
}
