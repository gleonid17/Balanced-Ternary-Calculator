import java.util.Scanner;
import java.util.StringTokenizer;

/**This class provides a calculator that supports Balanced Ternary and decimal 
 * arithmetic operations.
 * 
 * It allows the user to perform calculations using Balanced Ternary and Decimal numbers and stores the result in the memory.
 * The class supports the following arithmetic operations: add, subtract, multiplication, division, remainder calculation, memory storage and access,
 * negation and conversion between decimal and Balanced Ternary.
 * 
 * @author George Leonidou
 * @version 2.0
 * @since 12/02/2025
 */

public class Calculations {

	private String expression = new String();
	private BalancedTernary memory = new BalancedTernary(0);
	
	/**
	 * Checks if the given string represents a valid Balanced Ternary number.
	 * 
	 * @param possibleBT The string to check.
	 * @return {@code true} if the string is a valid Balanced Ternary number and {@code false} if not.
	 */
	private boolean isBalancedTernary(String possibleBT) {
		if (possibleBT.isEmpty())
			return false;;
		if (possibleBT.equals("mem") || possibleBT.equals("MEM"))
			return true;
		for (int i = 0; i < possibleBT.length(); i++) {
			if (possibleBT.charAt(i) != 'N' && possibleBT.charAt(i) != '0' && possibleBT.charAt(i) != '1')
				return false;
		}
		return true;
	}
	
	/**
	 * Checks if a given expression represents a function call (negate, decimal conversion, or Balanced Ternary conversion).
	 * 
	 * @param expression The expression to check.
	 * @return {@code true} if the expression is a function call and {@code false} if not.
	 */
	private boolean isFunction(String expression) {
		if (expression.isEmpty())
			return false;
		if (expression.startsWith("0") || expression.startsWith("1"))
			return false;
		if (expression.startsWith("N")) {
			StringTokenizer tokenizer = new StringTokenizer(expression, "+-*%/", true);
			if(!isBalancedTernary(tokenizer.nextToken()))
				return false;
		}
		return true;
	}
	
	/**
	 * Checks if a given string represents a valid decimal number.
	 * 
	 * @param number The string to check.
	 * @return {@code true} if the string is a valid decimal number and {@code false} if not.
	 */
	private boolean isDecimal(String number) {
		if (expression.isEmpty())
			return false;
		if (number.isEmpty() || number.equals("-"))
			return false;
		if (number.charAt(0) == '-')
			number = number.substring(1, number.length());
		for (int i = 0; i < number.length(); i++) {
			if (number.charAt(i) < '0' || number.charAt(i) >'9')
				return false;
		}
		return true;
	}
	
	/**
	 * Removes all the spaces from a given expression.
	 * 
	 * @param expression The expression to remove spaces from.
	 * @return The expression without the spaces.
	 */
	private String removeSpaces(String expression) {
		return expression.replaceAll(" ", "");
	}
	
	/**
	 * Checks if a given string is an arithmetic operator.
	 * 
	 * @param token The string to check.
	 * @return {@code true} if the string is an operator and {@code false} if not.
	 */
	private boolean isOperator(String token) {
		return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/") || token.equals("%");
	}
    
	/**
	 * Checks if the given expression represents a valid Balanced Ternary equation.
	 * 
	 * @param expression The expression to check.
	 * @return {@code true} if the expression is a valid equation and {@code false} if not.
	 */
    private boolean isEquation(String expression) {
    	if (expression.isEmpty())
			return false;
    	String[] array = tokenizerToArray(expression);
    	if (!isBalancedTernary(array[0]) ||!isBalancedTernary(array[array.length - 1]))
    		return false;
    	for (int i = 0; i < array.length - 1 ; i++) {
    		if (isBalancedTernary(array[i]) && !isOperator(array[i+1]))
    			return false;
    		if (isOperator(array[i]) && !isBalancedTernary(array[i+1]))
    			return false;
    	}
    	return true;
    }
    
    /**
     * Checks if the given expression represents a valid decimal numerical equation.
     * 
     * @param expression The expression to check.
     * @return {@code true} if the expression is a valid decimal equation and {@code false} if not.
     */
    private boolean isNumericalEquation(String expression) {
    	if (expression.isEmpty())
			return false;
    	String[] array = tokenizerToArray(expression);
    	int numOfTokens = array.length;
    	if (numOfTokens < 3)
    		return false;
    	if (!isDecimal(array[0]) || !isDecimal(array[array.length - 1]))
    		return false;
    	for (int i = 0; i < array.length - 1 ; i++) {
    		if (isDecimal(array[i]) && !isOperator(array[i+1]))
    			return false;
    		if (isOperator(array[i]) && !isDecimal(array[i+1]))
    			return false;
    	}
    	return true;
    }
    
