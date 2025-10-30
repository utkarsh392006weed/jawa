
import java.util.ArrayList;

public class Graph {
    public static void addEdge(ArrayList<ArrayList<Integer>> adj,int u, int v) {
        adj.get(u).add(v);
    }

    public static boolean DFS(ArrayList<ArrayList<Integer>> adj, int s,boolean[] visited, boolean[] pathvisited){
        visited[s] = true;
        pathvisited[s] = true;        
        for(int u : adj.get(s)){
            if(!visited[u]){
                if(DFS(adj,u,visited, pathvisited)){
                    return true;
                }
            }
            else if(pathvisited[u]){
                return true;
            }
        }
        pathvisited[s] = false;
        return false;
    }

    public static boolean checkCycle(ArrayList<ArrayList<Integer>> adj, int vertex){
        boolean visited[] = new boolean[vertex];
        boolean pathvisited[] = new boolean[vertex];
        for(int i=0; i<vertex; i++){
            if(!visited[i]){
                if(DFS(adj,i,visited,pathvisited)) return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int vertex = 7;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0; i<vertex; i++) {
            adj.add(new ArrayList<>());
        }

        addEdge(adj,0,1);
        addEdge(adj,1,2);
        addEdge(adj,1,3);
        addEdge(adj,3,4);
        addEdge(adj,4,0);
        addEdge(adj,3,5);
        addEdge(adj,5,6);
        addEdge(adj,6,3);

        System.out.println(checkCycle(adj,vertex));
    }
}