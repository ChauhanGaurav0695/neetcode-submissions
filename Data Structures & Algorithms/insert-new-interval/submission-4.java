class Solution {
      public int[][] insert(int[][] intervals, int[] newInterval) {
        if(intervals.length == 0){
            return new int[][]{
                {newInterval[0],newInterval[1]}
            };
        }

            int[][] in = new int[intervals.length + 1][2];

            int idx = in.length - 1;

            for (int i = intervals.length - 1; i >= 0; i--) {
                if (newInterval != null &&
                        newInterval[0] >= intervals[i][0]) {
                    in[idx] = newInterval;
                    idx--;
                    newInterval = null;
                }
                in[idx] = intervals[i];
                idx--;
            }

            if (newInterval != null) {
    in[idx] = newInterval;
}

            Stack<int[]> st = new Stack<>();
            st.add(in[0]);
            for (int i = 1; i < in.length; i++) {
                if (st.peek()[1] >= in[i][0]) {
                    // merge
                    int[] s = st.pop();
                    int[] a = new int[2];
                    a[0] = Math.min(s[0], in[i][0]);
                    a[1] = Math.max(s[1], in[i][1]);
                    st.push(a);
                } else {
                    st.push(in[i]);
                }
            }

            int[][] ans = new int[st.size()][];

            for (int i = ans.length - 1; i >= 0; i--) {
                ans[i] = st.pop();
            }

            return ans;
        }

}