    /**
     * Tokenizes the given expression to an array of strings.
     * 
     * @param expression The expression to tokenize.
     * @return An array of string representing the tokens.
     */
    private String[] tokenizerToArray(String expression) {
    	StringTokenizer tokenizer = new StringTokenizer(expression , "+-*/%" , true);
    	int numOfTokens = tokenizer.countTokens();
    	String[] array = new String[numOfTokens];
    	for (int i = 0; i < numOfTokens; i++)
    		array[i] = tokenizer.nextToken();
    	return array;
    }
    
    /**
     * Cleans an array of strings by removing empty strings.
     * 
     * @param array The array to clean.
     * @return A new array without empty strings.
     */
    private String[] arrayCleaner(String[] array) {
    	int notEmptyCount = 0;
    	for (int i = 0; i < array.length; i++) {
    		if (!array[i].isEmpty() && array[i] != null)
    			notEmptyCount++;
    	}
    	String[] filteredArray = new String[notEmptyCount];
    	int index = 0;
    	for (int i = 0; i < array.length; i++)
    		if (!array[i].isEmpty() && array[i] != null) {
    			filteredArray[index] = array[i];
    			index++;
    		}
    	return filteredArray;
    }
    
    /**
     * Performs multiplication, division, and remainder on an array of tokens.
     * 
     * @param array The array of tokens.
     * @return The updated array after performing the operations.
     */
    private String[] multiplicationDivisionRemainder(String[] array) {
    	BalancedTernary number;
    	for (int i = 1; i < array.length; i+=2) {
    		switch(array[i]) {
    			case("*"):
    				number = new BalancedTernary(array[i-1]);
    				array[i+1] = number.multiply(array[i+1]).getBt();
    				array[i-1] = "";
    				array[i] = "";
    				break;
    			case("/"):
    				number = new BalancedTernary(array[i-1]);
    				array[i+1] = number.divide(array[i+1]).getBt();
    				array[i-1] = "";
    				array[i] = "";
    				break;
    			case("%"):
    				number = new BalancedTernary(array[i-1]);
    				array[i+1] = number.remainder(array[i+1]).getBt();
    				array[i-1] = "";
    				array[i] = "";
    				break;
    		}
    	}
    	return arrayCleaner(array);
    }
    
    /**
     * Checks if a division by zero error exists in an array of tokens.
     * 
     * @param array The array of tokens.
     * @return {@code true} if a division by zero error exists and {@code false} if not.
     */
    private boolean divideByZero(String[] array) {
    	for (int i = 1; i < array.length - 1; i+=2) {
    		if ((array[i].equals("/") || array[i].equals("%")) && array[i+1].equals("0"))
    			return true;
    	}
    	return false;
    }
    
    /**
     * Performs addition and subtraction operations on an array of tokens.
     * 
     * @param array The array of tokens.
     * @return The result of the operations as a Balanced Ternary string.
     */
    private String addSubtract(String[] array) {
    	if (array.length == 1)
    		return array[0];
    	BalancedTernary number;
    	for (int i = 1; i < array.length; i++) {
    		switch(array[i]) {
    			case("+"):
    				number = new BalancedTernary(array[i-1]);
    				array[i+1] = number.add(array[i+1]).getBt();
					array[i-1] = "";
					array[i] = "";
					break;
    			case("-"):
    				number = new BalancedTernary(array[i-1]);
    				array[i+1] = number.subtract(array[i+1]).getBt();
					array[i-1] = "";
					array[i] = "";
					break;
    		}
    	}
    	array = arrayCleaner(array);
    	return new BalancedTernary(array[0]).getBt();
    }
    
    /**
     * Converts decimal numbers in an array of tokens to Balanced Ternary.
     * 
     * @param array The array of tokens.
     * @return The updated array with decimal numbers converted to Balanced Ternary.
     */
    private String[] numericalToBalancedTernary(String[] array) {
    	for (int i = 0; i < array.length; i++) {
    		if (isDecimal(array[i])) {
    			BalancedTernary number = new BalancedTernary(Integer.parseInt(array[i]));
    			array[i] = number.getBt();
    		}
    	}
    	return array;
    }
    
    /**
     * Performs all numerical calculations on a given expression.
     * 
     * @param expression The expression to calculate.
     * @return The result of the calculation as a string, or an error message.
     */
    private String numericalCalculations(String expression) {
    	expression = expression.replaceAll("mem",this.memory.getBt());
    	expression = expression.replaceAll("MEM",this.memory.getBt());
    	if (expression == null || expression.isEmpty())
    		return "Error: Empty input";
    	if (isEquation(expression) || isNumericalEquation(expression)) {
    		String[] array = tokenizerToArray(expression);
    		array = numericalToBalancedTernary(array);
    		if (divideByZero(array))
    			return "Error: Can't divide by zero";
    		array = multiplicationDivisionRemainder(array);
    		return addSubtract(array);
    	}
    	if (expression.equals("quit") || expression.equals("QUIT"))
    		return "The program is closing!";
    	return "Error: I don't understand '" + expression + "'";
    }
    
