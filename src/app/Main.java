package app;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1.Напишіть метод, який приймає ціле число як аргумент і виводить його квадрат.
        // виклик методу
        System.out.print("1. Введіть ціле число: ");
        int num = sc.nextInt();
        printSquare(num);

        // 2. Напишіть метод, який приймає два аргументи типу double - радіус та висоту - і повертає об'єм циліндра.
        // Виведіть об'єм циліндра на екран.
        // виклик методу
        double radius = 3.5;
        double height = 10.0;
        double volume = cylinderVolume(radius, height);
        System.out.println("\n2. Об'єм циліндра з радіусом " + radius +
                " і висотою " + height + " дорівнює " + volume + ".");

        // 3.Напишіть метод, який приймає масив цілих чисел та обчислює і повертає суму всіх елементів масиву.
        // виклик методу
        int[] arr = {10, 20, 30, 40, 50};
        System.out.println("\n3. Масив чисел: " + Arrays.toString(arr));
        System.out.println("  Сума всіх елементів масиву дорівнює " + sumArray(arr) + ".");

        sc.nextLine(); // очистка буфера

        // 4.Напишіть метод, який приймає рядок (String) як аргумент та повертає новий рядок,
        // який складається з букв цього рядка у зворотньому порядку.
        //виклик методу
        System.out.print("\n4. Введіть рядок: ");
        String text = sc.nextLine();
        System.out.println("  Рядок в зворотньому порядку: " + reverse(text));

        // 5.Напишіть метод, який приймає два цілих числа, a та b, і повертає результат a^b (a підняте до степеня b).
        //виклик методу
        System.out.print("\n5. Введіть a: ");
        int a = sc.nextInt();
        System.out.print("  Введіть b: ");
        int b = sc.nextInt();
        System.out.println("  Результат " + a + "^" + b + " дорівнює " + power(a, b) + ".");

        sc.nextLine(); // очистка

        // 6.Напишіть метод, який приймає параметри: ціле число n і рядок text.
        // Метод повинен вивести текстовий рядок text n рази, розділяючи кожен рядок символом переносу.
        //виклик методу
        System.out.print("\n6. Введіть ціле число n: ");
        int n = sc.nextInt();
        sc.nextLine();

        System.out.print("  Введіть текстовий рядок: ");
        String line = sc.nextLine();
        printTextNTimes(n, line);
    }
    // реалізація методу к №1
    public static void printSquare(int num){
        System.out.println(" Квадрат числа " + num + " дорівнює " + (num * num) + ".");
    }
    // реалізація методу к №2
    public static double cylinderVolume(double r, double h) {
        return Math.PI * r * r * h;
    }

    // реалізація методу к №3
    public static int sumArray(int[] array) {
        int sum = 0;
        for (int num : array) {
            sum += num;
        }
        return sum;
    }

    // реалізація методу к №4
    public static String reverse(String s) {
        StringBuilder res = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) {
            res.append(s.charAt(i));
        }
        return res.toString();
    }

    // реалізація методу к №5
    public static int power(int a, int b) {
        int result = 1;
        for (int i = 0; i < b; i++) {
            result *= a;
        }
        return result;
    }

    // реалізація методу к №6
    public static void printTextNTimes(int n, String text) {
        for (int i = 0; i < n; i++) {
            System.out.println("  " + text);
        }
    }
}