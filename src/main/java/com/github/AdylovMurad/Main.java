package com.github.AdylovMurad;

public class Main {
    public static void main(String[] args) {
        var tasks = new Runnable[] {
                new Task1(),
                new Task2(),
                new Task3(),
                new Task4(),
                new Task5()
        };

        System.out.println();

        for (var i = 0; i < tasks.length; i++) {
            var taskNum = i + 1;
            System.out.println("Task " + taskNum);

            tasks[i].run();
            System.out.println();
        }
    }


}