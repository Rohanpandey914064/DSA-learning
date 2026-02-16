public class MinDistanceBtNode {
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

    public static Node Lca(Node root, int n1 , int n2 ) {//Approach 2 of T.C O(n)
        if(root == null || root.data == n1 || root.data == n2) {
            return root;
        }

        Node leftlca = Lca(root.left, n1, n2);
        Node rightlca = Lca(root.right, n1, n2);
        
        //if element not present in right ya in left subtree then return the subtree where the elemet present
        if(rightlca == null) {
            return leftlca;
        }
        if(leftlca == null) {
            return rightlca;
        }

        return root;

    }
    public static int Dist(Node root , int n ){
        if(root == null ){
            return -1;
        }
        if(root.data == n){
            return 0;
        }
        int leftDist = Dist(root.left, n);
        int rightDist = Dist(root.right,n);

        if(leftDist == -1 && rightDist == -1) {
            return -1;
        }else if(leftDist == -1){
            return rightDist + 1;
        }else{
            return leftDist + 1;
        }
    }
    public static int minDist(Node root, int n1 , int n2){
        Node lca = Lca(root, n1, n2);
        int dist1 = Dist(lca , n1);
        int dist2 = Dist(lca , n2);

        return dist1 + dist2;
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

        System.out.println(minDist(root, 4, 7));
    }
}
