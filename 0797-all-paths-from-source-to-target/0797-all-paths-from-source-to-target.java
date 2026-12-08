class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        temp.add(0);
        dfs(0,temp,graph,graph.length-1,ans);
        return ans;
    }
    private void dfs(int src,List<Integer> temp,int[][] graph,int dest,
    List<List<Integer>> ans){
        if(src==dest){
            ans.add(new ArrayList(temp));
            return;
        }
        for(int i=0;i<graph[src].length;i++){
            temp.add(graph[src][i]);
            dfs(graph[src][i],temp,graph,dest,ans);
            temp.remove(temp.size()-1);
        }
    }
}