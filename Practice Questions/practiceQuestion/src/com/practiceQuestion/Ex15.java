package com.practiceQuestion;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Worker {
    String name;
    Double salary;

    public Worker(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class Ex15 {

    public static void main(String[] args) {

        List<Worker> list = Arrays.asList(
                new Worker("Amit", 40000.00),
                new Worker("Akash", 4000.00),
                new Worker("Ahi", 50000.00)
        );

        list.stream()
            .sorted(Comparator.comparing((Worker w) -> w.salary).reversed())
            .forEach(w -> System.out.println(w.name + " : " + w.salary));
    }
}
