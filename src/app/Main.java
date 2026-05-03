package app;

import java.util.Random;

public class Main {
    public static void main(String[] args) {

        //Створіть двовимірний масив цілих чисел розмірністю 4x4.
        int[][] m = new int[4][4];
        Random r = new Random();

        // Заповніть матрицю випадковими цілими числами в діапазоні від 1 до 50.
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                m[i][j] = r.nextInt(50) + 1;
            }
        }

        // Виведіть матрицю на екран у вигляді таблиці.
        System.out.println("Матриця 4x4:");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.printf("%4d", m[i][j]);
            }
            System.out.println();
        }

        int sumEvenRows = 0;
        int sumOddRows = 0;
        long prodEvenCols = 1;
        long prodOddCols = 1;

        // Знайдіть суму всіх елементів в парних рядках (рядок 0, 2) 
        // та суму всіх елементів в непарних рядках (рядок 1, 3).
        //Знайдіть добуток всіх елементів в парних стовпцях (стовпцях 0, 2) 
        // та добуток всіх елементів в непарних стовпцях (стовпцях 1, 3).

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {

                // сума в рядках
                if (i % 2 == 0)
                    sumEvenRows += m[i][j];
                else
                    sumOddRows += m[i][j];

                // добуток в стовпцях
                if (j % 2 == 0)
                    prodEvenCols *= m[i][j];
                else
                    prodOddCols *= m[i][j];
            }
        }

        // Виведіть результати сум та добутків для парних і непарних рядків та стовпців.
        System.out.println();
        System.out.println("Сума елементів у парних рядках (рядок 0, 2): " + sumEvenRows);
        System.out.println("Сума елементів у непарних рядках (рядок 1, 3): " + sumOddRows);
        System.out.println("Добуток елементів у парних стовпцях (стовпець 0, 2): " + prodEvenCols);
        System.out.println("Добуток елементів у непарних стовпцях (стовпець 1, 3): " + prodOddCols);

       boolean isMagic = true;

        //Перевірте, чи матриця є магічним квадратом.
        //Магічний квадрат - це квадратна матриця, в якій суми всіх рядків, стовпців та діагоналей рівні між собою.

           // сума першого рядка
           int targetSum = 0;
           for (int j = 0; j < 4; j++) {
               targetSum += m[0][j];
           }

           // перевірка рядків
           for (int i = 0; i < 4; i++) {
               int rowSum = 0;
               for (int j = 0; j < 4; j++) {
                   rowSum += m[i][j];
               }
               if (rowSum != targetSum) {
                   isMagic = false;
               }
           }

           // перевірка стовпців
           for (int j = 0; j < 4; j++) {
               int colSum = 0;
               for (int i = 0; i < 4; i++) {
                   colSum += m[i][j];
               }
               if (colSum != targetSum) {
                   isMagic = false;
               }
           }

           // діагоналі
           int d1 = 0, d2 = 0;
           for (int i = 0; i < 4; i++) {
               d1 += m[i][i];
               d2 += m[i][3 - i];
           }

           if (d1 != targetSum || d2 != targetSum) {
               isMagic = false;
           }

           System.out.println();
           if (isMagic)
               System.out.println("Матриця є магічним квадратом.");
           else
               System.out.println("Матриця не є магічним квадратом.");
       }
}
