package First;

import java.util.Scanner;

public class FirstPull {
    public static void main(String[] args) {
        // Check the num
        Scanner in = new Scanner(System.in);
        float a = in.nextFloat();
        System.out.println(a < 0 ? "Число отрицательное." : "Число положительное.");

        //Length of string
        String string = in.next();
        System.out.println("Длинна введённой вами строки: " + string.length());

        //Last symbol of string
        System.out.println("Последний символ строки: " + string.charAt(string.length() - 1));

        //Chyot nechyot
        a = in.nextFloat();
        System.out.println(a % 2 == 0 ? a + " - число чётное" : a + " - число нечётное" );

        //Char at 0 index
        string = in.next();
        String string2 = in.next();
        if (string.startsWith(String.valueOf(string2.charAt(0)))) {
            System.out.println("Обе строки начинаются на букву " + string2.charAt(0));
        } else {
            System.out.println("Строки не начинаются на одну и ту же букву.");
        }
    }
}