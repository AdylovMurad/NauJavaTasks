package com.github.AdylovMurad;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Task2 implements Runnable {

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите размер массива: ");
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("Размер не может быть отрицательным!");
            return;
        }

        ArrayList<Double> list = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < n; i++) {
            double num = (random.nextInt(2001) - 1000) / 10.0;
            list.add(num);
        }

        System.out.print("Исходный список: [");
        for (int i = 0; i < list.size(); i++) {
            System.out.printf("%.1f", list.get(i));
            if (i < list.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        if (n == 0) {
            System.out.println("Список пустой!");
            return;
        }

        quickSort(list, 0, list.size() - 1);

        System.out.print("Отсортированный список: [");
        for (int i = 0; i < list.size(); i++) {
            System.out.printf("%.1f", list.get(i));
            if (i < list.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    private void quickSort(ArrayList<Double> list, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(list, low, high);
            quickSort(list, low, pivotIndex - 1);
            quickSort(list, pivotIndex + 1, high);
        }
    }

    private int partition(ArrayList<Double> list, int low, int high) {
        double pivot = list.get(high);
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (list.get(j) <= pivot) {
                i++;
                swap(list, i, j);
            }
        }

        swap(list, i + 1, high);
        return i + 1;
    }

    private void swap(ArrayList<Double> list, int i, int j) {
        double temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
}