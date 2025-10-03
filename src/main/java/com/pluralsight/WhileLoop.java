package com.pluralsight;

public class WhileLoop {

    /*
        Create a class called WhileLoop. Add a main() method and create a while
        loop to display the text "I love Java" 5 times.
     */

    public static void main(String[] args) {

        // declare and initialize loop control variable
        int i = 0;

        // this loops 5 times, starting the count from 0
        while (i < 5) {

            // increment the loop control variable by 1
            i++;

            // Print out I love java each loop
            System.out.println("I love Java");
        }

    }

}
