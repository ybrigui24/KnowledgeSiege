package shotbox;

import game.Collidable;
import game.Constants;
import game.Drawable;
import game.Movable;

public class ShotBox implements Movable, Drawable, Collidable {
	
	
	protected int x;
	protected int y;
	protected int speed;
    protected String text;
    protected static final int WIDTH  = 30;
    protected static final int HEIGHT = 30;

    public ShotBox(int startX, int startY, int speed, String text) {
       
    	
    	this.x = startX;
        this.y = startY;
        this.speed = speed;
        this.text = text;
    }

    public String getText() {
        return text;
    }

   
    public void move() {
        
    	this.y = Math.min(Constants.SCREEN_HEIGHT - HEIGHT, y + speed);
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
    
    

	
	
	
	
	

}