    /**
     * Evaluates a given expression.
     * 
     * @return The result of the evaluations as a Balanced Ternary string, or an error message.
     */
    public String Evaluate() {
        if (this.expression == null || this.expression.isEmpty()) {
            return "Error: Empty input. Please enter a valid expression.";
        }
        if (isFunction(this.expression)) {
            if (this.expression.startsWith("=")) {
                this.expression = removeSpaces(this.expression);
                String expressionPart = this.expression.substring(1, this.expression.length());
                if (isBalancedTernary(expressionPart)) {
                    BalancedTernary storeBT = new BalancedTernary(expressionPart);
                    this.memory.store(storeBT);
                    return storeBT.getBt();
                } else if (isEquation(expressionPart)) {
                    BalancedTernary result = new BalancedTernary(numericalCalculations(expressionPart));
                    memory.store(result);
                    return result.getBt();
                } else if (!isFunction(this.expression.substring(1, this.expression.length()))) {
                    return ("Error: I don't understand " + this.expression);
                } else {
                    this.expression = this.expression.substring(1, this.expression.length());
                }
            }
            char function = this.expression.charAt(0);
            switch (function) {
                case '-':
                    this.expression = removeSpaces(this.expression);
                    String expressionPart = this.expression.substring(1, this.expression.length());
                    if (expressionPart.equals("mem") || expressionPart.equals("MEM")) {
                        expressionPart = this.memory.getBt();
                    }
                    if (isBalancedTernary(expressionPart)) {
                        this.memory.store(new BalancedTernary(expressionPart).negate());
                        return new BalancedTernary(expressionPart).negate().getBt();
                    }
                    return "Error: you can only use the negate function with only one number at a time";
                case 'D':
                case 'd':
                    if (this.expression.startsWith("dec") || this.expression.startsWith("DEC")) {
                        this.expression = removeSpaces(this.expression);
                        expressionPart = this.expression.substring(3, this.expression.length());
                        if (expressionPart.equals("mem") || expressionPart.equals("MEM")) {
                           return this.memory.memory_as_int();
                        } else if (isBalancedTernary(expressionPart)) {
                            BalancedTernary decBT = new BalancedTernary(expressionPart);
                            this.memory.store(decBT);
                            return Integer.toString(decBT.bt_to_int());
                        } else if (isEquation(expressionPart)) {
                            BalancedTernary result = new BalancedTernary(numericalCalculations(expressionPart));
                            this.memory.store(result);
                            return Integer.toString(result.bt_to_int());
                        }
                    } else {
                        return ("Error: I don't understand " + this.expression);
                    }
                    break;
                case 'B':
                case 'b':
                    if (this.expression.startsWith("bt") || this.expression.startsWith("BT")) {
                        this.expression = removeSpaces(this.expression);
                        expressionPart = this.expression.substring(2, this.expression.length());
                        if (expressionPart.equals("mem") || expressionPart.equals("MEM")) {
                            return this.memory.getBt();
                        }
                        if (isNumericalEquation(expressionPart)) {
                            return numericalCalculations(expressionPart);
                        } 
                        else if (isDecimal(expressionPart)) {
                            BalancedTernary bt = new BalancedTernary(Integer.parseInt(expressionPart));
                            this.memory.store(bt);
                            return bt.getBt();
                        }
                        else if (isBalancedTernary(expressionPart)) {
                        	BalancedTernary bt = new BalancedTernary(expressionPart);
                        	this.memory.store(bt);
                        	return bt.getBt();
                        }
                    } else {
                        return ("Error: I don't understand " + this.expression);
                    }
                    break;
            }
        }
        String result = numericalCalculations(removeSpaces(this.expression));
        this.memory.store(new BalancedTernary(result));
        return result;
    }
    
    /**
     * Starts the Read-Evaluate-Print loop (REPL).
     */
    public void Repl() {
		Scanner in = new Scanner(System.in);
		String expression;
		System.out.println("Balanced Ternary Calculator\n");
		do {
			System.out.println("Type 'help' for instructions or 'quit' to exit or just type your expression:\n");
			expression = in.nextLine();
			if (expression.equals("help") || expression.equals("HELP")) {
				printHelp();
				continue;
			}
			else if (expression.equals("quit") || expression.equals("QUIT")) {
				System.out.println("The program is closing!");
				break;
			}
			else {
				this.expression = expression;
				System.out.println(Evaluate());
			}
		} while (!expression.equals("quit") && !expression.equals("QUIT"));
		in.close();
	}

	private void printHelp() {
    	System.out.println("""
	Balanced Ternary Calculator

	Digits:
	  N = -1, 0 = 0, 1 = 1

	You can:
	  - Calculate balanced ternary expressions: 101 + 1N, 10N * 11
	  - Use +, -, *, /, %
	  - Convert decimal to balanced ternary: bt 10
	  - Convert balanced ternary to decimal: dec 101N
	  - Store a balanced ternary value: =101N
	  - Use memory: mem or MEM
	  - Negate one value: -101N or -mem
	  - Quit: quit
	""");
	}
}