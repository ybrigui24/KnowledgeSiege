package game;

import java.util.HashSet;
import java.util.Random;

public class Prof extends Keeper{
	
	
	private static final int BOX_DAMAGE = 20;
	private static final int BOX_POINTS = 30;
    private static final int WIDTH  = 40;
    private static final int HEIGHT = 20;
    private static final Random RNG = new Random();
    
    

    public Prof(int startX, int startY, int speed) {
        super(startX, startY, speed);
    }

    public void move(Player player) {
        int chance = RNG.nextInt(10);
        int direction;

        if (chance < 8) {
           
        	if (player.getX() < this.x) {
                direction = -1;
            
        	} else if (player.getX() > this.x) {
                direction = 1;
            
        	} else {
                direction = 0;
            }
        
        } else {
            direction = RNG.nextInt(-1, 2);
        }

        int moveVector = direction * speed;
        this.x = Math.max(0, Math.min(Constants.SCREEN_WIDTH - WIDTH, this.x + moveVector));
    }

}
