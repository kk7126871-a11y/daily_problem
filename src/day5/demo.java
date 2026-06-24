package day5;

import java.util.Arrays;

public class demo {
    public static void main(String[] args) {
        int[] arr = {2, 5, 3, 8, 1};
        int min = Arrays.stream(arr).min().orElse(Integer.MAX_VALUE);
        System.out.println("Min: " + min);
    }
}
