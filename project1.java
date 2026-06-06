import java.util.Scanner;
import java.util.Random;
public class project1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        char playagain;
        do {
            int randomnumber = rand.nextInt(100)+1;
            int attempts = 0;
            int maxattempts = 5;

            System.out.println("========Number game==========56");
            System.out.println("guessing game ");
            System.out.println("you have 5 attempts");

            while(attempts < maxattempts) {
                System.out.println("enter the guess number");
               int guess = sc.nextInt();
                attempts++;
                if(guess > randomnumber)
                {
                    System.out.println("too high");
                }
                else if(guess < randomnumber){
                    System.out.println("too low");
                }
                else{
                    int score = 100 - (attempts * 10);
                    System.out.println("correct answer");
                    System.out.println("score"+score);
                    System.out.println("You guessed in the attempts:" +attempts );
                    break; 
                }
                
            }
            if(attempts==maxattempts){
                System.out.println("Game over");
                System.out.println("correct answer is "+randomnumber);
            }
            System.out.println("do you want to play again?(y/n)");
            playagain = sc.next().charAt(0);

        }while(playagain == 'y' || playagain == 'Y');
        System.out.println("thanks for playing");
        sc.close();
    }
}