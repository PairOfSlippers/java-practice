// LeetCode #643 - Maximum Average Subarray I
// Time : O(n) || Space : O(1)

import java.util.Scanner;

public class MaximumAverageSubarray {
    public static double MaxAvg(int[] nums, int k) {
        int left = 0, right = k - 1;
        double sum = 0;
        for (int i = 0; i < k; i++)
            sum += nums[i];
        double max = sum;
        while (right < nums.length - 1) {
            sum -= nums[left++];
            sum += nums[++right];
            if (sum > max)
                max = sum;
        }
        return max / k;
    }

    public static void main(String[] args) {
        System.out.println("Enter array size: ");
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] nums = new int[n];
        System.out.println("Enter array elements: ");
        for (int i = 0; i < n; i++)
            nums[i] = in.nextInt();
        System.out.println("Enter window size: ");
        int k = in.nextInt();
        System.out.println("Maximum Average of Subarray is: " + MaxAvg(nums, k));
    }
}