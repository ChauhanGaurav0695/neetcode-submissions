class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {

      int n = gas.length;

      for(int i = 0; i <n;i++){
        // can i start from here? 
        if(gas[i] >= cost[i]){
            // yes, potential ans.
            int tg =0;
            int s = i;
            while(true){
                tg += gas[s];
                tg -= cost[s];
                if(tg < 0){
                    break;
                }    
                s++; 
                s = s%n;
                if(s == i){
                    return s;
                }
            }
        }
      }
    return -1;
    }
}
