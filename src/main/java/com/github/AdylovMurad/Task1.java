package com.github.AdylovMurad;

import java.util.Random;
import java.util.Scanner;

public class Task1 implements Runnable {

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите размер массива: ");
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("Размер не может быть отрицательным!");
            return;
        }

        int[] array = new int[n];
        Random random = new Random();

        System.out.println("Массив:");
        for (int i = 0; i < n; i++) {
            array[i] = random.nextInt(201) - 100;
            System.out.print(array[i] + " ");
        }
        System.out.println();

        if (n == 0) {
            System.out.println("Массив пустой!");
            return;
        }

        int minValue = array[0];
        int minAbs = Math.abs(array[0]);

        for (int i = 1; i < n; i++) {
            int currentAbs = Math.abs(array[i]);
            if (currentAbs < minAbs) {
                minAbs = currentAbs;
                minValue = array[i];
            }
        }

        System.out.println("Минимальное по модулю: " + minValue);
    }
}