package com.github.AdylovMurad;

public class TimerTask implements Task {
    private int seconds;
    private Thread timerThread;
    private volatile boolean running;

    public TimerTask(int seconds) {
        this.seconds = seconds;
    }

    @Override
    public void start() {
        if (timerThread != null && timerThread.isAlive()) {
            System.out.println("Таймер уже запущен!");
            return;
        }

        running = true;
        timerThread = new Thread(() -> {
            try {
                int remaining = seconds;
                System.out.println("Таймер запущен. Осталось: " + remaining + " сек");

                while (remaining > 0 && running) {
                    Thread.sleep(1000);
                    remaining--;

                    if (running) {
                        System.out.println("Осталось: " + remaining + " сек");
                    }
                }

                if (remaining == 0 && running) {
                    System.out.println("Таймер завершён");
                } else if (!running) {
                    System.out.println("Таймер остановлен досрочно на " + remaining + " сек");
                }

            } catch (InterruptedException e) {
                System.out.println("Таймер был прерван");
            }
        });

        timerThread.start();
    }

    @Override
    public void stop() {
        running = false;
        if (timerThread != null) {
            timerThread.interrupt();
        }
        System.out.println("Команда остановки таймера отправлена");
    }
}