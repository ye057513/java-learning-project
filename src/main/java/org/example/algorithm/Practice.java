package org.example.algorithm;

import java.util.*;
public class Practice {
    public static void reverseArray(int[] arr) {
        for(int i=0;i< arr.length/2;i++) {
            int left=arr[i];
            int right=arr[arr.length-1-i];
            arr[i]=right;
            arr[arr.length-1-i]=left;
            System.out.println(Arrays.toString(arr));
        }

    }
    public static int[] twoSum(int[] nums, int target) {
        // TODO: 用 HashMap，key=数值, value=下标，一次遍历
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement) && map.get(complement) != i) {
                return new int[]{i, map.get(complement)};
            }
        }
        return new int[0];
    }
    public static int binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
    public static boolean isPalindrome(String s) {
        // TODO: 回文字符串
        int low = 0;
        int high = s.length() - 1;
        while (low < high) {
            char left = Character.toLowerCase(s.charAt(low));
            char right = Character.toLowerCase(s.charAt(high));
            if (!Character.isLetterOrDigit(left)) { low++; continue; }
            if (!Character.isLetterOrDigit(right)) { high--; continue; }
            if (left != right) return false;
            low++; high--;
        }
        return true;
    }
    public static boolean isValidBrackets(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if(c=='(' || c=='{' || c=='[') {
                stack.push(c);
            } else {
                if(stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                        (c == '}' && top != '{') ||
                        (c == ']' && top != '[')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        reverseArray(arr);
        System.out.println(isValidBrackets("()"));
        System.out.println(Arrays.toString(arr));
        System.out.println(isPalindrome("racecar"));
        System.out.println(Arrays.toString(twoSum(new int[]{2,7,11,15},9)));
        System.out.println(binarySearch(new int[]{1,2,3,4,5,6,7,8,9},5));
    }
}
