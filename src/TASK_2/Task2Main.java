package TASK_2;

import java.util.*;

public class Task2Main {
    public static void main(String[] args){
        List<Integer> numbers = new ArrayList<>(Arrays.asList(10,100,50,500,5,15,12,3,9,11,17));

        // remove even numbers
        numbers.removeIf(n -> n % 2 == 0);

        System.out.println("After removing even numbers:");
        System.out.println(numbers);

        // double odd numbers
        numbers.replaceAll(n -> n * 2);

        System.out.println("After doubling odd numbers:");
        System.out.println(numbers);

        //sum the numbers
        int sum = 0;
        for(Integer n : numbers){
            sum += n;
        }

        System.out.println("Sum of numbers: " + sum);
    }
}
