class Solution {
    int[] parent;
    int[] rank;

    private int find(int x) {
        if (x == parent[x])
            return x;
        return parent[x] = find(parent[x]);
    }

    private void union(int x, int y) {
        int xP = find(x);
        int yP = find(y);

        if (xP == yP)   
            return;
        
        if (rank[xP] > rank[yP]) {
            parent[yP] = xP;
        } else if (rank[yP] > rank[xP])
            parent[xP] = yP;
        else {
            parent[yP] = xP;
            rank[xP]++;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i<n; i++)
            parent[i] = i;
            
        for (var p : pairs) {
            union(p.get(0), p.get(1));
        }

        char[] res = new char[n];
        Map<Integer,List<Integer>> groups = new HashMap<>();
        for (int i = 0; i<n; i++)
            groups.computeIfAbsent(find(i), k -> new ArrayList<>()).add(i);

        for (var idx : groups.values()) {
            char[] c = new char[idx.size()];
            for (int i = 0; i<idx.size(); i++)
                c[i] = s.charAt(idx.get(i));
            Arrays.sort(c);
            for (int i = 0; i<idx.size(); i++)
                res[idx.get(i)] = c[i];
        }
        return new String(res);
    }
}