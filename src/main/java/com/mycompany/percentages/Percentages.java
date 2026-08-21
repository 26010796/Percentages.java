

package com.mycompany.percentages;

/**
 *
 * @author OLUGA DK NEMARANZHE
 */
public class Percentages {

    public static void main(String[] args) {
        
        double firstNumber = 2.0;
        double secondNumber = 5.0;

        computePercent(firstNumber, secondNumber);

        // Call the method again with the values reversed
        computePercent(secondNumber, firstNumber);
    }

    public static void computePercent(double first, double second) {

        double percentage = (first / second) * 100;

        System.out.println(first + " is " + percentage
                + " percent of " + second);
    }
}
    
    
    
    
