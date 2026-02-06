package com.ontariotechu.sofe3980U;

import org.joda.time.LocalTime;

/**
 * Binary Calculator Application
 * Demonstrates binary operations: Add, OR, AND, and Multiply
 */
public class App 
{
	/**
	* Main program: The entry point of the program. 
	* Prints the current local time, then demonstrates various binary operations.
	*
	* @param args: not used
	*/
    public static void main( String[] args )
    {
		LocalTime currentTime = new LocalTime();
		System.out.println("The current local time is: " + currentTime);
		System.out.println("\n========== Binary Calculator ==========\n");
		
		// Create two binary numbers
		Binary binary1 = new Binary("00010001000");
        System.out.println("First binary number is  " + binary1.getValue());
		Binary binary2 = new Binary("111000");
        System.out.println("Second binary number is " + binary2.getValue());
		
		System.out.println("\n--- Addition ---");
		Binary sum = Binary.add(binary1, binary2);
		System.out.println(binary1.getValue() + " + " + binary2.getValue() + " = " + sum.getValue());
		
		System.out.println("\n--- Bitwise OR ---");
		Binary orResult = Binary.or(binary1, binary2);
		System.out.println(binary1.getValue() + " OR " + binary2.getValue() + " = " + orResult.getValue());
		
		System.out.println("\n--- Bitwise AND ---");
		Binary andResult = Binary.and(binary1, binary2);
		System.out.println(binary1.getValue() + " AND " + binary2.getValue() + " = " + andResult.getValue());
		
		System.out.println("\n--- Multiplication ---");
		Binary product = Binary.multiply(binary1, binary2);
		System.out.println(binary1.getValue() + " * " + binary2.getValue() + " = " + product.getValue());
		
		System.out.println("\n--- Additional Examples ---");
		Binary num3 = new Binary("1010");
		Binary num4 = new Binary("1100");
		System.out.println("\nThird binary number is  " + num3.getValue());
		System.out.println("Fourth binary number is " + num4.getValue());
		
		System.out.println("\n" + num3.getValue() + " OR " + num4.getValue() + " = " + Binary.or(num3, num4).getValue());
		System.out.println(num3.getValue() + " AND " + num4.getValue() + " = " + Binary.and(num3, num4).getValue());
		System.out.println(num3.getValue() + " * " + num4.getValue() + " = " + Binary.multiply(num3, num4).getValue());
		
		System.out.println("\n=======================================");
    }
}
