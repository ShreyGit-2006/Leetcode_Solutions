class Solution {
    public boolean p(String s, int l, int r) {
        while(l < r) {
            if(s.charAt(l) != s.charAt(r)) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }

    public String longestPalindrome(String s) {
        int n = s.length();
        String res = "";
        int ma = 0;

        for(int i = 0; i < n; i++) {
            for(int j = i; j < n; j++) {
                if(p(s, i, j)) {
                    int len = j-i+1;

                    if(len > ma) {
                        ma = len;
                        res = s.substring(i, j+1);
                    }
                }
            }
        }

        return res;
    }
}