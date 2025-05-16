package game;

import java.util.HashSet;

public abstract class Keeper {
	
	protected int x;
    protected int y;
    protected int speed;
    
    private boolean hidden = false;

    public Keeper(int startX, int startY, int speed) {
       
        this.x = startX;
        this.y = startY;
        this.speed = speed;
    
    }

    public int getX() { 
    	return x; 
    }
    
    public int getY() { 
    	
    	return y;
    }
    
    public int getSpeed(){ 
    	return speed;
    }
    
    public void hide() {
        
    	
    	hidden = true;
    }

    public void show() {
       
    	hidden = false;
    }
    
    public boolean isHidden() { 
    	return hidden; 
    	
    }
	
	
	
	    
	    
	
	
	
	
	
	
	
	

}
