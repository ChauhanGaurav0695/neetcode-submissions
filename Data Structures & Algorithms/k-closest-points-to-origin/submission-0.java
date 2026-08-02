class Solution {

    static class Pair{
        double val;
        int[] coor;
    }

    public int[][] kClosest(int[][] points, int k) {
        
        PriorityQueue<Pair> pq = new PriorityQueue<>(Comparator.comparingDouble(p -> p.val));


        for(int i = 0; i< points.length; i++){
            int[] p = points[i];
            double x = Math.pow((p[0] - 0),2);
            double y = Math.pow((p[1] - 0),2);
            double cal = Math.sqrt(x + y);
            
            Pair pair = new Pair();
            pair.val = cal;
            pair.coor = new int[]{p[0],p[1]};
            pq.add(pair);
        }

        int[][] ans = new int[k][2];
        int i = 0;
        while(k > 0){
            Pair p = pq.remove();
            int[] coor = p.coor;
            ans[i][0] = coor[0];
            ans[i][1] = coor[1];
            i++;
            k--;
        }
        return ans;
    }
}
