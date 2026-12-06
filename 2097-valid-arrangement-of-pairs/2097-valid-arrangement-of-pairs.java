class Solution {
    void dfs(int node, HashMap<Integer, List<Integer>> map,
         List<Integer> result) {

    while (map.containsKey(node) && !map.get(node).isEmpty()) {
        int next = map.get(node).remove(map.get(node).size() - 1);
        dfs(next, map, result);
    }

    result.add(node);
}

    public int[][] validArrangement(int[][] pairs) {
        HashMap<Integer, List<Integer>> map = new HashMap<>();
        HashMap<Integer, Integer> indegree = new HashMap<>();
        HashMap<Integer, Integer> outdegree = new HashMap<>();

        // Build adjacency list
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            map.putIfAbsent(u, new ArrayList<>());
            map.get(u).add(v);

            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);
            indegree.put(v, indegree.getOrDefault(v, 0) + 1);
        }
        // Find starting node
        int start = pairs[0][0];
        for (int node : outdegree.keySet()) {
            if (outdegree.get(node) - indegree.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }
        // DFS
         List<Integer> result = new ArrayList<>();
        dfs(start, map, result);
        // Reverse
        Collections.reverse(result);
        int[][] ans = new int[result.size() - 1][2];

        for (int i = 0; i < result.size() - 1; i++) {
        ans[i][0] = result.get(i);
        ans[i][1] = result.get(i + 1);
    }
    return ans;
    }
}