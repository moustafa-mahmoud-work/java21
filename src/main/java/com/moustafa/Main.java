package com.moustafa;

import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Program started!");
        new Main().run();
        System.out.println("Done!");
    }

    public void run() {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            Future<Result> task1 = executor.submit(() -> fetchData("User", 1));
            Future<Result> task2 = executor.submit(() -> fetchData("Order", 1));
            Future<Result> task3 = executor.submit(() -> fetchData("Payment", 1));


            Result result1 = task1.get();
            Result result2 = task2.get();
            Result result3 = task3.get();
            System.out.println(result1);
            System.out.println(result2);
            System.out.println(result3);


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Result fetchData(String source, long delay) {
        System.out.println("####################### Fetching Data Started!");
        var scheduler = Executors.newSingleThreadScheduledExecutor();// Simulating I/O latency
        scheduler.schedule(() -> {
            System.out.println("Waiting...");
        }, delay, TimeUnit.SECONDS);
        return new Result(source + " Data.");
    }
}

class Result {
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    private String description;

    public Result(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Result{" +
                "description='" + description + '\'' +
                '}';
    }
}