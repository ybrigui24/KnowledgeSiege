package game;

public class GameSession {
	
	private final int sessionNumber;
	private final int levelReached;
	private final int finalScore;
	
	 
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

}
