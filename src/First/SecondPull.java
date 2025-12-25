package First;

import java.io.FilterOutputStream;
import java.util.Scanner;

public class SecondPull {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // First num of number
        String number = in.next();
        System.out.println("Первая цифра числа по разряду - " + number.charAt(number.length() - 1));
        System.out.println("Первая цифра числа, которая стоит в начале - " + number.charAt(0));

        // Last num of number
        number = in.next();
        System.out.println("Последняя цифра числа, по разряду - " + number.charAt(0));
        System.out.println("Последняя цифра числа по базовой логике - " + number.charAt(number.length() - 1));

        // Sum of first and last number of num
        number = in.next();
        System.out.println(Integer.parseInt(String.valueOf(number.charAt(0))) + Integer.parseInt(String.valueOf(number.charAt(number.length() - 1))));

        // Length of number
        number = in.next();
        System.out.println(number.length());

        // Starts with.
        number = in.next();
        String number2 = in.next();
        if (number.startsWith(String.valueOf(number2.charAt(0)))) {
            System.out.println("Оба числа начинаются на цифру " + number2.charAt(0));
        } else {
            System.out.println("Числу не начинаются на одну и ту же цифру.");
        }
    }
}
