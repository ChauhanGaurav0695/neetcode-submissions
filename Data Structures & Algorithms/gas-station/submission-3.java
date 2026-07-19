class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        
        int t =0;
        for(int i =0;i<gas.length;i++){
            t += gas[i];
            t -= cost[i];
        }
        if(t < 0){
            return -1;
        }

      int n = gas.length;
      int total = 0;
      int res = 0;

      for(int i = 0; i <n;i++){
        
        total += gas[i];
        total -= cost[i];

        if(total < 0){
            total = 0;
            res = i +1;
        }

      }
      return res;
    }
}
