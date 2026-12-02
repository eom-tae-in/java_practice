package category.leetcode._2026.december;

import java.util.*;

public class December2nd {

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        int[] parent = new int[n];
        int[] size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for (List<Integer> pair : pairs) {
            int a = find(parent, pair.get(0));
            int b = find(parent, pair.get(1));

            if (a == b) {
                continue;
            }

            if (size[a] < size[b]) {
                int temp = a;
                a = b;
                b = temp;
            }

            parent[b] = a;
            size[a] += size[b];
        }

        Map<Integer, Deque<Integer>> positions = new HashMap<>();
        int[] group = new int[n];

        for (int i = 0; i < n; i++) {
            group[i] = find(parent, i);
            positions.computeIfAbsent(group[i], key -> new ArrayDeque<>()).addLast(i);
        }

        char[] answer = new char[n];

        for (char c = 'a'; c <= 'z'; c++) {
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == c) {
                    int target = positions.get(group[i]).removeFirst();
                    answer[target] = c;
                }
            }
        }

        return new String(answer);
    }

    private int find(int[] parent, int x) {
        while (x != parent[x]) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }

        return x;
    }
}
