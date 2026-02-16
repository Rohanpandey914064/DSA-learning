public class DiameterOfTree {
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
    public static int height(Node root) {
        if(root == null) {
            return 0;
        }
        int lh = height(root.left);
        int rh = height(root.right);

        return Math.max(lh,rh)+1;
    }

    public static int Diameter2(Node root) {//Approach 1 to find diameter T.C. O(n^2)
        if(root == null ) {
            return 0;
        }

        int ldiam = Diameter2(root.left);
        int rdiam = Diameter2(root.right);
        int lh = height(root.left);
        int rh = height(root.right);
        int selfdiam = lh + rh + 1;
        return Math.max(selfdiam,Math.max(ldiam,rdiam));
    }
    static class Info{
        int dia;
        int ht;

    Info(int dia,int ht){
            this.dia = dia;
            this.ht = ht;
        }
    }

    public static Info Diameter(Node root) {
        if(root == null ) {
            return new Info(0, 0);
        }
        Info leftInfo = Diameter(root.left);
        Info rightInfo = Diameter(root.right);

        int diam = Math.max(Math.max(leftInfo.dia, rightInfo.dia), leftInfo.ht + rightInfo.ht + 1 );
        int ht = Math.max(leftInfo.ht,rightInfo.ht)+1;
        return new Info(diam, ht);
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

        System.out.println("Max diameter is " + Diameter(root).dia);
    }
}
