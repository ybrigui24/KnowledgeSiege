package game;

public class ShotBox implements Movable, Drawable {
	
	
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
	
	
	
	
	
	
	

}
