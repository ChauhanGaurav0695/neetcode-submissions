class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        HashMap<Integer,Integer> map = new HashMap<>();

        for(Integer num : nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

       PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            int[] arr = new int[2];
            arr[0] = entry.getKey();
            arr[1] = entry.getValue();

            if(pq.size() < k){
                pq.add(arr);
                System.out.println(pq.size());
            }else{
                if(pq.peek()[1] < arr[1]){
                    pq.remove();
                    pq.add(arr);
                }
            }
        }
        System.out.println(pq.size());
        int[] arr = new int[k];
        int i = 0;
        while(pq.size() > 0){
            int[] p = pq.remove();
            System.out.println(p);
            arr[i] = p[0];
            i++;
        }
        return arr;
    }
}
