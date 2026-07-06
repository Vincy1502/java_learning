import java.util.*;

public class Leetcode2520 {

    public int countDigits(int num) {
        ArrayList<Integer> digits = new ArrayList<>();

        int val = num;
        while (val > 0) {
            digits.add(0, val % 10);
            val /= 10;
        }

        int count = 0;
        for (int digit : digits) {
            if (num % digit == 0) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        Leetcode2520 solution = new Leetcode2520();

        System.out.println("Output: " + solution.countDigits(num));

        sc.close();
    }
}