// LeetCode #3 - Longest Substring Without Repeating Characters
// Time : O(n) || Space : O(1) (Fixed Size-128 array)
// Slowest speed due to 128 rescans every iteration.

import java.util.Scanner;

public class LongestSubstring_Recount {

    public static boolean hasDuplicate(String s, int left, int right) {
        int[] arr = new int[128];
        for (int i = left; i <= right; i++)
            arr[s.charAt(i)]++;
        for (int i = 0; i < 128; i++) {
            if (arr[i] > 1)
                return true;
        }
        return false;
    }

    public static int findSubstring(String s) {
        if (s.length() == 0)
            return 0;
        if (s.length() == 1)
            return 1;
        int right = 0, left = 0, max = Integer.MIN_VALUE;
        while (right < s.length() - 1) {
            right++;
            if (hasDuplicate(s, left, right))
                left++;
            int c = right - left + 1;
            if (c > max)
                max = c;
        }
        return max;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter string: ");
        String s = in.nextLine();
        System.out.println("Longest Substring without repeating characters: " + findSubstring(s));
    }
}