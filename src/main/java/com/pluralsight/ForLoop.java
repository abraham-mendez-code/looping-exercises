package com.pluralsight;

public class ForLoop {

    /*
        Add another class to your application. Name it ForLoop and add a main()
        method. Use a for loop to display a countdown from 10 to 1 and then ends by
        displaying the word "Launch!"

        HINT: Inside the loop add Thread.sleep(1000); to pause 1 second between
        each number to slow the countdown. You will also need to update the main
        method definition as follows
     */

    public static void main(String[] args) throws InterruptedException {

        // print out message
        System.out.println("Countdown initiated!");

        // this uses Thread.sleep() to pause the program for 1 second (1000 milliseconds)
        Thread.sleep(1000);

        for (int i = 10; i > 0; i--) {

            // Print out current value of i starting from 10
            System.out.println(i);

            // this uses Thread.sleep() to pause the program for 1 second (1000 milliseconds)
            Thread.sleep(1000);

        }

        System.out.println("Launch!");

    }

}
