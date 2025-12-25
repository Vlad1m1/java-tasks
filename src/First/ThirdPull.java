package First;

import java.util.Scanner;

public class ThirdPull {
    public static void main(String[] args) {
        // 1 to 100
        for (int i = 1; i <= 100; i++) {
            System.out.println(i);
        }

        // 'bout string
        Scanner in = new Scanner(System.in);
        String string = in.next();
        if (string.length() == 1) {
            System.out.println(string);
        } else if (string.length() > 1) {
            System.out.println(string.charAt(string.length() - 2));
        }

        // num1 % num2
        int a = in.nextInt();
        int b = in.nextInt();
        System.out.println(a % b);

        // season of year
        byte num = in.nextByte();
        if (num >= 3 && num < 6) {
            System.out.println("Весна!");
        } else if (num >= 6 && num < 9) {
            System.out.println("Лето!");
        } else if (num >= 9 && num < 12) {
            System.out.println("Осень!");
        } else if (num == 12 || num == 1 || num == 2) {
            System.out.println("Зима!");
        } else {
            System.out.println("Что-то пошло не так.");
        }
    }
}
