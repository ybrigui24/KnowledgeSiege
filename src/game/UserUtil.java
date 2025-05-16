package game;


import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.List;
import java.util.Scanner;

import javax.lang.model.element.NestingKind;

public abstract class UserUtil {
	
	
	
	
	public static List<User> loadUser() { 
		
		
		List<User> users = new ArrayList<>();
		
		try (Scanner input = new Scanner(Paths.get("data/users.txt"));){
			
			
			
			
			
			while (input.hasNext()) {
				
				String[] userData = input.nextLine().split(":");
				
				String username = userData[0];
				String password = userData [1];
				int highScore = Integer.parseInt(userData[2]);
				
				User user = new User(username, password);
				
				user.setHighScore(highScore);
				
				if (userData.length > 3) {
					
					for (int i = 3; i +2 < userData.length; i += 3) {
						
						
						int sessionNumber = Integer.parseInt(userData[i]);
						int levelReached = Integer.parseInt(userData[i+1]);
						int finalScore = Integer.parseInt(userData[i+2]);
						
						GameSession gameSession = new GameSession(levelReached, finalScore, sessionNumber);
						
						user.addSession(gameSession);
						
						
						
						
					}
					
					
					
					
				}
				
				
				
			
			users.add(user);
			
		}
			
			
			
			
		
		
			
		} catch (IOException e) {
			return null;
		}
		return users;
		
		
		
		
	}
	
	public static void registerUser (User user) {
		
		
		
		
		try {
			
			FileOutputStream file = new FileOutputStream("data/users.txt", true);
			
			Formatter output = new Formatter(file);
			
			output.format(user.getUsername()+":"+user.getPassword()+":"+"0");
			
			output.close();
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
		
		
		
		
		
	}
	
	public static void saveUserProgress (User user) {
		
		
		
        try (Scanner input = new Scanner(Paths.get("data/users.txt"));){
        	
            while (input.hasNext()) {
            	
            	String line = input.nextLine();
            	
            	if (line.contains(user.getUsername())) {
            		
            		
            		
            		
            		
            		
            		
            		
            		
            	}
				
			}
        	
        } catch (Exception e) {
			// TODO: handle exception
		}
        
			
			
			
			
			
			
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	

	
	
	
	
	
	
	
	
	
	

}
