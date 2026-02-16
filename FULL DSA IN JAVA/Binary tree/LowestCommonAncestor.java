import java.util.ArrayList;

public class LowestCommonAncestor {
    static class Node{
        int data;
        Node left;
        Node right;
        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static boolean getPath(Node root , int n, ArrayList<Node> path){
        if(root == null) {
            return false ;
        }
        path.add(root);

        if(root.data == n){
            return true;
        }

        //fing element in left and right child 
        boolean foundleft = getPath(root.left, n, path);
        boolean foundright = getPath(root.right, n, path);
        if(foundleft || foundright) {
            return true;
        }
        
        path.remove(path.size()-1);
        return false;

    }
    public static int Lca(Node root, int n1 , int n2 ) {// Approach 1 of T.C O(n)
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        getPath(root, n1, path1);
        getPath(root, n2, path2);

        //last commen ancestor
        int i = 0;
        for(;i<path1.size()&&i<path2.size();i++) {
            if(path1.get(i) != path2.get(i)) {
                break;
            }
        }
        Node lca = path1.get(i-1);
        return lca.data;
    }

    public static Node Lca2(Node root, int n1 , int n2 ) {//Approach 2 of T.C O(n)
        if(root == null || root.data == n1 || root.data == n2) {
            return root;
        }

        Node leftlca = Lca2(root.left, n1, n2);
        Node rightlca = Lca2(root.right, n1, n2);
        
        //if element not present in right ya in left subtree then return the subtree where the elemet present
        if(rightlca == null) {
            return leftlca;
        }
        if(leftlca == null) {
            return rightlca;
        }

        return root;

    }
    public static void main(String[] args) {
        /*
               1
              / \
             2   3
            / \ / \
           4  5 6  7
         */
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        System.out.println(Lca2(root, 4, 5).data);
    }
}
