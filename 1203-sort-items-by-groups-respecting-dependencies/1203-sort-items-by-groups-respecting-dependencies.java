class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;
                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }
        List<Integer> sortedItems = topoSort(itemGraph, itemIndegree, n);
        List<Integer> sortedGroups = topoSort(groupGraph, groupIndegree, m);
        if (sortedItems.size() != n || sortedGroups.size() != m) {
            return new int[0];
        }
        List<List<Integer>> groupItems = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            groupItems.add(new ArrayList<>());
        }
        for (int item : sortedItems) {
            groupItems.get(group[item]).add(item);
        }
        int[] result = new int[n];
        int index = 0;
        for (int g : sortedGroups) {
            for (int item : groupItems.get(g)) {
                result[index++] = item;
            }
        }
        return result;
    }
    private List<Integer> topoSort(
        List<List<Integer>> graph, int[] indegree, int size) {
            Queue<Integer> queue = new LinkedList<>();
            List<Integer> result = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                if (indegree[i] == 0) {
                    queue.offer(i);
                }
            }
            while (!queue.isEmpty()) {
                int node = queue.poll();
                result.add(node);
                for (int neighbor : graph.get(node)) {
                    indegree[neighbor]--;
                    if (indegree[neighbor] == 0) {
                        queue.offer(neighbor);
                    }
                }
            }
            return result;
        }
}