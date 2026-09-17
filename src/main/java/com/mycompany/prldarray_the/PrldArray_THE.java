/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prldarray_the;

/**
 *
 * @author Contributor
 */
public class PrldArray_THE {

    public static void main(String[] args) {
             int SIZE = 6;
        int[] points = {30, 10, 5, 20, 25, 30};
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun"};
        int totalPoints = 0;
        int averagePoints = 0;
        int minPoints = points[0];
        int maxPoints = points[0];
        String minMonth = months[0];
        String maxMonth = months[0];

        // Compute total points
        for (int i = 0; i < SIZE; i++) {
            totalPoints += points[i];
        }

        // Compute average points per month
        averagePoints = totalPoints / SIZE;

        // Find month with the lowest and highest points
        for (int i = 0; i < SIZE; i++) {
            if (points[i] < minPoints) {
                minPoints = points[i];
                minMonth = months[i];
            }
            if (points[i] > maxPoints) {
                maxPoints = points[i];
                maxMonth = months[i];
            }
        }

        // Print the report
        System.out.println("Total number of points: " + totalPoints);
        System.out.println("Average points per month: " + averagePoints);
        System.out.println("Month with the lowest points: " + minMonth);
        System.out.println("Month with the highest points: " + maxMonth);
    }
    }

