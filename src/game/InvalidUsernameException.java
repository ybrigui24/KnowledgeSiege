package game;



/**
 * : a custom exception thrown when the username contains a space or ":" character.
 */
public class InvalidUsernameException extends Exception {
	
	
	private static final long serialVersionUID = 1L;

	public InvalidUsernameException() {
		
		super();
	}

}
