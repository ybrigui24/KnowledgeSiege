package game;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.lang.classfile.AnnotationValue.OfAnnotation;
import java.nio.channels.NonWritableChannelException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import javax.swing.plaf.basic.BasicOptionPaneUI.ButtonActionListener;
import javax.swing.table.DefaultTableModel;

import characters.Keeper;
import characters.Player;
import characters.SL;
import characters.TA;
import gamegui.LogInFrame;
import gamegui.MainFrame;
import gamegui.ScoreBoard;
import characters.Prof;
import shotbox.ShotBox;
import shotbox.QuestionBox;
import shotbox.InfoBox;
import user.User;
import user.UserUtil;
import user.GameSession;

/**
 * main class of game. runs the game logic.
 */
public class GameEngine {
   

   
    private Player player;
    private int avatarSelection = 0;
    private boolean loggedIn = false;
    private User user;
    private int currentLevel;
    private boolean isGameOver;
    private int winScore;
    private Timer gameTimer;
    private DefaultTableModel scoreTable;
    
    private String question;
    private String info;
    private List<Keeper> currentKeepers;
    private List<ShotBox> currentShotBoxes;
    private List<SL> sls;
    private List<TA> tas;
    private List<Prof> profs;
    
    private static final SecureRandom RNG = new SecureRandom();
    
    
    
    public static void main(String[] args) {
		
		
		GameEngine engine = new GameEngine();
		LogInFrame loginFrame = new LogInFrame(engine);
		loginFrame.setVisible(true);
	}
    

    /**
     * Construtor. Creates the different SLs, TAs and Profs.
     */
    public GameEngine() {
    	
    	sls = new ArrayList<SL>();
    	tas = new ArrayList<TA>();
    	profs = new ArrayList<Prof>();
    	currentKeepers = new ArrayList<Keeper>();
    	currentShotBoxes = new ArrayList<ShotBox>();
    	
    	
    	SL SL1 = new SL(RNG.nextInt(Constants.KEEPER_WIDTH/2, Constants.SCREEN_WIDTH - (Constants.KEEPER_WIDTH/2)), Constants.KEEPER_Y, "data/images/keeper/SL1.png");
    	SL SL2 = new SL(RNG.nextInt(Constants.KEEPER_WIDTH/2, Constants.SCREEN_WIDTH - (Constants.KEEPER_WIDTH/2)), Constants.KEEPER_Y, "data/images/keeper/SL2.png");
    	SL SL3 = new SL(RNG.nextInt(Constants.KEEPER_WIDTH/2, Constants.SCREEN_WIDTH - (Constants.KEEPER_WIDTH/2)), Constants.KEEPER_Y, "data/images/keeper/SL3.png");
    	SL SL4 = new SL(RNG.nextInt(Constants.KEEPER_WIDTH/2, Constants.SCREEN_WIDTH - (Constants.KEEPER_WIDTH/2)), Constants.KEEPER_Y, "data/images/keeper/SL4.png");
    	SL SL5 = new SL(RNG.nextInt(Constants.KEEPER_WIDTH/2, Constants.SCREEN_WIDTH - (Constants.KEEPER_WIDTH/2)), Constants.KEEPER_Y, "data/images/keeper/SL5.png");
    	SL SL6 = new SL(RNG.nextInt(Constants.KEEPER_WIDTH/2, Constants.SCREEN_WIDTH - (Constants.KEEPER_WIDTH/2)), Constants.KEEPER_Y, "data/images/keeper/SL6.png");
    	SL SL7 = new SL(RNG.nextInt(Constants.KEEPER_WIDTH/2, Constants.SCREEN_WIDTH - (Constants.KEEPER_WIDTH/2)), Constants.KEEPER_Y, "data/images/keeper/SL7.png");
    	SL SL8 = new SL(RNG.nextInt(Constants.KEEPER_WIDTH/2, Constants.SCREEN_WIDTH - (Constants.KEEPER_WIDTH/2)), Constants.KEEPER_Y, "data/images/keeper/SL8.png");
    	sls.add(SL1);
    	sls.add(SL2);
    	sls.add(SL3);
    	sls.add(SL4);
    	sls.add(SL5);
    	sls.add(SL6);
    	sls.add(SL7);
    	sls.add(SL8);
    	
    	TA TA1 = new TA(RNG.nextInt(Constants.KEEPER_WIDTH/2, Constants.SCREEN_WIDTH - (Constants.KEEPER_WIDTH/2)), Constants.KEEPER_Y, "data/images/keeper/TA1.png");
    	TA TA2 = new TA(RNG.nextInt(Constants.KEEPER_WIDTH/2, Constants.SCREEN_WIDTH - (Constants.KEEPER_WIDTH/2)), Constants.KEEPER_Y, "data/images/keeper/TA2.png");
    	TA TA3 = new TA(RNG.nextInt(Constants.KEEPER_WIDTH/2, Constants.SCREEN_WIDTH - (Constants.KEEPER_WIDTH/2)), Constants.KEEPER_Y, "data/images/keeper/TA3.png");
    	TA TA4 = new TA(RNG.nextInt(Constants.KEEPER_WIDTH/2, Constants.SCREEN_WIDTH - (Constants.KEEPER_WIDTH/2)), Constants.KEEPER_Y, "data/images/keeper/TA4.png");
    	TA TA5 = new TA(RNG.nextInt(Constants.KEEPER_WIDTH/2, Constants.SCREEN_WIDTH - (Constants.KEEPER_WIDTH/2)), Constants.KEEPER_Y, "data/images/keeper/TA5.png");
    	tas.add(TA1);
    	tas.add(TA2);
    	tas.add(TA3);
    	tas.add(TA4);
    	tas.add(TA5);

    	Prof Prof1 = new Prof(RNG.nextInt(Constants.KEEPER_WIDTH/2, Constants.SCREEN_WIDTH - (Constants.KEEPER_WIDTH/2)), Constants.KEEPER_Y, "data/images/keeper/Prof1.png");
    	Prof Prof2 = new Prof(RNG.nextInt(Constants.KEEPER_WIDTH/2, Constants.SCREEN_WIDTH - (Constants.KEEPER_WIDTH/2)), Constants.KEEPER_Y, "data/images/keeper/Prof2.png");
    	profs.add(Prof1);
    	profs.add(Prof2);
    	
    	
    	
    	question = "";
        info = "";


    	
    	
       
    	
    	
    	
    	
    }

    

