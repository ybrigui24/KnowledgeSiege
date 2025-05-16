package game;

import java.util.HashSet;
import java.util.Random;



public class SL extends Keeper{
	
	
	private static final int BOX_DAMAGE = 5;
	private static final int BOX_POINTS = 10;
    private static final int WIDTH  = 40;
    private static final int HEIGHT = 20;
    private static final Random RNG = new Random();

    public SL(int startX, int startY, int speed) {
        
    	super(startX, startY, speed);
    
    
    
    }
	
	
	public void move() {
		
		int moveVector = RNG.nextInt(-1 , 2) * speed;
		
		this.x = Math.max(0, Math.min(Constants.SCREEN_WIDTH-WIDTH, this.x + moveVector));
		
		
		
		
	}
	
	
	
	
	
	
	

}
