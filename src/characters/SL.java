package characters;

import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Random;


import game.Constants;



/**
 * class representing Sls
 */
public class SL extends Keeper{
	
	private int speed = Constants.SL_SPEED;
	
    
    private static final SecureRandom RNG = new SecureRandom();

    public SL(int startX, int startY, String image) {
        
    	super(startX, startY, image);


    
    
    }
	
	
	public void move(Player player) {
		
		
		
		
		int moveVector = RNG.nextInt(-2, 3) * speed;
		
		this.x = Math.max(0, Math.min(Constants.SCREEN_WIDTH-WIDTH, this.x + moveVector));
		
		
		
		
	}
	
	
	
	
	
	
	

}
