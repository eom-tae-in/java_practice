package category.leetcode._2026.november;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class November29th {

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        int[] size = new int[n];
        List<Set<Integer>> blocked = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
            blocked.add(new LinkedHashSet<>());
        }

        for (int[] restriction : restrictions) {
            int a = restriction[0];
            int b = restriction[1];
            blocked.get(a).add(b);
            blocked.get(b).add(a);
        }

        boolean[] answer = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int a = find(parent, requests[i][0]);
            int b = find(parent, requests[i][1]);

            if (a == b) {
                answer[i] = true;
                continue;
            }

            if (blocked.get(a).contains(b)) {
                continue;
            }

            if (size[a] < size[b]) {
                int temp = a;
                a = b;
                b = temp;
            }

            for (int other : blocked.get(b)) {
                Set<Integer> neighbors = blocked.get(other);
                neighbors.remove(b);
                neighbors.add(a);
                blocked.get(a).add(other);
            }

            blocked.set(b, null);
            parent[b] = a;
            size[a] += size[b];
            answer[i] = true;
        }

        return answer;
    }

    private int find(int[] parent, int x) {
        while (x != parent[x]) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }

        return x;
    }
}
