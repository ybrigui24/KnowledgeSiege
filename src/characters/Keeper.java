package characters;

import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

import game.Drawable;
import game.Movable;

/**
 * abstract class representing knowledge keepers.
 */
public abstract class Keeper implements Movable, Drawable {
	
	
	protected static final int WIDTH  = 120;
    protected static final int HEIGHT = 120;
	protected int x;
    protected int y;
    
    
    protected Image image;
    
    
    
    private boolean hidden = false;

    public Keeper(int startX, int startY, String imagePath) {
       
        this.x = startX;
        this.y = startY;
        
        try {
			this.image = ImageIO.read(new File(imagePath)).getScaledInstance(150, 150, Image.SCALE_SMOOTH);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        
		
    
    }

    public int getX() { 
    	return x; 
    }
    
    public int getY() { 
    	
    	return y;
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
    
    public void move(Player player) {}
    
    public void draw(Graphics g) {
    	g.drawImage(image, x, y, null);
    	}
	
	
	
	    
	    
	
	
	
	
	
	
	
	

}
