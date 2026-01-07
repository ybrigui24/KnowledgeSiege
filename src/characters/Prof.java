package characters;

import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Random;

import game.Constants;

/**
 * class representing the prof
 */
public class Prof extends Keeper{
	
	
	
    
    private static final SecureRandom RNG = new SecureRandom();
    
    private int speed = Constants.PROF_SPEED;
    

    public Prof(int startX, int startY, String image) {
        super(startX, startY, image);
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
