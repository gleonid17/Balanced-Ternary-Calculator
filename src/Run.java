/**This class is the entry point for the whole Balanced Ternary calculator application.
 * 
 * It creates an instance of the {@code Calculations} class and starts the Read-Evaluate-Print loop.
 * 
 * @author George Leonidou
 * @version 2.0
 * @since 12/02/2025
 */

public class Run {

	/**
	 * The main method, which creates a {@code Calculations} object and starts the REPL.
	 * 
	 * @param args Command Line Arguments (In this application Scanner was used instead).
	 */
	public static void main(String[] args) {
		Calculations run = new Calculations();
		run.Repl();
	}
}
