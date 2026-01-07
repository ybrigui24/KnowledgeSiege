package user;


import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.List;
import java.util.Scanner;

import game.InvalidUsernameException;



/**
 * an abstract utility class that reads/writes in the users.txt file in order to: register user, find user, save user progress, and load all users.
 */
public abstract class UserUtil {
    
    
    
    
    /**
     * @return list of users
     * 
     * returns a list of all users by reading data in users.txt.
     */
    public static List<User> loadUsers() { 
        
        
        List<User> users = new ArrayList<>();
        
        try (Scanner input = new Scanner(Paths.get("data/users.txt"));) {
            
            
            
            
            
            while (input.hasNext()) {
                
                String[] userData = input.nextLine().split(":");
                
                String username = userData[0];
                int    avatarNumber   = Integer.parseInt(userData[1]);
                String password = userData[2];
                int    highScore = Integer.parseInt(userData[3]);
                
                User user = new User(username, password, avatarNumber);
                
                
                user.setHighScore(highScore);
                
                if (userData.length > 4) {
                    
                    for (int i = 4; i + 2 < userData.length; i += 3) {
                        
                        int sessionNumber = Integer.parseInt(userData[i]);
                        int levelReached  = Integer.parseInt(userData[i+1]);
                        int finalScore    = Integer.parseInt(userData[i+2]);
                        
                        GameSession gameSession = new GameSession(levelReached, finalScore, sessionNumber);
                        
                        user.addSession(gameSession);
                        
                    }
                    
                }
                
                users.add(user);
            }
            
            
        } catch (IOException e) {
        	System.out.println("here");
            return users;
        } catch (InvalidUsernameException e) {
			
		}
        return users;
        
        
        
    }
    
    /**
     * @param user
     * appends a new user's info to the users.txt file.
     */
    public static void registerUser(User user) {
        
        
        
        try {
            
            FileOutputStream file = new FileOutputStream("data/users.txt", true);
            
            Formatter output = new Formatter(file);
            
            output.format(user.getUsername() + ":" + user.getAvatarNumber() + ":" + user.getPassword() + ":" + "0" + "\n");
            
            output.close();
            
        } catch (Exception e) {
            // TODO: handle exception
        }
        
        
        
    }
    
    /**
     * @param user
     * rewrites users.txt after updating the line containing user's info.
     */
    public static void saveUserProgress(User user) {
        
        
        String newFileText = "";
        
        try (Scanner input = new Scanner(Paths.get("data/users.txt"));) {
            
            
            
            while (input.hasNext()) {
                
                String line = input.nextLine();
                
                if (!line.startsWith(user.getUsername() + ":")) {
                    
                    newFileText += line + "\n";
    
                } else {
                    
                    
                    
                    if (!user.getSessions().isEmpty()) {
                        
                        String previousSessions = "";
                        
                        for (GameSession gameSession : user.getSessions()) {
                            
                            previousSessions += gameSession.getSessionNumber() + ":" + gameSession.getLevelReached() + ":" + gameSession.getFinalScore() + ":";
                            
                        }
                        
                        newFileText += (user.getUsername() + ":" + user.getAvatarNumber() + ":" + user.getPassword() + ":" + user.getHighScore() + ":" + previousSessions + "\n");
                        
                    } else {
                        
                        newFileText += (user.getUsername() + ":" + user.getAvatarNumber() + ":" + user.getPassword() + ":" + user.getHighScore() + "\n");
                        
                    }
                    
                    
                    
                }
                
            }
            
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        
        try (Formatter output = new Formatter("data/users.txt")) {
            
            
            output.format(newFileText);
            
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    
    }
    
    /**
     * @param username
     * @return user
     * return a single user given his username String.
     */
    public static User loadUser(String username) {
    	
    	for(User user : loadUsers()) {
    		
    		if (user.getUsername().equals(username)) {
    			
    			return user;
    			
    		} 
    		
    		
    		
    	} 
    	
    	return null;
    	
    	
    	
    	
    }
    
    
    
    
    
    
    
    
    
    
    
    

}
