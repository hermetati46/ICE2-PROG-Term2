package com.icetask2;

public class Main {

    public static void main(String[] args) {
        String[] gyms = {"GYM 1", "GYM 2", "GYM 3"};

        int[][] weightLoss = {
                {10, 20, 27},
                {22, 5, 20},
                {30, 20, 10}
        };

        System.out.println("GYM weightloss application");
        System.out.println("-------------------------------------------------------------------------------------");
        System.out.printf("%-8s %-10s %-10s %-10s | %-10s %-10s %-10s %-10s%n",
                "", "MONTH 1", "MONTH 2", "MONTH 3", "TOTAL", "AVG", "MIN", "MAX");
        System.out.println("-------------------------------------------------------------------------------------");

        for (int i = 0; i < gyms.length; i++) {
            int m1 = weightLoss[i][0];
            int m2 = weightLoss[i][1];
            int m3 = weightLoss[i][2];

            int total = m1 + m2 + m3;

            double avg = total / 3.0;

            int min = Math.min(m1, Math.min(m2, m3));

            int max = Math.max(m1, Math.max(m2, m3));

            System.out.printf("%-8s %-10s %-10s %-10s | %-10s %-10.2fkg %-10s %-10s%n",
                    gyms[i],
                    m1 + "kg",
                    m2 + "kg",
                    m3 + "kg",
                    total + "kg",
                    avg,
                    min + "kg",
                    max + "kg");
        }
    }
}
