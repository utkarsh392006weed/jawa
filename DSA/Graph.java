import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

class Graph {
    public static void addElement(ArrayList<ArrayList<Integer>> adj , int u , int v){
        adj.get(u).add(v);
        // adj.get(v).add(u);
    }
    static int disconnected_components = 0;
    public static void BFS_Dis(ArrayList<ArrayList<Integer>> adj, int s, boolean[] visited) {
        visited[s] = true;
        Queue<Integer> q = new LinkedList<>();
        q.add(s);
        while(!q.isEmpty()){
            int u = q.poll();
            System.out.print(u+" ");
            for(int v : adj.get(u)){
                if(visited[v] == false){
                    visited[v] = true;
                    q.add(v);
                }
            }
        }
    }

    public static void BFS(ArrayList<ArrayList<Integer>> adj, int vertex){
        boolean[] visited = new boolean[vertex+1];
        for(int i = 0 ; i< vertex ; i++){
            if(visited[i] == false){
                disconnected_components++ ;
                BFS_Dis(adj, i, visited);
            }
        }
    }

    public static void DFS_Rec(ArrayList<ArrayList<Integer>> adj, int s, boolean[] visited){
        visited[s] = true;
        System.out.print(s+" ");
        for(int v : adj.get(s)){
            if(visited[v] == false){
                DFS_Rec(adj, v, visited);
            }
        }
    }
     
    public static void DFS(ArrayList<ArrayList<Integer>> adj, int vertex, int s){
        boolean[] visited = new boolean[vertex+1];
        DFS_Rec(adj, s, visited);
    }

    public static void shortestPath(ArrayList<ArrayList<Integer>> adj, int vertex, int s){
        int[] dist = new int[vertex];
        boolean[] visited = new boolean[vertex];
        dist[s] = 0;
        Queue<Integer> q = new LinkedList<>();
        visited[s] = true;
        q.add(s);
        while(!q.isEmpty()){
            int u = q.poll();
            for(int v : adj.get(u)){
                if(visited[v] == false){
                    dist[v] = dist[u]+1;
                    visited[v] = true;
                    q.add(v);
                }
            }
        }
        for(int i : dist){
            System.out.print(i+" ");
        }
    }

    public static boolean DFS_Cycle_Detection(ArrayList<ArrayList<Integer>> adj, int s,boolean [] visited , int parent){
        visited[s] = true;
        for(int u : adj.get(s)) {
            if(visited[u] == false){
                if(DFS_Cycle_Detection(adj, u, visited, s)) {
                    return true;
                }
            }
            else if(u != parent){
                return true;
            }
        }
        return false;
    }

    public static boolean cycle_detection(ArrayList<ArrayList<Integer>> adj, int vertex){
        boolean[] visited = new boolean[vertex+1];
        for(int i=0; i<vertex ; i++) {
            if(visited[i] == false) {
                if(DFS_Cycle_Detection(adj, i , visited, -1)){
                    return true;
                }
            }
        }
        return false;
    }

    public static void toposort(ArrayList<ArrayList<Integer>> adj, int s, boolean[] visited, ArrayList<Integer> stk){
        visited[s] = true;
        for(int u : adj.get(s)){
            if(!visited[u]){
                toposort(adj, u, visited, stk);
            }
        }
        stk.add(0,s);
    }
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        int vertex = 7;
        for(int i=0 ; i<vertex ; i++){
            adj.add(new ArrayList<>());
        }

        addElement(adj,0,1);
        addElement(adj,0,2);
        addElement(adj,1,4);
        addElement(adj,1,5);
        addElement(adj,2,4);
        addElement(adj,3,4);
        addElement(adj,5,6);
        
        // System.out.print("BFS Traversal : ");
        // BFS(adj, vertex);
        // System.out.print("\nDisconnected Components : " + disconnected_components);
        // System.out.print("\nDFS Traversal : ");
        // DFS(adj, vertex, 0);
        // System.out.print("\nShortest Path : ");
        // shortestPath(adj, vertex, 0);
        // System.out.print("\nDetect Cycle : "+cycle_detection(adj, vertex));

        ArrayList<Integer> stk = new ArrayList<>();
        boolean[] visited = new boolean[vertex];
        for(int i=0; i<vertex; i++){
            if(!visited[i]){
                toposort(adj, i, visited, stk);
            }
        }  
        System.out.println(stk);
    }
}