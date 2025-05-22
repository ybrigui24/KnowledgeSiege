package characters;

import java.util.HashSet;
import java.util.Random;

import game.Constants;



public class SL extends Keeper{
	
	
	private static final int BOX_DAMAGE = 5;
	private static final int BOX_POINTS = 10;
    
    private static final Random RNG = new Random();

    public SL(int startX, int startY, int speed, String image) {
        
    	super(startX, startY, speed, image);
    
    
    
    }
	
	
	public void move() {
		
		int moveVector = RNG.nextInt(-1 , 2) * speed;
		
		this.x = Math.max(0, Math.min(Constants.SCREEN_WIDTH-WIDTH, this.x + moveVector));
		
		
		
		
	}
	
	
	
	
	
	
	

}
