package shotbox;

import java.awt.Graphics;

import characters.Keeper;
import characters.SL;
import characters.TA;
import game.Collidable;
import game.Constants;
import game.Drawable;
import game.Movable;

/**
 * an abstract class representing the boxes keepers shoot onto the player.
 */
public abstract class ShotBox implements Movable, Drawable, Collidable {
	
	
	protected int x;
	protected int y;
	protected int speed;
    protected String text;
    protected Keeper keeper;
    protected static final int WIDTH  = 50;
    protected static final int HEIGHT = 50;
    

    public ShotBox(Keeper keeper, String text) {
       
    	
    	this.x = keeper.getX();
        this.y = keeper.getY();
        
        
        
        this.text = text;
        this.keeper = keeper;
        
        if (keeper instanceof SL) {
        	speed = 15;
        } else if (keeper instanceof TA) {
        	speed = 25;
        	
        } else {
        	speed = 35;
        }
    }

    public String getText() {
        return text;
    }

   
    public void move() {
        
    	this.y = y + speed;
    }
	
    public  int getHeight () {
    	
    	return HEIGHT;
    }
    
    public  int getWidth () {
    	
    	return WIDTH;
    }

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public Keeper getKeeper() {
		return keeper;
	}

	public void draw(Graphics g) {}
	
	
	
	
    
    

	
	
	
	
	

}
