import java.util.Random;
import java.util.Scanner;

public class Dice {
    Scanner sc = new Scanner(System.in);

    public int diceRoll() {
        Random rand = new Random();
        return rand.nextInt(6) + 1;
    }

    public int getRollsFromUser() {
        int roll = 0;
        while (true) {
            System.out.println("How many time do you want to scroll the dice?");
            if (sc.hasNextInt()) {
                roll = sc.nextInt();
                if(roll>0)
                {
                    break;
                }
                else
                {
                    System.out.println("Please enter a positive number.");
                }
            }
                else {
                    System.out.println("enter a valid integer number ");
                    sc.next();
                }
            }
            return roll;
        }

    public void closeScanner()
    {
        sc.close();
    }
}
