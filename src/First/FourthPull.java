package First;

import java.util.Scanner;

public class FourthPull {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // i % 2 == 0
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

        // foreach
        String str = "abcde";
        for (char symbol : str.toCharArray()) {
            System.out.println(symbol);
        }

        // clock
        byte num = in.nextByte();
        if (num >= 0 && num < 16) {
            System.out.println("Первая четверть часа.");
        } else if (num >= 16 && num < 31) {
            System.out.println("Вторая четверть часа.");
        } else if (num >= 31 && num < 46) {
            System.out.println("Третья четверть часа.");
        } else if (num >= 46 && num <= 60) {
            System.out.println("Четвёртая четверть часа.");
        } else {
            System.out.println("Что-то пошло не так...");
        }
    }
}
