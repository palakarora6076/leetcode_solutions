import java.util.Stack;

class Solution {
    public String removeKdigits(String num, int k) {
        int count = 0;
        int ind = 0;
        Stack<Character> st = new Stack<>();
        StringBuilder s = new StringBuilder();
        while (ind < num.length()) {
            while (count < k && !st.empty() && st.peek() > num.charAt(ind)) {
                st.pop();
                count++;
            }
            st.push(num.charAt(ind));
            ind++;
        }

        while (count < k && !st.empty()) {
            st.pop();
            count++;
        }

        while (!st.empty()) {
            s.append(st.pop());
        }

        s.reverse();

        // Step 4: Skip leading zeros
        int i = 0;

        while (i < s.length() && s.charAt(i) == '0') {
            i++;
        }

        // Step 5: Handle empty result
        if (i == s.length()) {
            return "0";
        }

        return s.substring(i);
    }
}
