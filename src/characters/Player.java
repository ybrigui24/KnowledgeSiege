/**
 * 
 */
package characters;

import java.awt.Graphics;

import game.Collidable;
import game.Constants;
import game.Drawable;
import game.Movable;



/**
 *  
 */
public class Player implements Movable, Drawable, Collidable {
    private int x;
    private int y;
    private int hp;
    private int score;
    private String avatar;

    private static final int SPEED  = 5;
    public static final int WIDTH  = 40;
    private static final int HEIGHT = 20;

    private boolean hidden = false;

    public Player(int startX, int startY, String avatar) {
        
    	
    	this.x = startX;
        this.y = startY;
        
        this.hp    = 100;
        
       
        this.score = 0;
        
        this.avatar = avatar;
    
    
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
	

}
