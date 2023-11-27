package ui;


import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.BoxLayout;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.HeadlessException;

import mancala.GameNotOverException;
import mancala.InvalidMoveException;
import mancala.MancalaGame;
import mancala.PitNotFoundException;
import mancala.Player;
import mancala.Saver;
import mancala.UserProfile;
import java.nio.file.Files;
import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.io.IOException;
import java.io.Serializable;

import javax.swing.JFileChooser;


public class MancalaUI extends JFrame {

    public static final long serialVersionUID = 12345678;

    private JPanel gameContainer;
    private PositionAwareButton[][] buttons;
    private JLabel[] info;
    private MancalaGame game = new MancalaGame();
    private UserProfile profile1 = new UserProfile("guest 1");
    private UserProfile profile2 = new UserProfile("guest 2");
    private int currentPlayer;
    private int globalRules = 0;
    private JPanel buttonPanel;
    private final static int ONE = 1;
    private final static int TWO = 2;
    private final static int THREE = 3;
    private final static int TALL = 2;
    private final static int WIDE = 6;

    private final String[] message = {"\nStore","name: "};

    /**
     * constructor to intialize the ui with a title
     * @param title the title of the window
    */
    public MancalaUI(final String title){
        super();
        basicSetUp(title);
    }

    private void basicSetUp(final String title){
        this.setTitle(title);
        buildPanel();
       
    }

    private void buildPanel(){
        gameContainer = new JPanel();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setupGameContainer();
        add(gameContainer, BorderLayout.CENTER);
        add(makeButtonPanel(), BorderLayout.EAST);
        setJMenuBar(makeMenu());
        pack();
    }

    public static void main(final String[] args) {
        final MancalaUI userInter = new MancalaUI("Mancala");
        userInter.setVisible(true);
    }
    
    private void setupGameContainer(){
        gameContainer.add(makeBoard());
    }

    private JPanel makeButtonPanel() {
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.add(makeAyoButton());
        buttonPanel.add(makeKalahButton());
        buttonPanel.add(makeExitGameButton());
        buttonPanel.add(makePlayerInfo());
        return buttonPanel;
       }

    private JButton makeExitGameButton(){
        final JButton exit = new JButton("Quit Game");
        exit.addActionListener(e -> exit());
        exit.setEnabled(false);
        return exit;
    }

    private void exit(){
        
        game.clearSides();
        disableBoard();
        updateView();

        buttonPanel.getComponent(0).setEnabled(true);
        buttonPanel.getComponent(1).setEnabled(true);
        buttonPanel.getComponent(2).setEnabled(false);

        int result = JOptionPane.showConfirmDialog(null, "would you like to save your profile " + profile1.getName()+ "?");

        if(result == 0){
            playerSave(1);
        } 

        result = JOptionPane.showConfirmDialog(null, "would you like to save your profile " + profile2.getName()+ "?");  
        
        if(result == 0){
            playerSave(2);
        }
    }

    private JPanel makePlayerInfo(){
        info = new JLabel[2];
        final JPanel playerInfo = new JPanel();
        playerInfo.setLayout(new BoxLayout(playerInfo, BoxLayout.Y_AXIS));
        playerInfo.add(new JLabel("Player 1 Info:"));
        info[0] = new JLabel("");
        playerInfo.add(info[0]);
        playerInfo.add(new JLabel("Player 2 Info:"));
        info[1] = new JLabel("");
        playerInfo.add(info[1]);
        info[0].setText(message[1] + profile1.getName() + message[0]  + 0);
        info[1].setText(message[1]  + profile2.getName() + message[0]  + 0);
        return playerInfo;
        
    }

    private JButton makeAyoButton() {
        final JButton button = new JButton("New AyoAyo Game");
        button.addActionListener(e -> start(2));
        return button;
    }
    
    private JButton makeKalahButton() {
        final JButton button = new JButton("New Mancala Game");
        button.addActionListener(e -> start(1));
        return button;
    }

    private void start(final int rules){
        if(rules == ONE || rules == TWO){
            globalRules = rules;
            game = new MancalaGame(rules);
            setCurrentPlayer(1);
            game.setPlayers(new Player(profile1), new Player(profile2));
            profile1.increaseGamesPlayed(rules);
            profile2.increaseGamesPlayed(rules);
        } else if (rules == THREE){
            globalRules = game.getRules();
            profile1 = game.getPlayers().get(0).getProfile();
            profile2 = game.getPlayers().get(1).getProfile();
            setCurrentPlayer(game.getCurrentPlayer());
        } else {
            start(1);
        }
        
        // revalidate();
        updateView();
        loadPlayers();
        
        
    }

