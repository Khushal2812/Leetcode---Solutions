class Solution {
   int find(int x, int[] parent) {
    if (parent[x] != x) {
        parent[x] = find(parent[x], parent);
    }
    return parent[x];
}
    void union(int a,int b,int[] parent){
        int rootA = find(a,parent);
        int rootB = find(b,parent);
        if(rootA!=rootB){
            parent[rootB] = rootA;
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
         int n = s.length();
        int[] parent = new int[n];

        // Initialize parent array
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Connect indices
        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            union(a, b, parent);
        }

        // Store characters according to their groups
        HashMap<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i, parent);

            map.putIfAbsent(root, new PriorityQueue<>());
            map.get(root).offer(s.charAt(i));
        }

        // Build the smallest string
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i, parent);
            sb.append(map.get(root).poll());
        }

        return sb.toString();
    }
}