    /**
     * This sort of becomes the game engines main method. it starts the game by creating the main frame, assigning the player and starting the timer that keeps calling update(), sets the score, health, question text, info text and repaints the main frame.
     */
    public void startGame() {
    	
    	MainFrame mainFrame = new MainFrame(this);
    	mainFrame.setVisible(true);
    	player = new Player(Constants.PLAYER_START_X, Constants.PLAYER_START_Y, user.getAvatarNumber());
        isGameOver   = false;
        currentLevel = 1;
        GameLogger.log("Game Started!");
        setupLevel(currentLevel);
        /*System.out.println("Keepers: " + currentKeepers.size() + " -> " +
        	    currentKeepers.stream()
        	                  .map(k -> k.getClass().getSimpleName()+"@"+k.getX()+","+k.getY())
        	                  .collect(Collectors.joining(", "))
        	);*/

        
       
        
        
        gameTimer = new Timer(50, new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		
        		
        		
        		
        		
        		
        		update(mainFrame);
        		mainFrame.getHealthBar().setValue(player.getHP());
        		mainFrame.getScoreLabel().setText(String.valueOf(player.getScore()));
        		
        		mainFrame.getQuestionLabel().setText("Question: " + question);
        		mainFrame.getInfoLabel().setText("Info: " + info);
        		
        		mainFrame.repaint();
        		
        		
        		
        		
        	

        	}
        	});
        
        
        gameTimer.start();
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
    

    /**
     * @param level
     * 
     * Sets up levels by adjusting the winscore and assigning keeprs to current keepers.
     */
    private void setupLevel(int level) {
        
        currentLevel = level;
        
        if (level == 1) {
        	
        	winScore = 50;
        	
        	List<SL> tempSls = new ArrayList<>(sls);
        	Collections.shuffle(tempSls, RNG);
        	
            currentKeepers.addAll(tempSls.subList(0, 4));
        		
        		
        		
        		
        	
        	
        	
        	
        	
        	
        	
        	
        	
        } else if (level == 2) {
        	
        	winScore = 100;
        	
        	List<Keeper> tempKeepers =  List.copyOf(currentKeepers);
        	//System.err.println("here"+ currentKeepers + tempKeepers);
        	
        	currentKeepers.clear();
        	//System.err.println("here"+ currentKeepers+tempKeepers);
        	
        	for (Keeper keeper : sls) {
        		
        		if (!tempKeepers.contains(keeper)) {
        			currentKeepers.add(keeper);
        		}
        		
        	}
        	
        	
        	List<TA> tempTas = new ArrayList<>(tas);
        	Collections.shuffle(tempTas, RNG);
        	
            currentKeepers.addAll(tempTas.subList(0, 2));
        	
        	
        	
        	
        
        	
        	
        } else if (level == 3) {
        	
        	winScore = 150;
        	
            List<Keeper> temp = currentKeepers;
        	
        	currentKeepers.clear();
        	
        	for (Keeper keeper : tas) {
        		
        		if (!temp.contains(keeper)) {
        			currentKeepers.add(keeper);
        		}
        		
        	}
        	
            currentKeepers.addAll(profs);
        }
        
        
        
        GameLogger.log("Starting level " + currentLevel);
    }



    /**
     * @param currentWindow
     * 
     * checks if game is over, then randomly spawns shotboxes by calling spawnShotBoxes. After that it moves the keepers, shotboxes and removes any shotboxes that hit the bottom of the play area. Later, it asses if it should end the game or level up based on health and score.
     */
    public void update(JFrame currentWindow) {
        
    	if (isGameOver) {
        	
        	return;
        }
    	
    	
    	
    	if(currentShotBoxes.isEmpty() | currentShotBoxes.size() <=10) {
    		if (RNG.nextInt(7) == 1) {
        		spawnShotBoxes();
        	}
    		
    	}
    	
    	
        for (Keeper k : currentKeepers) {
        	
        	k.move(player);
        }
        
        if (!currentShotBoxes.isEmpty()) {
        	
        	for (int i = currentShotBoxes.size() - 1; i >= 0; i--) {
                
                currentShotBoxes.get(i).move();

                
                if (currentShotBoxes.get(i).getY() >= Constants.SCREEN_HEIGHT - currentShotBoxes.get(i).getHeight()) {
                    currentShotBoxes.remove(i);
                    continue;
                }
        	
        }
        
        	
        }
        
       
        checkCollisions();
        
       
        if (player.getHP() <= 0) {
        	
            endGame(false, currentWindow);
        
        } else if (player.getScore() >= winScore) {
            
        	levelUp(currentWindow);
        }
    }

    /**
     * Spawns shotboxes from a dropping keepers by adding them to the currentShotBoxes list.
     */
    private void spawnShotBoxes() {
    	
    	
    	
    	int chance = RNG.nextInt(10);
    	
    	Keeper droppingKeeper = currentKeepers.get(RNG.nextInt(currentKeepers.size()));
    	
    	if (droppingKeeper instanceof SL) {
    		
    		if (chance > 6) {
    			
    			currentShotBoxes.add(new QuestionBox(droppingKeeper, ContentLoader.loadSlQuestions().get(RNG.nextInt(10))));
    			
    			
    			
    		} else {
    			
    			currentShotBoxes.add(new InfoBox(droppingKeeper, ContentLoader.loadSlInfo().get(RNG.nextInt(10))));
    			
    		}
    		
    	} else if (droppingKeeper instanceof TA) {
    		
           if (chance > 4) {
    			
    			currentShotBoxes.add(new QuestionBox(droppingKeeper, ContentLoader.loadTaQuestions().get(RNG.nextInt(10))));
    			
    			
    			
    		} else {
    			
    			currentShotBoxes.add(new InfoBox(droppingKeeper, ContentLoader.loadTaInfo().get(RNG.nextInt(10))));
    			
    		}
    		
    		
    		
    	} else {
    		
    		
            if (chance > 1) {
    			
    			currentShotBoxes.add(new QuestionBox(droppingKeeper, ContentLoader.loadProfQuestions().get(RNG.nextInt(10))));
    			
    			
    			
    		} else {
    			
    			currentShotBoxes.add(new InfoBox(droppingKeeper, ContentLoader.loadProfInfo().get(RNG.nextInt(10))));
    			
    		}
    		
    		
    		
    		
    	}
    	
    	
    	
    	
    	
    	
       
    }

    /**
     * Checks collisions using the collison checker class, if there is indeed a collision the 
     */
    private void checkCollisions() {
    	
    	List<ShotBox> hitPlayer = new ArrayList<ShotBox>();
    	
    	for (ShotBox sb : currentShotBoxes) {
    		
    		if (CollisionChecker.check(sb, player)) {
    			
    			if (sb instanceof QuestionBox) {
    				
    				question = sb.getText();
    				
    				
    				
    				
    				if (sb.getKeeper() instanceof SL) {
    					
    					player.decreaseHP(Constants.SL_BOX_DAMAGE);
    					GameLogger.log(user.getUsername()+" got hit with a question! 5HP lost :(");
						
					} else if (sb.getKeeper() instanceof TA) {
						
    					player.decreaseHP(Constants.TA_BOX_DAMAGE);
    					GameLogger.log(user.getUsername()+" got hit with a question! 10HP lost :(");
						
					} else if (sb.getKeeper() instanceof Prof) {
						
    					player.decreaseHP(Constants.PROF_BOX_DAMAGE);
    					GameLogger.log(user.getUsername()+" got hit with a question! 20HP lost :(");
						
					}
    				
    				
    			} else if (sb instanceof InfoBox) {
    				
    				info = sb.getText();
    				if (sb.getKeeper() instanceof SL) {
    					
    					player.increaseScore(Constants.SL_BOX_POINTS);
    					GameLogger.log(user.getUsername()+" gathered some knowledge! 10 points gained :)");
    					
						
					} else if (sb.getKeeper() instanceof TA) {
						
    					player.increaseScore(Constants.TA_BOX_POINTS);
    					GameLogger.log(user.getUsername()+" gathered some knowledge! 20 points gained :)");
						
					} else if (sb.getKeeper() instanceof Prof) {
						
    					player.increaseScore(Constants.PROF_BOX_POINTS);
    					GameLogger.log(user.getUsername()+" gathered some knowledge! 30 points gained :)");
						
					}
    				
    				
    			}
    			
    			hitPlayer.add(sb);
    		}
    		
    		
    	}
    	
    	currentShotBoxes.removeAll(hitPlayer);

    }

    /**
     * @param currentWindow
     * 
     * Increments current level and calls setup on the next level.
     */
    private void levelUp(JFrame currentWindow) {
    	
    	currentLevel += 1;
    	
    	if(currentLevel >= 4) {
    		
    		endGame(true, currentWindow);
    		
    	} else {
    		
    		
    		
    		setupLevel(currentLevel);
    		
    	}
    	
    	
        
    	
    	 
    }

    /**
     * @param victory
     * @param currentWindow
     * 
     * Ends game, displays win or loss status in a pop-up, then calls showScoreBoard to shows the scoreboard.
     */
    private void endGame(boolean victory, JFrame currentWindow) {
    	
    	isGameOver= true;
    	currentKeepers.clear();
    	currentShotBoxes.clear();
    	user.setHighScore( player.getScore());
    	
    	
    	if (victory) {
    		
    		GameSession session = new GameSession(currentLevel-1, player.getScore(), user.getSessions().size()+1);
    		
    		this.user.getSessions().add(session);
    		
    		UserUtil.saveUserProgress(user);
    		
    		
    		
    		GameLogger.log(user.getUsername()+" won!");
    		
    		JOptionPane.showMessageDialog(currentWindow, "YOU WON!!! Final Score: " + player.getScore(), "Game Over", JOptionPane.INFORMATION_MESSAGE);
    		
    		
    		
    	} else {
    		
    		GameSession session = new GameSession(currentLevel, player.getScore(), user.getSessions().size()+1);
    		
    		this.user.getSessions().add(session);
    		
    		UserUtil.saveUserProgress(user);
    		
    		GameLogger.log(user.getUsername()+" lost!");
    		
    		JOptionPane.showMessageDialog(currentWindow, "YOU LOST!!! Final Score: " + player.getScore(), "Game Over", JOptionPane.INFORMATION_MESSAGE);
    		
    		
    		
    		
    	}
    	
    	showScoreBoard(currentWindow);
        
    }
    
    


    /**
     * @param currentWindow
     * 
     * Shows the scoreboard after a win or loss.
     */
    public void showScoreBoard(JFrame currentWindow) {
		
    	currentWindow.dispose();
    	
    	
    	scoreTable = new DefaultTableModel(new String[] { "Username", "Session Number", "Level Reached", "Score" },  0);
    	
    	
    	ArrayList<GameSession> allGameSessions = new ArrayList<GameSession>();
    	
    	for (User user: UserUtil.loadUsers()) {
    		
    		for (GameSession session : user.getSessions()) {
    			
    			session.setUsername(user);
    			
    			allGameSessions.add(session);
   
    		}
    	}
    	
    	Collections.sort(allGameSessions);
    	
    	for (GameSession session : allGameSessions) {
    		
    		
    		scoreTable.addRow(new Object[] { session.getUsername().getUsername(), session.getSessionNumber(), session.getLevelReached(), session.getFinalScore() });
    		
    	}
    	
    	GameLogger.log("Viewing Scoreboard!");
    	ScoreBoard scoreBoard = new ScoreBoard(this);
    	scoreBoard.setVisible(true);
    	
    	
    	
    	
    	
    	
    	
		
	}

      
	/**
	 * @param g
	 * 
	 * draws the background of the game area, the player, the keepers and the shotboxes.
	 */
	public void renderAll(Graphics g) {
    	
    	 Image background = null;
		try {
			background = ImageIO.read(new File("data/images/GameAreaBackground.png")).getScaledInstance(940, 624, Image.SCALE_SMOOTH);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    	
    	 g.drawImage(background, 0, 0, null);
    	
    	
    	
    	 if (player != null && !player.isHidden()) {
    	        player.draw(g);
    	    }

    	    
    	 for (Keeper k : currentKeepers) {
    	    	
    	        k.draw(g);
    	    }

    	    
    	 if (!currentShotBoxes.isEmpty()) {
    		 
    		 for (ShotBox sb : currentShotBoxes) {
     	    	
     	        sb.draw(g);
     	    }
    		 
    		 
    		 
    	 }
    	
    	
    	
    	
       
    }
    
    
    
    /**
     * @param username
     * @param password
     * @param currentWindow
     * 
     * checks if user exists. If so, it checks f the password is correct and starts the game. Informs the user if any field is wrong or missing.
     */
    public void login(String username, String password, JFrame currentWindow) {
    	
    	if (UserUtil.loadUser(username) == null) {
    		
    		 JOptionPane.showMessageDialog(currentWindow, "Invalid username", "Login Failed", JOptionPane.ERROR_MESSAGE);
    		
    	} else {
    		
    		if (UserUtil.loadUser(username).getPassword().equals(password)) {
    			
    			this.user = UserUtil.loadUser(username);
        		GameLogger.log("Log in complete. Welcome: "+ this.user.getUsername());
        		loggedIn = true;
        		currentWindow.dispose();
        		
        		startGame();
        		
        		
    		} else {
    			
    			JOptionPane.showMessageDialog(currentWindow, "Invalid password", "Login Failed", JOptionPane.ERROR_MESSAGE);
    		}
    		
    		
    		
    		
    	}
	
    }
    
    /**
     * @param avatarNumber
     * 
     * sets the avatar choice of a new user trying to register.
     */
    public void setAvatar(int avatarNumber) {
    	
    	this.avatarSelection = avatarNumber;
    	
    }
    
    
    
    /**
     * @param username
     * @param password
     * @param currentWindow
     * 
     * Checks if user exists and if the password and username and avatar have been defined. if so, it registers the user. if not it informs the user of what is missing or wrong.
     */
    public void register(String username, String password, JFrame currentWindow) {
    	
    	if (UserUtil.loadUser(username) != null) {
    		
    		 JOptionPane.showMessageDialog(currentWindow, "User Exits Already", "Registraiton Failed", JOptionPane.ERROR_MESSAGE);
    		
    	} else {
    		
    		
    		if (username.equals("") || password.equals("")) {
    			
    			
    			JOptionPane.showMessageDialog(currentWindow, "Username or Password not defined", "Registraiton Failed", JOptionPane.ERROR_MESSAGE);
    			
    		} else if (this.avatarSelection == 0) {
    			
    			
    			JOptionPane.showMessageDialog(currentWindow, "Avatar Not Selected", "Registraiton Failed", JOptionPane.ERROR_MESSAGE);
    		
    		
    		
    	    } else {
    	    	
    	    	
    	    	try {
    	    		User user = new User(username, password, this.avatarSelection);
    	    		UserUtil.registerUser(user);
        			JOptionPane.showMessageDialog(currentWindow, "User Registered Successfully!", "Registraiton Complete", JOptionPane.PLAIN_MESSAGE);
    	    		
				} catch (InvalidUsernameException e) {
					
					
					JOptionPane.showMessageDialog(currentWindow, "Username cannot contain spaces or \":\"", "Registraiton Failed", JOptionPane.ERROR_MESSAGE);
					
				}
    			
    			
    				
    				
    			}
    			

    		
    	}
	
    }
    
    public Player getPlayer() {
    	return this.player;
    }


	public String getQuestion() {
		return question;
	}


	


	public String getInfo() {
		return info;
	}
	
	public DefaultTableModel getScoreTable() {
		return scoreTable;
	}


	
    
    
}
