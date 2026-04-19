package app;

import java.util.Random;
import java.util.Arrays;


public class Main {
    public static void main(String[] args) {

        // Створіть масив цілих чисел з 20 елементами.
        int[] arr = new int[20];
        Random rand = new Random();

        //Заповніть масив випадковими цілими числами в діапазоні від -100 до 100.
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(201) - 100; // от -100 до 100
        }

        // Виведення елементів масиву
        System.out.print("Елементи масиву: ");
        System.out.println(Arrays.toString(arr));

        // Знайдіть та виведіть суму всіх від'ємних чисел в масиві.
        int sumNeg = 0;
        for (int num : arr) {
            if (num < 0) {
                sumNeg += num;
            }
        }
        System.out.println("Сума від'ємних чисел: " + sumNeg);

        // Знайдіть та виведіть кількість парних і непарних чисел в масиві.
        int even = 0, odd = 0;
        for (int num : arr) {
            if (num % 2 == 0) even++;
            else odd++;
        }
        System.out.println("Кількість парних чисел: " + even);
        System.out.println("Кількість непарних чисел: " + odd);

        // Знайдіть найбільший та найменший елементи масиву та їхні індекси.
        int min = arr[0], max = arr[0];
        int minIndex = 0, maxIndex = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
                minIndex = i;
            }
            if (arr[i] > max) {
                max = arr[i];
                maxIndex = i;
            }
        }

        System.out.println("Найменший елемент: " + min + " (з індексом " + minIndex + ")");
        System.out.println("Найбільший елемент: " + max + " (з індексом " + maxIndex + ")");

        // Знайдіть і виведіть середнє арифметичне чисел, розташованих після першого від'ємного числа у масиві
        // (або повідомте, якщо від'ємних чисел немає).
        int firstNegIndex = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                firstNegIndex = i;
                break;
            }
        }

        if (firstNegIndex == -1) {
            System.out.println("Від'ємних чисел немає.");
        } else {
            int sum = 0;
            int count = 0;

            for (int i = firstNegIndex + 1; i < arr.length; i++) {
                sum += arr[i];
                count++;
            }

            if (count > 0) {
                double avg = (double) sum / count;
                System.out.println("Середнє арифметичне чисел після першого від'ємного числа: " + avg);
            } else {
                System.out.println("Після першого від'ємного числа немає елементів.");
            }
        }
    }
}