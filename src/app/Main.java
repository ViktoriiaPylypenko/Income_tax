package app;

import java.util.Random;
import java.util.Scanner;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        // 1. Створіть масив цілих чисел з 15 елементами.
        int[] arr = new int[15];
        Random random = new Random();

        // 2. Заповніть масив випадковими цілими числами в діапазоні від 1 до 100.
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(100) + 1;
        }

        // 3. Виведіть початковий вигляд масиву.
        System.out.println("Початковий вигляд масиву: " + Arrays.toString(arr));

        // 4. Відсортуйте масив за допомогою алгоритму сортування вставкою (Insertion Sort) в порядку зростання.
        insertionSort(arr);

        // 5. Виведіть відсортований масив.
        System.out.println("Відсортований масив: " + Arrays.toString(arr));

        // 6. Попросіть користувача ввести число для пошуку в масиві.
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть число для пошуку: ");
        int target = scanner.nextInt();

        // 7. Використовуючи алгоритм бінарного пошуку, знайдіть і виведіть індекс введеного користувачем числа
        // у відсортованому масиві або повідомте, якщо числа немає.
        int index = binarySearch(arr, target);

        if (index != -1) {
            System.out.println("Індекс числа " + target + " у відсортованому масиві: " + index);
        } else {
            System.out.println("Число не знайдено");
        }
    }

        // Сортування вставкою
    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

        // Бінарний пошук
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }
}