    private void loadPlayers(){
        int option = JOptionPane.showConfirmDialog(null, "Would you like to load a profile for player 1?");
        if(option == 0){
            playerLoad(1);
        }

        option = JOptionPane.showConfirmDialog(null, "Would you like to load a profile for player 2?");
        if(option == 0){
            playerLoad(2);
        }

        buttonPanel.getComponent(2).setEnabled(true);
        buttonPanel.getComponent(0).setEnabled(false);
        buttonPanel.getComponent(1).setEnabled(false);
    }

    private void setCurrentPlayer(final int player){
        game.setCurrentPlayer(player);
        currentPlayer = player;
    }

    private JPanel makeBoard() {
        final JPanel panel = new JPanel();
        buttons = new PositionAwareButton[TALL][WIDE];
        panel.setLayout(new GridLayout(TALL, WIDE));
        for (int y = 0; y < TALL; y++) {
            for (int x = 0; x < WIDE; x++) {
                buttons[y][x] = new PositionAwareButton();
                buttons[y][x].setAcross(x + 1);
                buttons[y][x].setDown(y + 1);
                buttons[y][x].setEnabled(false);
                buttons[y][x].setText("00");
                
            }
            
        }
        setUpButtons();
        addButtons(panel, WIDE, TALL);
        return panel;
    }

    private void setUpButtons(){
        for (int y = 0; y < 2; y++) {
            for (int x = 0; x < 6; x++) {
                final int pitNum = x+1+(y*6);
                buttons[y][x].setText(Integer.toString(getNumStones(pitNum)));
                buttons[y][x].addActionListener(e -> makeMove(pitNum));
            }
            
        }
    }

    private void addButtons(final JPanel panel,final int wide,final int tall){
        for (int y = tall-1; y >= 0; y--) {
            for (int x = wide- 1; x >= 0; x--) {
                if(y == 0){
                    final int temp = wide-1 - x;
                    panel.add(buttons[y][temp]);
                } else{
                    panel.add(buttons[y][x]);
                }
            }
        }
    }

    private void makeMove(final int pitNum){
        try {
            game.move(pitNum);
        } catch (InvalidMoveException e) {
            throw new RuntimeException(e);
        }  
        if(!game.hasBonus()){
            togglePlayer();
        }
        updateView();
        gameOverHandler();
    }

    private void gameOverHandler(){

        Player winner;
        
        if(game.isGameOver()){
            try {
                winner = game.getWinner();
            } catch (GameNotOverException e){
                winner = new Player(new UserProfile("error"));
            }
            
            if(winner == null){
                gameOverPopUp(winner);
            } else{
                winner.increaseGamesWon(globalRules);
                gameOverPopUp(winner);
            }
            
            disableBoard();
        }


        updateView();
    }

    private void gameOverPopUp(Player winner){
        final String[] options = {"Play Again!", "Quit"};
        try {
            final StringBuilder builder= new StringBuilder();
            if(winner == null){
                builder.append("Its a Tie!");
            } else {
                builder.append("Player ");
                builder.append(winner.getName());
                builder.append(" is the winner!");
            }
            final JPanel tempPanel = new JPanel();
            tempPanel.add(new JLabel(builder.toString()));
            final int result = JOptionPane.showOptionDialog(null,tempPanel, "Game Over!", JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, null);
            if(result == 0){
                start(globalRules);
            } else {
                exit();
            }
        } catch (HeadlessException e) {
            exit();
        }
        
    }

    private void disableBoard(){
        for (int y = 0; y < TWO; y++) {
            for (int x = 0; x < TWO*3; x++) {
                    buttons[y][x].setEnabled(false);
            }
        }
    }

    private void togglePlayer(){
        if(game.getCurrentPlayer() == ONE){
            setCurrentPlayer(2);
        } else {
            setCurrentPlayer(1);
        }
    }

    private JMenuBar makeMenu() {
        JMenuBar menuBar = new JMenuBar();
        final JMenu menu = new JMenu("Save");
        // Customize the menu item label
        final JMenuItem item = new JMenuItem("The Current Game");
        final JMenuItem item2 = new JMenuItem("Player 1");
        final JMenuItem item3 = new JMenuItem("Player 2");
        item.addActionListener(e -> gameSave());
        item2.addActionListener(e -> playerSave(1));
        item3.addActionListener(e -> playerSave(2));
        menu.add(item);
        menu.add(item2);
        menu.add(item3);
        final JMenu menu2 = new JMenu("Load");
        final JMenuItem item4 = new JMenuItem("A Game");
        final JMenuItem item5 = new JMenuItem("Player 1");
        final JMenuItem item6= new JMenuItem("Player 2");
        item4.addActionListener(e -> gameLoad());
        item5.addActionListener(e -> playerLoad(1));
        item6.addActionListener(e -> playerLoad(2));
        menu2.add(item4);
        menu2.add(item5);
        menu2.add(item6);

        final JMenu menu3 = new JMenu("Options");
        final JMenuItem item7 = new JMenuItem("Change Player Name");
        item7.addActionListener(e -> changePlayerName());
        menu3.add(item7);

        final JMenu menu4 = new JMenu("Rules");
        final JMenuItem item8 = new JMenuItem("Click Me");
        item8.addActionListener(e -> rulesPopUp());
        menu4.add(item8);
        
        menuBar.add(menu);
        menuBar.add(menu2);
        menuBar.add(menu3);
        menuBar.add(menu4);
        return menuBar;
    }

