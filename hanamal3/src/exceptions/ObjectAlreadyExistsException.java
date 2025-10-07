package exceptions;

import javax.swing.text.GapContent;

public class ObjectAlreadyExistsException extends RuntimeException{

	public <T, G> ObjectAlreadyExistsException(T object,G target) {
		super("The "+object+ "Already Exists in "+target);
	}

	public ObjectAlreadyExistsException(String username, String string, String simpleName) {
        super("The username '" + username + "' already exists in " + string + " within " + simpleName);
	}

	
}
