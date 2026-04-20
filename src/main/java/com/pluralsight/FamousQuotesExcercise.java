package com.pluralsight;
import java.util.Scanner;
public class FamousQuotesExcercise {

    static Scanner theScanner = new Scanner(System.in);
    public static void main(String[] args) {
        //Array for famous Quotes
        String[] famousQuotes = new String[10];

        //Add stuff into the array
        famousQuotes[0] = "Stay hungry, stay foolish.";
        famousQuotes[1] = "Less is more.";
        famousQuotes[2] = "Knowledge is power.";
        famousQuotes[3] = "Time is money.";
        famousQuotes[4] = "Dream big.";
        famousQuotes[5] = "Never give up.";
        famousQuotes[6] = "Stay curious.";
        famousQuotes[7] = "Be yourself";
        famousQuotes[8] = "Keep moving forward.";
        famousQuotes[9] = "Think different.";
        try {
            //Prompt the user to choose 1-10
            System.out.println("Please choose a number between 1 - 10");
            int usersChoice = theScanner.nextInt();
            System.out.println("Your Choice: " + famousQuotes[usersChoice-1]);
        }catch(Exception e){
            System.out.println("Sorry that was the wrong input");
        }

    }

}
