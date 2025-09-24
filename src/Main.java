//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Dice dice = new Dice();
        int rolls = dice.getRollsFromUser();
        System.out.println("Rolling the dice " + rolls + " times...");
        for(int i=1 ; i <= rolls ; i++)
        {
            int result = dice.diceRoll();
            System.out.println("Roll " + i + " : " +result);
        }

     dice.closeScanner();

    }

}