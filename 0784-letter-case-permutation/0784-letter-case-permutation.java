class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> ans = new ArrayList<>();
        letter(ans, s, "", 0);
        return ans;
    }

    public void letter(List<String> ans, String s, String temp, int i) {
        if (i == s.length()) {
            if (!(ans.contains(temp)))
                ans.add(temp);
            return;
        }

        if (s.charAt(i) >= '0' && s.charAt(i) < '9')
            letter(ans, s, temp + s.charAt(i), i + 1);
        else
            letter(ans, s, temp + Character.toLowerCase(s.charAt(i)), i + 1);
        if (s.charAt(i) >= '0' && s.charAt(i) < '9')
            letter(ans, s, temp + s.charAt(i), i + 1);
        else
            letter(ans, s, temp + Character.toUpperCase(s.charAt(i)), i + 1);
    }

}