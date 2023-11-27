package mancala;

import java.io.Serializable;

public class Player implements Serializable {

    public static final long serialVersionUID = 12345678;

    private String playerName = "";
    private Store playerStore;
    private UserProfile profile = new UserProfile();

     /**
     * constructore to initialize the player
    */
    public Player(){

    }

     /**
     * constructore to initialize the exception with a user profile
     * @param profile the user profile to set up with the player
    */
    public Player(final UserProfile newProfile){
        setName(newProfile.getName());
        profile = newProfile;
        profile.setOwner(this);
    }

    /**
     * increase the games won
     * @param rules the rules you want to increase
    */
    public void increaseGamesWon(final int rules){
        profile.increaseGamesWon(rules);
    }

     /**
     * get the name of the player
     * @return the name of the player
    */
    public String getName(){
        return playerName;
    }

    /**
     * set the user profile manually
     * @param profile the profile you want to use
    */
    public void setProfile(final UserProfile newProfile){
        profile = newProfile;
    }

    /**
     * get the profile of the player
     * @return the profile of the player
    */
    public UserProfile getProfile(){
        return profile;
    }

    /**
     * set the name of the player
     * @param name the new name for the player
    */
    public void setName(final String name){
        playerName = name;
        profile.setName(name);
    }

    /**
     * set the store
     * @param store the new store
    */
    public void setStore(final Store store){
        playerStore = store;
    }

    /**
     * get the store of the player
     * @return the store of the player
    */
    public Store getStore(){
        return playerStore;
    }

    /**
     * get the store count of the player
     * @return the store count of the player
    */
    public int getStoreCount(){
        return playerStore.getTotalStones();
    }

    @Override
    public String toString(){
        return playerName;
    }

}
