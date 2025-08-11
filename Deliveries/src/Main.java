import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("--------------------------------------------------------------");
        System.out.println("DELIVERIES REPORT");
        System.out.println("--------------------------------------------------------------");

        int[][] numbers = {
                {128, 135, 139}, // 2018
                {155, 129, 175}, // 2019
                {129, 130, 185}  // 2020
        };

        String[] months = {"JAN", "        FEB", "        MAR"};
        String[] years = {"DELIVERIES 2018", "DELIVERIES 2019", "DELIVERIES 2020"};

        // Print header
        System.out.print("\t\t\t\t\t");
        for (String month : months) {
            System.out.print(month + "\t");
        }
        System.out.println();

        // Print rows
        for (int i = 0; i < years.length; i++) {
            System.out.print(years[i] + "\t");
            for (int j = 0; j < months.length; j++) {
                System.out.print("\t" + numbers[i][j] + "\t\t");
            }
            System.out.println();
        }

        // Calculate statistics
        int totalDeliveries = 0;
        int maxDeliveries = numbers[0][0];
        int minDeliveries = numbers[0][0];

        for (int[] row : numbers) {
            for (int value : row) {
                totalDeliveries += value;
                if (value > maxDeliveries) {
                    maxDeliveries = value;
                }
                if (value < minDeliveries) {
                    minDeliveries = value;
                }
            }
        }

        // Print statistics
        System.out.println("--------------------------------------------------------------");
        System.out.println("DELIVERIES STATISTICS");
        System.out.println("--------------------------------------------------------------");
        System.out.println("TOTAL DELIVERIES:   " + totalDeliveries);
        System.out.println("MAXIMUM DELIVERIES: " + maxDeliveries);
        System.out.println("MINIMUM DELIVERIES: " + minDeliveries);
    }
}