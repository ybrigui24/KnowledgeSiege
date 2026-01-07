package game;

/**
 * an abstract utility class with a checkCollison method.
 */

public abstract class CollisionChecker {
	
	
	
	/**
	 * @param a
	 * @param b
	 * @return boolean
	 * 
	 * checks if a collided with b
	 */
	public static boolean check(Collidable a, Collidable b) {
	    if (a.getX() + a.getWidth() <= b.getX() || a.getX() >= b.getX() + b.getWidth()) {
	        
	    	return false;
	    }
	    if (a.getY() + a.getHeight() <= b.getY() || a.getY() >= b.getY() + b.getHeight()) {
	        
	    	return false;
	    }
	    
	    return true;
	}

	
	

}
