package um.owlapiextension.reasoning;

public class ReasonerException extends Exception {

	private static final long serialVersionUID = 4201208400534866817L;
	
	public ReasonerException() {
		super();
	}
	
	public ReasonerException(String message) {
		super(message);
	}
	
	public ReasonerException(String message, Throwable cause) {
		super(message, cause);
	}

}
