package characters;

import java.util.HashSet;

public abstract class Keeper {
	
	
	protected static final int WIDTH  = 40;
    protected static final int HEIGHT = 20;
	protected int x;
    protected int y;
    protected int speed;
    protected String image;
    
    private boolean hidden = false;

    public Keeper(int startX, int startY, int speed, String image) {
       
        this.x = startX;
        this.y = startY;
        this.speed = speed;
        this.image = image;
    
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
