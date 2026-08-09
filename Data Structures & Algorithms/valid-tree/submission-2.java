class Solution {
    public boolean validTree(int n, int[][] edges) {

        HashMap<Integer, List<Integer>> graph = new HashMap<>();

        for (int[] edge : edges) {
            int src = edge[0];
            int dest = edge[1];

            graph.computeIfAbsent(src, k -> new ArrayList<>()).add(dest);
            graph.computeIfAbsent(dest, k -> new ArrayList<>()).add(src);
        }

        HashSet<Integer> set = new HashSet<>();

        if (!dfs(graph, set, 0, null)) {
            return false;
        }

        return set.size() == n;
    }

    public boolean dfs(
        HashMap<Integer, List<Integer>> graph,
        HashSet<Integer> set,
        int node,
        Integer parent
    ) {

        if (set.contains(node)) {
            return false;
        }

        set.add(node);

        List<Integer> neighs =
            graph.getOrDefault(node, Collections.emptyList());

        for (Integer neigh : neighs) {

            if (neigh.equals(parent)) {
                continue;
            }

            if (!dfs(graph, set, neigh, node)) {
                return false;
            }
        }

        return true;
    }
}