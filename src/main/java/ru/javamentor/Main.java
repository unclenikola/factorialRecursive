package ru.javamentor;

import java.util.Scanner;

public class Main {


    public static long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n должно быть >= 0");
        if (n == 0 || n == 1) return 1;
        return n * factorial(n - 1);
    }


    public static void main(String[] args) {
        System.out.println("введите не отрицательное число: ");
        Scanner sc = new Scanner(System.in);
        System.out.println(factorial(sc.nextInt()));
        sc.close();

    }
}
