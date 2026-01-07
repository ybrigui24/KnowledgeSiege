/**
 * 
 */
package characters;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.io.File;
import java.nio.file.Paths;

import javax.imageio.ImageIO;

import game.Collidable;
import game.Constants;
import game.Drawable;
import game.Movable;



/**
 *  class representing the player in the game
 */

public class Player implements Movable, Drawable, Collidable {
    private int x;
    private int y;
    private int hp;
    private int score;
    private int avatar;
    private Image image;

    private static final int SPEED  = 20;
    public static final int WIDTH  = 120;
    private static final int HEIGHT = 120;

    private boolean hidden = false;

    public Player(int startX, int startY, int avatar) {
        
    	
    	this.x = startX;
        this.y = startY;
        
        this.hp    = 100;
        
       
        this.score = 0;
        
        this.avatar = avatar;
        try {
        	this.image =  ImageIO.read(new File("data/images/"+avatar+".png")).getScaledInstance(120, 120, java.awt.Image.SCALE_SMOOTH);
		} catch (Exception e) {
			// TODO: handle exception
			
			System.err.println(e.getMessage());
		}
        
    
    
    }

    public void moveLeft() {
       
    	x = Math.max(0, x - SPEED);
    }

    public void moveRight() {
        x = Math.min(Constants.SCREEN_WIDTH - WIDTH, x + SPEED);
    
    
    
    }

    public void hide() {
        
    	
    	hidden = true;
    }

    public void show() {
       
    	hidden = false;
    }
	
    public void decreaseHP(int amount) {
        hp = Math.max(0, hp - amount);
    }

    
    public void increaseScore(int amount) {
        score += amount;
    }
    
    public int getX(){ 
    	return x; 
    	
    }
    public int getY(){ 
    	return y; 
    	
    }
    public int getHP() { 
    	
    	return hp; 
    	
    }
    public int getScore() { 
    	return score; 
    	
    }
    public boolean isHidden() { 
    	return hidden; 
    	
    }
    
    public int getHeight() {
    	
    	return HEIGHT;
    }
    
    public int getWidth() {
    	
    	return WIDTH;
    }
    
    public void draw(Graphics g) {
    	g.drawImage(image, x, y, null);
    	}
    
    
    
	

}
