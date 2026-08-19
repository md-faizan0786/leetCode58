public class Solution58 {
    public int maxPower(String s) {
        int max = 1;
        int count =1;

        for(int i=1; i<s.length(); i++) {
            char curr = s.charAt(i);
            char pre  = s.charAt(i-1);

            if(curr==pre) {
                count++;
            } else {
                max = Math.max(max, count);
                count = 1;
            }
        }

        max = Math.max(max, count);

        return max;
    }

    public static void main(String[] args) {
        Solution58 solution = new Solution58();
        System.out.println(solution.maxPower("leetcode")); // Output: 2
        System.out.println(solution.maxPower("abbcccddddeeeeedcba")); // Output: 5
    }
}

