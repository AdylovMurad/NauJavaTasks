package com.github.AdylovMurad;

import java.util.Scanner;

public class Task5 implements Runnable {

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Таймер обратного отсчёта");
        System.out.print("Количество секунд: ");
        int seconds = scanner.nextInt();

        if (seconds <= 0) {
            System.out.println("Количество секунд должно быть положительным");
            return;
        }

        TimerTask timer = new TimerTask(seconds);

        System.out.println("Команды: 'start' - запустить, 'stop' - остановить, 'exit' - выход");

        while (true) {
            System.out.print("> ");
            String command = scanner.next().toLowerCase();

            switch (command) {
                case "start":
                    timer.start();
                    break;
                case "stop":
                    timer.stop();
                    break;
                case "exit":
                    timer.stop();
                    System.out.println("Выход из программы");
                    return;
                default:
                    System.out.println("Неизвестная команда. Используйте: start, stop, exit");
            }
        }
    }
}