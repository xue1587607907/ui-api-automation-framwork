package com.guiji.testcase;

/**
 * @description:
 * @author: Jodie
 * @time: 2025/3/20
 */

    public class Test {
    public static void main(String[] args) {
        int start = 2; // 范围开始
        int end = 100; // 范围结束

        System.out.println("在范围 " + start + " 到 " + end + " 内满足条件的数有：");

        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
    }

    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    }

