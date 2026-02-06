package com.ontariotechu.sofe3980U;

/**
 * Unsigned integer Binary variable
 *
 */
public class Binary
{
	private String number="0";  // string containing the binary value '0' or '1'
	/**
	* A constructor that generates a binary object.
	*
	* @param number a String of the binary values. It should contain only zeros or ones with any length and order. otherwise, the value of "0" will be stored.   Trailing zeros will be excluded and empty string will be considered as zero.
	*/
	public Binary(String number) {
		if (number == null || number.isEmpty()) {
			this.number = "0"; // Default to "0" for null or empty input
			return;
		}
	
		// Validate the binary string (only '0' or '1' allowed)
		for (int i = 0; i < number.length(); i++) {
			char ch = number.charAt(i);
			if (ch != '0' && ch != '1') {
				this.number = "0"; // Default to "0" for invalid input
				return;
			}
		}
	
		// Remove leading zeros
		int beg;
		for (beg = 0; beg < number.length(); beg++) {
			if (number.charAt(beg) != '0') {
				break;
			}
		}
	
		// If all digits are '0', ensure number is "0"
		this.number = (beg == number.length()) ? "0" : number.substring(beg);
	
		// uncomment the following code

		if (this.number.isEmpty()) { // replace empty strings with a single zero
			this.number = "0";
		}
  		
	}
	/**
	* Return the binary value of the variable
	*
	* @return the binary value in a string format.
	*/
	public String getValue()
	{
		return this.number;
	}
	/**
	* Adding two binary variables. For more information, visit <a href="https://www.wikihow.com/Add-Binary-Numbers"> Add-Binary-Numbers </a>.
	*
	* @param num1 The first addend object
	* @param num2 The second addend object
	* @return A binary variable with a value of <i>num1+num2</i>.
	*/
	public static Binary add(Binary num1,Binary num2)
	{
		// the index of the first digit of each number
		int ind1=num1.number.length()-1;
		int ind2=num2.number.length()-1;
		//initial variable
		int carry=0;
		String num3="";  // the binary value of the sum
		while(ind1>=0 ||  ind2>=0 || carry!=0) // loop until all digits are processed
		{
			int sum=carry; // previous carry
			if(ind1>=0){ // if num1 has a digit to add
				sum += (num1.number.charAt(ind1)=='1')? 1:0; // convert the digit to int and add it to sum
				ind1--; // update ind1
			}
			if(ind2>=0){ // if num2 has a digit to add
				sum += (num2.number.charAt(ind2)=='1')? 1:0; // convert the digit to int and add it to sum
				ind2--; //update ind2
			}
			carry=sum/2; // the new carry
			sum=sum%2;  // the resultant digit
			num3 =( (sum==0)? "0":"1")+num3; //convert sum to string and append it to num3
		}
		Binary result=new Binary(num3);  // create a binary object with the calculated value.
		return result;
		
	}
	
	/**
	* Bitwise OR operation on two binary variables.
	* Performs OR on each bit: 0 OR 0 = 0, 0 OR 1 = 1, 1 OR 0 = 1, 1 OR 1 = 1
	*
	* @param num1 The first binary object
	* @param num2 The second binary object
	* @return A binary variable with a value of <i>num1 OR num2</i>.
	*/
	public static Binary or(Binary num1, Binary num2)
	{
		// Get the length of both numbers
		int ind1 = num1.number.length() - 1;
		int ind2 = num2.number.length() - 1;
		String result = "";
		
		// Process each bit from right to left
		while(ind1 >= 0 || ind2 >= 0)
		{
			int bit1 = 0;
			int bit2 = 0;
			
			// Get bit from num1 if available
			if(ind1 >= 0) {
				bit1 = (num1.number.charAt(ind1) == '1') ? 1 : 0;
				ind1--;
			}
			
			// Get bit from num2 if available
			if(ind2 >= 0) {
				bit2 = (num2.number.charAt(ind2) == '1') ? 1 : 0;
				ind2--;
			}
			
			// Perform OR operation
			int orResult = bit1 | bit2;
			result = ((orResult == 0) ? "0" : "1") + result;
		}
		
		return new Binary(result);
	}
	
	/**
	* Bitwise AND operation on two binary variables.
	* Performs AND on each bit: 0 AND 0 = 0, 0 AND 1 = 0, 1 AND 0 = 0, 1 AND 1 = 1
	*
	* @param num1 The first binary object
	* @param num2 The second binary object
	* @return A binary variable with a value of <i>num1 AND num2</i>.
	*/
	public static Binary and(Binary num1, Binary num2)
	{
		// Get the length of both numbers
		int ind1 = num1.number.length() - 1;
		int ind2 = num2.number.length() - 1;
		String result = "";
		
		// Process each bit from right to left
		while(ind1 >= 0 || ind2 >= 0)
		{
			int bit1 = 0;
			int bit2 = 0;
			
			// Get bit from num1 if available
			if(ind1 >= 0) {
				bit1 = (num1.number.charAt(ind1) == '1') ? 1 : 0;
				ind1--;
			}
			
			// Get bit from num2 if available
			if(ind2 >= 0) {
				bit2 = (num2.number.charAt(ind2) == '1') ? 1 : 0;
				ind2--;
			}
			
			// Perform AND operation
			int andResult = bit1 & bit2;
			result = ((andResult == 0) ? "0" : "1") + result;
		}
		
		return new Binary(result);
	}
	
	/**
	* Multiply two binary variables using repeated addition.
	* The multiplication is performed by adding num1 to itself num2 times.
	*
	* @param num1 The first multiplicand object
	* @param num2 The second multiplicand object
	* @return A binary variable with a value of <i>num1 * num2</i>.
	*/
	public static Binary multiply(Binary num1, Binary num2)
	{
		// If either number is zero, return zero
		if(num1.number.equals("0") || num2.number.equals("0")) {
			return new Binary("0");
		}
		
		Binary result = new Binary("0");
		
		// Process each bit of num2 from right to left
		for(int i = num2.number.length() - 1; i >= 0; i--)
		{
			// If current bit is 1, add shifted num1 to result
			if(num2.number.charAt(i) == '1')
			{
				// Calculate shift amount (position from right)
				int shift = num2.number.length() - 1 - i;
				
				// Create shifted version of num1 (append zeros)
				String shiftedValue = num1.number;
				for(int j = 0; j < shift; j++) {
					shiftedValue += "0";
				}
				
				Binary shiftedNum1 = new Binary(shiftedValue);
				result = add(result, shiftedNum1);
			}
		}
		
		return result;
	}
}	
