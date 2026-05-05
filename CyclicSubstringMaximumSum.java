import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        
        int n = s.length();
        String doubled = s + s;  // Handle cyclic nature
        
        Set<Character> set = new HashSet<>();
        
        int left = 0;
        int currentSum = 0;
        int maxSum = 0;
        
        for (int right = 0; right < doubled.length(); right++) {
            char ch = doubled.charAt(right);
            
            // If duplicate OR window size exceeds n → shrink window
            while (set.contains(ch) || (right - left + 1) > n) {
                char leftChar = doubled.charAt(left);
                set.remove(leftChar);
                currentSum -= (leftChar - 'a' + 1);
                left++;
            }
            
            // Add current character
            set.add(ch);
            currentSum += (ch - 'a' + 1);
            
            // Update max sum
            maxSum = Math.max(maxSum, currentSum);
        }
        
        System.out.println(maxSum);
    }
}