package game;


import java.util.ArrayList;
import java.util.List;

public class User {
	
	private String username;
    private String password;
    private int highScore;
    private List<GameSession> sessions = new ArrayList<>();

    
    public User(String username, String password) {
        
    	this.username = username;
        this.password = password;
        this.highScore = 0;
    
    }

    public String getUsername() { 
    	return username;     
    }
    public String getPassword() { 
    	return password; 
    }
    public int    getHighScore() { 
    	return highScore;    
    }
    public List<GameSession> getSessions() { 
    	return sessions;  
    	
    }
    

    public void setHighScore(int highScore) {
        
    	if (highScore > this.highScore) {
            this.highScore = highScore;
        }
    	
    	
    
    }

    public void addSession(GameSession session) {
        sessions.add(session);
        setHighScore(session.getFinalScore());
    }
    
    
}