package mancala;
import java.io.Serializable;

public class UserProfile implements Serializable{
    public static final long serialVersionUID = 12345678;
    
    private int numGamesKalah = 0;
    private final static int ONE = 1;
    private final static int TWO = 2;

    private int numGamesAyo = 0;

    private int numGamesKalahWon = 0;
    private int numGamesAyoWon = 0;

    private String name;

    private Player owner;

    /**
     * constructor to intialize the profile
    */
    public UserProfile(){
        setName("guest");
    }

    /**
     * constructor to intialize the profile with a name
     * @param name the name to set too
    */
    public UserProfile(final String newName){
        setName(newName);
    }

    /**
     * set the name to it
     * @param name the name to set too
    */
    public void setName(final String newName){
        name = newName;
    }
    /**
     * get the name of the profile
     * @return the name of the profile
    */
    public String getName(){
        return name;
    }

    /**
     * increase the games won of a specific ruleset
     * @param rules the rules you want to target
    */
    public void increaseGamesWon(final int rules){
        if(rules == ONE){
            numGamesKalahWon++;
        } else if (rules == TWO) {
            numGamesAyoWon++;
        } else{
            throw new RuntimeException("Unknown rule set!");
        } 
    }

    /**
     * increase the games played of a specific ruleset
     * @param rules the rules you want to target
    */
    public void increaseGamesPlayed(final int rules){
        if(rules == ONE){
            numGamesKalah++;
        } else if (rules == TWO) {
            numGamesAyo++;
        } else{
            throw new RuntimeException("Unknown rule set!");
        } 
    }

    /**
     * get the games won of a specific ruleset
     * @return  the rules you want to get
    */
    public int getNumGamesWon(final int rules){
        int num = 0;
        if(rules == ONE){
            num = numGamesKalahWon;
        } else if (rules == TWO) {
            num = numGamesAyoWon;
        } else{
            throw new RuntimeException("Unknown rule set!");
        }
        return num;
    }

    /**
     * get the games played of kalah
     * @return  kalah games played
    */
    public int getNumGamesKalah(){
        return numGamesKalah;
    }

    /**
     * get the games played of ayo
     * @return  ayo games played
    */
    public int getNumGamesAyo(){
        return numGamesAyo;
    }

    /**
     * set the owner of the profile
     * @param owner the player you want to make the owner
    */
    public void setOwner(final Player newOwner){
        owner = newOwner;
    }

    /**
     * get the owner of the profile
     * @return  the owner of the profile
    */
    public Player getOwner(){
        return owner;
    }


    

}
