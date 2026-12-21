class Solution {
    public boolean validPath(int n, int[][] edges, int source, int dest) {
        int[] p = new int[n];
        for(int i = 0; i < n; i++) p[i] = i;
        for(int[] e : edges){
            int a = root(p, e[0]);
            int b = root(p, e[1]);
            p[a] = b;
        }
        return root(p, source) == root(p, dest);
    }
    public int root(int[] p, int node){
        while(node != p[node]){
            p[node] = p[p[node]];
            node = p[node];
        }
        return node;
    }
}