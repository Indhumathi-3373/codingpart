 package DSA;
import java.util.*;
public class DFS {
    static void dfs(int node,boolean[] visited,ArrayList<ArrayList<Integer>>graph){
        visited[node]=true;
        System.out.println(node+" ");
        for(int neigh:graph.get(node)){
            if(!visited[neigh])
                dfs(neigh,visited,graph);
        }
    }
    public static void main(String[] args) {
        int v=5;
        ArrayList<ArrayList<Integer>>graph=new ArrayList<>();
        for(int i=0;i<v;i++)
        graph.add(new ArrayList<>());
        graph.get(0).add(2);
        graph.get(0).add(1);
        graph.get(0).add(4);
        graph.get(0).add(3);
        graph.get(1).add(3);
        graph.get(2).add(3);
        dfs(0,new boolean[v],graph);
    }
}
