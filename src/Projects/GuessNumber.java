package Projects;
import java.util.Scanner;
public class GuessNumber {
    public static void guessNumber(){

        int num = (int)(10 * Math.random() ) + 1 ;

        Scanner sc = new Scanner(System.in);

        System.out.println("Guess the number between 1 to 10 and attempt only 5 ");

        int attempt = 5;

        boolean guessed = false;

        for (int i = 1; i <= attempt; i++ ){
            System.out.print("Enter the guess number : ");
            int guess = sc.nextInt();

            if(guess == num){
                System.out.println(" Congratulations! You guessed the correct number.");
                guessed = true;
                sc.close();
                break;
            } else if (guess < num) {
                System.out.println("The number is greater than " + guess);
            }else {
                System.out.println("The number is less than " + guess);
            }
        }

        //If users run out of the attempts
        if(!guessed) {
            System.out.println("Your attempt is over , Ty again");
            System.out.println("So correct number is " + num);
            sc.close();
        }
    }


    public static void main(String[] args){
        guessNumber();
    }
}
