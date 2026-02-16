import java.util.*;
public class CreateGraph {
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
    public static void main(String[] args) {
        int v = 5;
        //int graph[] = new int[];
        ArrayList<Edge>[] graph = new ArrayList[v];//null -> empty arraylist
        for(int i=0;i<v;i++){//to use this method to form a empty arrayList because null is not empty , empty mean there are array list with no element
            graph[i] = new ArrayList<>();
        }

        //0 -vertex
        graph[0].add(new Edge(0, 1, 5));

        //1 -vertex
        graph[1].add(new Edge(1, 2, 1));
        graph[1].add(new Edge(1, 3, 3));
        graph[1].add(new Edge(1, 0, 5));

        //2 -vertex
        graph[2].add(new Edge(2, 1, 1));
        graph[2].add(new Edge(2, 3, 1));
        graph[2].add(new Edge(2, 4, 2));

        //3 -vertex
        graph[3].add(new Edge(3, 2, 1));
        graph[3].add(new Edge(3, 1, 3));

        //4 -vertex
        graph[4].add(new Edge(4, 2, 2));

        //find 1 padosi
        for(int i=0;i<graph[1].size();i++){
            Edge g = graph[1].get(i);
            System.out.println(g.dest);
        }
    }
}
