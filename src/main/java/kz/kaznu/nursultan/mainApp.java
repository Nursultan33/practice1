package kz.kaznu.nursultan;

import javax.naming.PartialResultException;
import java.util.Arrays;

public class mainApp {
    public static void main(String[] args) {

    }


    public static void cycleFor() {
        for (int i = 0; i < 3; i++) {
            System.out.println("Hello world!");
        }
        for (int i = 10; i <= 100; i += 10) {
            if (i > 20 && i < 50) {
                continue;
            }
            System.out.println(i);
        }
    }

    public static void showArr() {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(arr));
    }

    public static void trickyProblem() {
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {4, 5, 6};
        arr2 = arr1;
        arr1[0] = 5;
        arr2[1] = 10;
        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.toString(arr2));
    }

    public static void comparisonArrays() {
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {1, 2, 3};
        System.out.println(Arrays.equals(arr1, arr2));
    }

    public static void fillUpAllCells() {
        int[] arr = new int[20];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = 2;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void prefilledArr() {
        int[] arr = {1, -4, 5, -17, 40};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println("Sum: " + sum);
    }

    public static void fillUpHalfArr() {
        int[] arr = new int[8];
        for (int i = 0; i < arr.length / 2; i++) {
            arr[i] = 2;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void countingMachine() {
        int[] arr = {1, 2, -6, 9, -3};
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                count++;
            }
        }
        System.out.println("Number of positive cells: " + count);
    }

    public static void sumAndPrint(int... arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println(sum);
    }


}
