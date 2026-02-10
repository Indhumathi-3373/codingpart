  package DSA;
import java.util.*;
public class BFS {
    static void bfs(int start,ArrayList<ArrayList<Integer>>graph,int v){
boolean[] visited=new boolean[v];
Queue<Integer> q=new LinkedList<>();
visited[start]=true;
q.add(start);
while(!q.isEmpty()){
    int node=q.poll();
    System.out.print(node+" ");
    for(int neigh:graph.get(node)){
        if(!visited[neigh]){
            visited[neigh]=true;
            q.add(neigh);
        }
    }
}
}
public static void main(String[] args) {
    int v=5;
    ArrayList<ArrayList<Integer>> bfs=new ArrayList<>();
    for(int i=0;i<v;i++)
    bfs.add(new ArrayList<>());
   bfs.get(0).add(2);
        bfs.get(0).add(1);
        bfs.get(0).add(4);
        bfs.get(0).add(3);
        bfs.get(1).add(3);
        bfs.get(2).add(3);
    // for(int i=0;i<v;i++){
    //     System.out.println(i+" ->"+bfs.get(i));
    // }
    bfs(0,bfs,v);
    }
}

