import java.util.*;

public class BFS {
    static class Edge{
        int src ;
        int dest;
        int wt;

        Edge(int s,int d,int w){
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }
    static void CreateGraph( ArrayList<Edge> graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<>();
        }

        //0 -vertex
        graph[0].add(new Edge(0, 1, 1));
        graph[0].add(new Edge(0, 2, 1));

        //1 -vertex
        graph[1].add(new Edge(1, 0, 1));
        graph[1].add(new Edge(1, 3, 1));

        //2 -vertex
        graph[2].add(new Edge(2, 0, 1));
        graph[2].add(new Edge(2, 4, 1));

        //3 -vertex
        graph[3].add(new Edge(3, 1, 1));
        graph[3].add(new Edge(3, 4, 1));
        graph[3].add(new Edge(3, 5, 1));

        //4 -vertex
        graph[4].add(new Edge(4, 2, 1));
        graph[4].add(new Edge(4, 3, 1));
        graph[4].add(new Edge(4, 5, 1));

        //5 -vertex
        graph[4].add(new Edge(5, 3, 1));
        graph[4].add(new Edge(5, 4, 1));
        graph[4].add(new Edge(5, 6, 1));

        //6 - vertex
        graph[4].add(new Edge(6,5 , 1));
    }
    //this a simple bfs code
    /*public static void BFs(ArrayList<Edge> graph[]){// T.C. O(V + E) ya O(n)
        Queue<Integer> q = new LinkedList<>();
        boolean vis[] = new boolean[graph.length];

        q.add(0);
        while(!q.isEmpty()){
            int curr = q.remove();
            if(!vis[curr] ) {
                System.out.print(curr +" ");
                vis[curr] = true;
                for(int i=0;i<graph[curr].size();i++) {
                    Edge e = graph[curr].get(i);
                    q.add(e.dest);
                }
            }
        }
    }*/

    // if multiple disconnected graphs are present in same graph
    public static void BFS(ArrayList<Edge> graph[]) {
        boolean vis[] = new boolean[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!vis[i]){
                BFsutil(graph, vis);
            }
        }
    }
    
    public static void BFsutil(ArrayList<Edge> graph[], boolean vis[]){// T.C. O(V + E) ya O(n)
        Queue<Integer> q = new LinkedList<>();

        q.add(0);
        while(!q.isEmpty()){
            int curr = q.remove();
            if(!vis[curr] ) {
                System.out.print(curr +" ");
                vis[curr] = true;
                for(int i=0;i<graph[curr].size();i++) {
                    Edge e = graph[curr].get(i);
                    q.add(e.dest);
                }
            }
        }
    }
    public static void main(String[] args) {
        int v = 7;
        ArrayList<Edge> graph[] = new ArrayList[v];
        CreateGraph(graph);

        /*     1 -- 3 
             /      | \
            0       |   5 --6
             \      | /
               2 -- 4    */
        BFS(graph);
    }
}
