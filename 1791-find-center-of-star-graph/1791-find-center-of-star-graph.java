class Solution {
    public int findCenter(int[][] edges) {
        int e = edges.length;
        
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i <= e+1; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < e; i++) {
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
        }

        int ans = 0;
        for (int i = 1; i <= e + 1; i++) {
            if (adj.get(i).size() == e) {
                ans = i;
            }
        }
        return ans;
    }
}