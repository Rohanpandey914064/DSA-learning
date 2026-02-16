import java.util.*;
public class CycleDetectionInUndirectedGraph {
    static class Edge{
        int src ;
        int dest;

        Edge(int s,int d){
            this.src = s;
            this.dest = d;
        }
    }
    static void CreateGraph( ArrayList<Edge> graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<>();
        }

        //0 -vertex
        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));

        //1 -vertex
        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 3));

        //2 -vertex
        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 4));

        //3 -vertex
        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 4));
        graph[3].add(new Edge(3, 5));

        //4 -vertex
        graph[4].add(new Edge(4, 2));
        graph[4].add(new Edge(4, 3));
        graph[4].add(new Edge(4, 5));

        //5 -vertex
        graph[4].add(new Edge(5, 3));
        graph[4].add(new Edge(5, 4));
        graph[4].add(new Edge(5, 6));

        //6 - vertex
        graph[4].add(new Edge(6,5));
    }
    //To detect a cycle in graph
    //1st - using dfs
    public static boolean CycleDetection(ArrayList<Edge> graph[]) {
        boolean vis[] = new boolean[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!vis[i]){
                if(DetectCycleUtil(graph, i, vis,-1)){
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean DetectCycleUtil(ArrayList<Edge> graph[], int curr,boolean vis[], int pre){// T.C. O(V + E) ya O(n)
        vis[curr] = true;

        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);
            //case 3rd 
            if(!vis[e.dest]) {
                if(DetectCycleUtil(graph, e.dest, vis, curr)){
                    return true;
                }
            }
            //case 2nd ->vis = true , pre not same
            else if(vis[curr] && e.dest != pre){
                return true;
            }
            //case 1st -> not do any thing continue
        }
        return false;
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
        System.out.println(CycleDetection(graph));
    }
}
