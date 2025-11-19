package game21;

import java.util.Random;
import java.util.Scanner;

public class FirstTo21 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int num = 0;

        System.out.println("Welcome to Game 21 ");
        System.out.println("Rules: ");
        System.out.println(" Two players: You and the your computer!");
        System.out.println(" Increase the number with 1 or 2 ");
        System.out.println(" The first who has 21 wins! ");


        while (num < 21) {
            int playerMove = 0;
            while (playerMove != 1 && playerMove != 2) {
                System.out.println(" Choose 1 or 2: ");
                if (scanner.hasNext()) {
                    playerMove = scanner.nextInt();
                } else {
                    scanner.next();
                }
            }
            num += playerMove;
            System.out.println(" You choose: " + " " + num);

            if (num == 21) {
                System.out.println(" YOU WON!!! ");
                break;
            }
            int computerMove = (num + 2 >= 21) ? 1 : random.nextInt(2) + 1;
            num += computerMove;
            System.out.println(" Computers chose: " + computerMove);
            System.out.println(" Result:  " + num);

            if (num == 21) {
                System.out.println(" Computer won! Better luck next time :)");
                break;
            }
        }
        scanner.close();
    }
}
