class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        HashMap<Integer,List<Integer>> graph = new HashMap<>();

        int[] outdegree = new int[numCourses];

        // graph and outdegree
        for(int i=0;i<prerequisites.length;i++){
            int src = prerequisites[i][0];
            int dest = prerequisites[i][1];
            
            outdegree[prerequisites[i][0]]++;
            graph.computeIfAbsent(dest, k -> new ArrayList<>()).add(src);
        }

        Queue<Integer> queue = new LinkedList<>();
        for(int i=0;i<outdegree.length;i++){
            if(outdegree[i]==0){
                queue.add(i);
            }
        }

        int[] output = new int[numCourses];
        int idx=0;
        while(queue.size() > 0){
            
            int node = queue.remove();
            output[idx] = node;
            idx++;

            List<Integer> dependents = graph.getOrDefault(node, new ArrayList<>());

            for(int i=0; i<dependents.size(); i++){
                outdegree[dependents.get(i)]--;

                if(outdegree[dependents.get(i)] == 0){
                    queue.add(dependents.get(i));
                }
            }
        }

        if (idx != numCourses) {
            return new int[]{};
        }
    return output;
    }
}
