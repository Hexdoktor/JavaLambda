import java.util.stream.*;
import java.util.*;

@FunctionalInterface
interface Transformer{
    int apply(int x);
}

public class Task2 {
    public static void main(String[] args){

        Transformer doubler = x -> x*2;

        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9);

        int result = numbers.stream()
                .filter(n -> n % 2 != 0)   //keep only odds
                .map(doubler::apply)           //double each
                .reduce(0, Integer::sum); //sum them

        System.out.println("Result: " + result);
    }
}
