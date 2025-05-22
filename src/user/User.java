package user;


import java.util.ArrayList;
import java.util.List;

public class User {
	
	private String username;
    private String password;
    private int highScore;
    private int avatarNumber;
    private List<GameSession> sessions = new ArrayList<>();

    
    public User(String username, String password, int avatarNumber) {
        
    	this.username = username;
        this.password = password;
        this.avatarNumber= avatarNumber;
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
    
    

    public int getAvatarNumber() {
		return avatarNumber;
	}

	public void setAvatarNumber(int avatarNumber) {
		this.avatarNumber = avatarNumber;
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