import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }
        int totalGroups = m;
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[totalGroups];
        for (int i = 0; i < n; i++)
            itemGraph[i] = new ArrayList<>();
        for (int i = 0; i < totalGroups; i++)
            groupGraph[i] = new ArrayList<>();
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[totalGroups];
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                itemGraph[prev].add(i);
                itemIndegree[i]++;
                if (group[prev] != group[i]) {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }
        List<Integer> itemOrder =
            topologicalSort(itemGraph, itemIndegree);
        List<Integer> groupOrder =
            topologicalSort(groupGraph, groupIndegree);
        if (itemOrder.size() != n ||
            groupOrder.size() != totalGroups) {
            return new int[0];
        }
        List<Integer>[] groupedItems = new ArrayList[totalGroups];
        for (int i = 0; i < totalGroups; i++)
            groupedItems[i] = new ArrayList<>();
        for (int item : itemOrder) {
            groupedItems[group[item]].add(item);
        }
        int[] result = new int[n];
        int index = 0;
        for (int g : groupOrder) {
            for (int item : groupedItems[g]) {
                result[index++] = item;
            }
        }
        return result;
    }
    private List<Integer> topologicalSort(
        List<Integer>[] graph, int[] indegree) {
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0)
                queue.offer(i);
        }
        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int neighbor : graph[node]) {
                indegree[neighbor]--;
                if (indegree[neighbor] == 0)
                    queue.offer(neighbor);
            }
        }
        return order;
    }
}