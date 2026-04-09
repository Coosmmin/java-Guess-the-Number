package org.example;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);
        //1.A Alegem dificultatea
        System.out.println("Choose difficulty");
        System.out.println("1. Easy");
        System.out.println("2. Medium");
        System.out.println("3. Hard");

        int choice=scanner.nextInt();
        int maxNumber;
        int lives;

        //1.B Seteam dificultatea

        if(choice==1)
        {
            maxNumber=50;
            lives=10;
        }else if(choice==2)
        {
            maxNumber=100;
            lives=7;
        }else if(choice==3)
        {
            maxNumber=500;
            lives=5;
        }else{
            System.out.println("Invalid choice! Default: Easy");
            maxNumber=50;
            lives=10;
        }
        //2.Generam numarul
        int correctnumber=new Random().nextInt(maxNumber) +1;
        System.out.println("Guess the number between 1 and "+ maxNumber);
        System.out.println("You have "+ lives + " lives!");
        //3. Jocul
        while(true)
        {
            System.out.println("Enter your guess: ");
            int number=scanner.nextInt();


            if(number==correctnumber)
            {
                System.out.println("Congratulations! U guessed the number!");
                break;
            }
            lives--;

            if( Math.abs(number-correctnumber)<=5){
                System.out.println("Very  close! \uD83D\uDD25");
            }
            if(lives==0)
            {
                System.out.println("You lost!Number was "+ correctnumber);
                break;

            }
            if(number>correctnumber)
            {
                System.out.println("The number is too big! " +lives + " lifes !");

            }else
            {
                System.out.print("The number is too small! " + lives + " lifes !");

            }
        }
        scanner.close();
    }
}