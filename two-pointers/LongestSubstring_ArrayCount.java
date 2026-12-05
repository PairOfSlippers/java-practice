// LeetCode #3 - Longest Substring Without Repeating Characters
// Time : O(n) || Space : O(1) (Fixed Size-128 array)
// Fastest because at a time each character is added once and removed only once.

import java.util.Scanner;

public class LongestSubstring_ArrayCount {
    public static int findSubstring(String s) {
        int right = 0, left = 0, max = 0;
        int[] arr = new int[128];
        for (right = 0; right < s.length(); right++) {
            arr[s.charAt(right)]++;
            while (arr[s.charAt(right)] > 1) {
                arr[s.charAt(left)]--;
                left++;
            }
            max = Math.max(max, right - left + 1);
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