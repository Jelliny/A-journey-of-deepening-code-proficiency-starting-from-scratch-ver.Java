package T1package.arithmetic;

import java.util.Arrays; 

public class T1arithmetic {
    public static double sum(double[] arr){
        double sum = 0;
        for (double d : arr) {
            sum += d;
        }
        return sum;
    }

    public static double avg(double[] arr){
        if (arr == null || arr.length == 0) {
            return 0; 
        }
        return sum(arr) / arr.length;
    }

    public static void sort(double[] arr){
        Arrays.sort(arr);
    }
}