package game;

public abstract class CollisionChecker {
	
	
	
	public static boolean check(Collidable a, Collidable b) {
	    return a.getX() < b.getX() + b.getWidth() && a.getX() + a.getWidth() > b.getX()
	        && a.getY() < b.getY() + b.getHeight() && a.getY() + a.getHeight() > b.getY();
	  }
	
	

}
