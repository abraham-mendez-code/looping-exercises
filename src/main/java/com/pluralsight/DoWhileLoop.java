package com.pluralsight;

public class DoWhileLoop {

    public static void main(String[] args) {

        // declare and initialize the loop control variable
        int i = 0;

        // this loop executes the block of code
        do {

            // increment the loop control variable
            i++;

            System.out.println("I love Java");

            // then checks if the condition is met before running another loop
        } while (i < 5);

    }

}
