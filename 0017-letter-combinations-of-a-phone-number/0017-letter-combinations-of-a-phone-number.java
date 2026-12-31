import java.util.*;

class Solution {

    public void combinations(String digits, int i, int n,
            String[] map, StringBuilder temp,
            List<String> ans) {

        // Base case
        if (i >= n) {
            ans.add(temp.toString());
            return;
        }
        int num = digits.charAt(i) - '0';
        String alphabet = map[num];
        int size = alphabet.length();
        for (int j = 0; j < size; j++) {
            temp.append(alphabet.charAt(j));
            combinations(digits, i + 1, n, map, temp, ans);
            temp.deleteCharAt(temp.length() - 1);
        }
    }

    public List<String> letterCombinations(String digits) {
        int n = digits.length();
        String[] map = { "", "", "abc", "def", "ghi","jkl", "mno", "pqrs", "tuv", "wxyz" };
        List<String> ans = new ArrayList<>();
        if (n == 0) {
            return ans;
        }
        StringBuilder temp = new StringBuilder();
        combinations(digits, 0, n, map, temp, ans);
        return ans;
    }
}