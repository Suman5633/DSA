class Solution {
    List<Integer> path = new ArrayList<>();
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();
        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];
            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);
            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }
        int start = pairs[0][0];
        for (int node : out.keySet()) {
            if (out.getOrDefault(node, 0) - in.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }
        dfs(start, graph);
        Collections.reverse(path);
        int[][] ans = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }
        return ans;
    }
    private void dfs(int node, Map<Integer, Deque<Integer>> graph) {
        Deque<Integer> neighbors = graph.get(node);
        while (neighbors != null && !neighbors.isEmpty()) {
            int next = neighbors.pollFirst();
            dfs(next, graph);
        }
        path.add(node);
    }
}