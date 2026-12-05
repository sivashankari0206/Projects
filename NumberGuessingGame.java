package Projects.Day4;

import java.util.Scanner;

public class NumberGuessingGame{
    public static void main(String[] args) {
        System.out.println("Guess a number between 1 and 100 : ");
        Scanner sc=new Scanner(System.in);
        int comp=(int) Math.floor(Math.random()*100+1);
        int attempts=0;
        while (true){

            System.out.print("Guess again : ");
            int user= sc.nextInt();
            if (user==comp){
                System.out.println("Correct ! You won!");
                System.out.println("Total attempts : "+attempts);
                break;

            } else if (user>comp) {
                System.out.println("Too high !");
                attempts++;

            }else {
                System.out.println("Too low !");
                attempts++;
            }





        }
    }

}

