import java.util.Scanner;

public class Fibonacci {
    public static int fib(int n) {

        if (n == 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        } else {
            return fib(n - 1) + fib(n - 2);
        }

    }

    public int[] plusOne(int[] digits) {

        for (int i = digits.length - 1; i >= 0; i--) {

            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            } else {
                digits[i] = 0;
            }

        }
        int newResult[] = new int[digits.length + 1];
        newResult[0] = 1;
        return newResult;

    }

    public static int[] runningSum(int[] nums) {

        int result[] = new int[nums.length];

        // Brute Force
        // for (int i = 0; i < nums.length; i++) {
        // int sum = 0;
        // for (int j = 0; j <= i; j++) {
        // sum += nums[j];
        // }
        // result[i] = sum;
        // }

        // Optimal
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            result[i] = sum;
        }

        return result;

    }

    public static int majorityElement(int[] nums) {

        int maxElm = nums[0];
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            if (count == 0) {
                maxElm = nums[i];
            }

            if (nums[i] == maxElm) {
                count++;
            } else {
                count--;
            }
        }

        return maxElm;

    }

    public static int[] sortedSquares(int[] nums) {

        int result[] = new int[nums.length];
        int lp = 0;
        int rp = nums.length - 1;

        for (int i = 0; i < nums.length; i++) {
            nums[i] = nums[i] * nums[i];
        }

        int lm = result.length - 1;

        while (lp <= rp) {
            if (nums[lp] > nums[rp]) {
                result[lm] = nums[lp];
                lp++;
            } else {
                result[lm] = nums[rp];
                rp--;
            }
            lm--;
        }

        return result;
    }

    public static int pivotIndex(int[] nums) {

        // Brute Force

        // int leftSum[] = new int[nums.length];
        // int rightSum[] = new int[nums.length];

        // int ls = 0;
        // int rs = 0;
        // for (int i = 0; i < nums.length; i++) {
        // ls += nums[i];
        // leftSum[i] = ls;
        // }
        // for (int i = rightSum.length - 1; i >= 0; i--) {
        // rs += nums[i];
        // rightSum[i] = rs;
        // }

        // for (int i = 0; i < nums.length; i++) {
        // System.out.print(leftSum[i] + " ");
        // }
        // System.out.println(" ");
        // for (int i = 0; i < nums.length; i++) {
        // System.out.print(rightSum[i] + " ");
        // }
        // System.out.println(" ");

        // for (int i = 0; i < nums.length; i++) {

        // if (leftSum[i] == rightSum[i]) {
        // return i;
        // }
        // }

        // Optimized

        int total = 0;
        for (int i = 0; i < nums.length; i++) {
            total += nums[i];
        }
        int left = 0;

        for (int i = 0; i < nums.length; i++) {
            int right = total - nums[i] - left;
            if (left == right) {
                return i;
            }
            left += nums[i];
        }

        return -1;

    }

    public static void main(String args[]) {
        Scanner Scn = new Scanner(System.in);

        int arr[] = { 1, 7, 3, 6, 5, 6 };
        // int output[] = runningSum(arr);

        // for (int i = 0; i < output.length; i++) {
        // System.out.print(output[i] + " ");
        // }
        // System.out.println(" ");

        // int n = Scn.nextInt();

        // int res = fib(n);

        int pi = pivotIndex(arr);
        System.out.println(pi);

        // System.out.println("The Fibonacci sequence is " + res);

    }
}