    private void rulesPopUp(){
        String message = "Go here for the kalah ruleset!  https://endlessgames.com/wp-content/uploads/Mancala_Instructions.pdf\n" +
                          "The AyoAyo games are similar except the starting pit is skipped, there are no bonus turns,\nand if the stopping pit has stones, you pick those and continue to distribute";
        JOptionPane.showMessageDialog(null, message);
    }

    private void changePlayerName(){
        final String[] options = {"Player 1", "Player 2"};
        final StringBuilder builder = new StringBuilder();
        builder.append("Which player name to change?");
        final JPanel tempPanel = new JPanel();
        tempPanel.add(new JLabel(builder.toString()));
        final int result = JOptionPane.showOptionDialog(null,tempPanel, "Change Name", JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, null);
        if(result == 0){
            changeName(1);
        } else if (result == ONE){
            changeName(2);
        }
    }

    private void changeName(final int player){
        final String result = JOptionPane.showInputDialog("What should the new name be?");
        if(!result.isEmpty()){
            if(player == ONE){
                profile1.getOwner().setName(result);
            } else {
                profile2.getOwner().setName(result);
            }
            
            updatePlayerInfo();
        }   
    }

    private void gameSave(){
        saveFile(game);
        
    }

    private void gameLoad(){
        try {
            game = (MancalaGame) loadFile();
        } catch (IOException e) {
            gameLoad();
        }
        
        updateBoard();
        start(3);
    }
    private void playerSave(final int player){
        if(player == ONE){
            saveFile(profile1);
        } else{
            saveFile(profile2);
        }
    }

    private void playerLoad(final int player){
        try {
            if(player == ONE){
            profile1 = (UserProfile) loadFile();
            } else{
                profile2 = (UserProfile) loadFile();
            }
        } catch (IOException e) {
            playerLoad(player);
        }
        
        updatePlayerInfo();
    }

    protected void updateView() {
        
        updateBoard();
        enableButtons();
        updatePlayerInfo();
        
        
    }

    private void updateBoard(){
        int row;  
        for (int x = 0; x < 12; x++) {
            final int pitNum = x+1;
            row = 0;
            if(x > TWO + THREE){
                row = 1;
            }
            // Updates the text on the buttons
            
            buttons[row][x%6].setText(Integer.toString(getNumStones(pitNum)));            
        }
    }

    private void updatePlayerInfo(){
        info[0].setText("name: " + profile1.getName() + "\nStore: " + getStoreCount(1));
        info[1].setText("name: " + profile2.getName() + "\nStore: " + getStoreCount(2));
    }

    private int getStoreCount(final int player){
        int count;

        if(player == ONE){
            count =  game.getPlayers().get(0).getStoreCount();
        } else {
            count =  game.getPlayers().get(1).getStoreCount();
        }


        return count;
    }

    private void enableButtons(){

        final int secondary = 2 - currentPlayer;

        for(int i = 0; i < 6; i++){

            buttons[secondary][i].setEnabled(false);
            if(getNumStones(i+1+(currentPlayer-1)*6) != 0){
                buttons[currentPlayer - 1][i].setEnabled(true);
            } else if (getNumStones(i+1+(currentPlayer-1)*6) == 0){
                buttons[currentPlayer - 1][i].setEnabled(false);
            }
        }

    }

    private int getNumStones(final int pitNum){
        int result;
        try {
            result = game.getNumStones(pitNum);
        } catch (PitNotFoundException e) {
            result = 0;
        }
        return result;
    }

    private void saveFile(final Serializable object){
        try{
            final String path = JOptionPane.showInputDialog("what do you want the file name to be?");
            Saver.saveObject(object,path);
        } catch(IOException e){
            JOptionPane.showMessageDialog(null,"ERROR SAVING" + e);
        }
    }

    private Serializable loadFile()  throws IOException{
        final Path current = Paths.get(System.getProperty("user.dir"));
        final Path assetsFolder = current.resolve("assets");
        if(!Files.exists(assetsFolder)){
            new File(assetsFolder.toString()).mkdir();
        } 
        final JFileChooser chooser = new JFileChooser(new File("./assets"));
        chooser.showOpenDialog(null);
        try {
            return Saver.loadObject(chooser.getSelectedFile().getPath());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,"ERROR SAVING");
        }
        
        return null;

    }
}