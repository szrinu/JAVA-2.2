package autoboxing;

import java.util.*;

public class SumIntegers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter integers separated by space: ");
        String[] inputs = sc.nextLine().split(" ");
        List<Integer> numbers = new ArrayList<>();
        for (String s : inputs) {
            numbers.add(Integer.parseInt(s)); // autoboxing
        }
        int sum = 0;
        for (Integer num : numbers) {
            sum += num; // unboxing
        }
        System.out.println("Sum = " + sum);
        sc.close();
    }
}
