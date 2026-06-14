/**This class models a Balanced Ternary number.
 * 
 * It represents a Balanced Ternary number and provides methods for 
 * arithmetic operations and conversions between Balanced Ternary and decimal.
 * 
 * @author George Leonidou
 * @version 2.0
 * @since 12/02/2025
 */

class BalancedTernary {
    
	private String Bt;
    
	/**
	 * Constructs a {@code BalancedTernary} object from an integer.
	 * 
	 * @param num The integer to convert to Balanced Ternary.
	 */
    public BalancedTernary(int num) {
    	this.Bt = int_to_bt(num);
    }
    
    /**
     * Constructs a {@code BalancedTernary} object from a Balanced Ternary string.
     * 
     * @param bt The Balanced Ternary string.
     */
    public BalancedTernary(String bt) {
    	this.Bt = bt;
    }
    
    /**
     * Constructs a {@code BalancedTernary} object by cloning another {@code BalancedTernary} object.
     * 
     * @param clone The {@code BalancedTernary} object to clone.
     */
    public BalancedTernary(BalancedTernary clone) {
    	this.Bt = clone.getBt();
    }

    /**
     * Converts the Balanced Ternary object to Decimal.
     * 
     * @return The decimal value of a Balanced Ternary number.
     */
    public int bt_to_int() {
    	int Power = 0;
    	int FinalNumber = 0;
    	for (int i = this.Bt.length() - 1; i >= 0; i--) {
    		switch(this.Bt.charAt(i)) {
    			case('1'):
    				FinalNumber += 1 * Math.pow(3, Power);
    				break;
    			case('0'):
    				FinalNumber += 0;
    				break;
    			case('N'):
    				FinalNumber -= 1 * Math.pow(3, Power);
    		}
    		Power++;
    	}
    	return FinalNumber;
    }
    
    
    /**
     * Converts an integer number to Balanced Ternary.
     * 
     * @param num The integer to convert.
     * @return The Balanced Ternary String representation of the number.
     */
    public String int_to_bt(int num) {
    	if (num == 0)
    		return "0";
    	StringBuilder bt = new StringBuilder();
    	int remainder = 0;
    	while (num != 0) {
    		remainder = num % 3;
    		switch (remainder) {
    			case(2): 
    				bt.append('N');
    				num += 1;
    				break;
    			case(-2):
    				bt.append('1');
    				num -= 1;
    				break;
    			case(1):
    				bt.append('1');
    				break;
    			case(-1):
    				bt.append('N');
    				break;
    			case(0):
    				bt.append('0');
    				break;
    			default:
    				break;
    		}
    		num /= 3;
    	}
    	return bt.reverse().toString();
    }
    
    /**
     * Adds another Balanced Ternary number to this Balanced Ternary number.
     * 
     * @param second The Balanced Ternary number to add.
     * @return A new {@code BalancedTernary} object representing the sum.
     */
	public BalancedTernary add(String second) {
    	BalancedTernary secondNumber = new BalancedTernary(second);
    	return new BalancedTernary(this.bt_to_int() + secondNumber.bt_to_int());
    }
    
	/**
     * Subtracts another Balanced Ternary number from this Balanced Ternary number.
     * 
     * @param second The Balanced Ternary number to subtract.
     * @return A new {@code BalancedTernary} object representing the difference.
     */
    public BalancedTernary subtract(String second) {
    	BalancedTernary secondNumber = new BalancedTernary(second);
    	return new BalancedTernary(this.bt_to_int() - secondNumber.bt_to_int());
    }
    
    /**
     * Multiplies this Balanced Ternary number by another Balanced Ternary number.
     * 
     * @param second The Balanced Ternary number to multiply by.
     * @return A new {@code BalancedTernary} object representing the product.
     */
    public BalancedTernary multiply(String second) {
    	BalancedTernary secondNumber = new BalancedTernary(second);
    	return new BalancedTernary(this.bt_to_int() * secondNumber.bt_to_int());
    }
    
    /**
     * Divides this Balanced Ternary number by another Balanced Ternary number.
     * 
     * @param second The Balanced Ternary number to divide by.
     * @return A new {@code BalancedTernary} object representing the quotient.
     */
    public BalancedTernary divide(String second) {
    	BalancedTernary secondNumber = new BalancedTernary(second);
    	return new BalancedTernary(this.bt_to_int() / secondNumber.bt_to_int());
    }
    
    /**
     * Calculates the remainder when this Balanced Ternary number is divided by another Balanced Ternary number.
     * 
     * @param second The Balanced Ternary number to divide by.
     * @return A new {@code BalancedTernary} object representing the remainder.
     */
    public BalancedTernary remainder(String second) {
    	BalancedTernary secondNumber = new BalancedTernary(second);
    	return new BalancedTernary(this.bt_to_int() % secondNumber.bt_to_int());
    }
    
    /**
     * Negates this Balanced Ternary number.
     * 
     * @return A new {@code BalancedTernary} object representing the negation.
     */
    public BalancedTernary negate() {
    	return new BalancedTernary(-1 * this.bt_to_int());
    }
    
    /**
     * Returns the decimal value of this Balanced Ternary number as a string.
     * 
     * @return The decimal value as a string.
     */
    public String memory_as_int() {
    	return Integer.toString(bt_to_int());
    }
    
    /**
     * Returns the Balanced Ternary value of this number.
     * 
     * @return The Balanced Ternary string.
     */
    public String memory_as_bt() {
    	return this.Bt;
    }
    
    /**
     * Stores a new Balanced Ternary value in this object. Used for the memory.
     * 
     * @param newMem The new Balanced Ternary value to store.
     */
    public void store(BalancedTernary newMem) {
    	this.Bt = new String(newMem.getBt());
    }
    
    /**
     * Returns the Balanced Ternary string representation.
     * 
     * @return The Balanced Ternary string.
     */
    public String getBt() {
    	return this.Bt;
    }
    
    /**
     * Returns the Balanced Ternary String representation.
     * 
     * @return The Balanced Ternary String.
     */
    public String toString() {
    	return this.Bt;
    }
}