class Solution {
    public int numDecodings(String s) {
        if (s.length() == 0 || s.charAt(0) == '0') {
    return 0;
}

        if (s.length() == 1) {
            return 1;
        }

        int[] dp = new int[s.length() + 1];
        dp[0] = 1;
        dp[1] = (Integer.parseInt(s.charAt(0) +"") > 0 && Integer.parseInt(s.charAt(0)+"") <= 26)
         ? 1 : 0;

        for (int i = 2; i < dp.length; i++) {
            char currentCh = s.charAt(i - 1);
            char prevCh = s.charAt(i - 2);
            int sum = 0;
            int digit = Integer.valueOf(currentCh + "");
            // System.out.println(digit + " " + currentCh);
            if (digit > 0 && digit <= 26) {
                sum = sum + dp[i - 1];
            }

            digit = Integer.valueOf(prevCh + "" +  currentCh + "");
            // System.out.println(digit + " " + prevCh + " " + currentCh);
            if (digit >= 10 && digit <= 26) {
                sum = sum + dp[i - 2];
            }

            dp[i] = sum;
        }

        return dp[s.length()];
    }
}
