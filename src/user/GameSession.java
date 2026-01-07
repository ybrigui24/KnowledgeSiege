package user;

/**
 * a class representing a game session containing stats such as the session number, level reached and final score.
 */
public class GameSession implements Comparable<GameSession> {
	
	private final int sessionNumber;
	private final int levelReached;
	private final int finalScore;
	private User username;
	
	 
	public GameSession(int levelReached, int finalScore, int sessionNumber) {
		
		this.levelReached = levelReached;
		this.finalScore = finalScore;
		this.sessionNumber = sessionNumber;
    }
	 
	public int getLevelReached() {
        return this.levelReached;
    }

    public int getFinalScore() {
        return this.finalScore;
    }
    
    public int getSessionNumber() {
    	
    	return this.sessionNumber;
    }
    
    
    public String toString() {
        return "GameSession "+this.sessionNumber+"{" + "levelReached=" + levelReached + ", finalScore=" + finalScore + '}';
        
    }

	@Override
	public int compareTo(GameSession other) {
		if (this.finalScore > other.getFinalScore()) {
			return -1;
		} else if (this.finalScore == other.getFinalScore()) {
			return 0;
		} else {
			return 1;
		}
	}

	public User getUsername() {
		return username;
	}

	public void setUsername(User username) {
		this.username = username;
	} 
	
	

}
