public class Task1 {
    public static double mean(int[] numbers){
        return java.util.Arrays.stream(numbers)
                .average()
                .orElse(0);
    }
}
