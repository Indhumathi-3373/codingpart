package DSA;

class binarytree {
    static class node {
        int data;
        node right, left;

        node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    public void inorder(node root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.println(root.data + " ");
        inorder(root.right);
    }// 4 2 5 1 3 6

    public void preorder(node root) {
        if (root == null) {
            return;
        }
        System.out.println(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }// 1 2 3 4 5 3 6

    public void postorder(node root) {
        if (root == null) {
            return;
        }

        postorder(root.left);
        postorder(root.right);
        System.out.println(root.data + "");
    }// 4 5 2 6 3 1
    //Height=1+max(leftHeight,rightHeight)

    static int height(node root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(height(root.left), height(root.right));
    }

    static int countnode(node root) {
        if (root == null) {
            return 0;
        }
        return 1 + countnode(root.left) + countnode(root.right);
    }//Diameter=rightHeight+leftHeight+1
static int diameter(node root){
    if(root==null){
        return 0;
    }
    int lh=height(root.left);
    int rh=height(root.right);

    int ld=diameter(root.left);
    int rd=diameter(root.right);return Math.max(lh+rh+1,Math.max(ld, rd));

}
    public static void main(String args[]) {
        node root = new node(1);
        root.left = new node(2);
        root.right = new node(3);
        root.left.left = new node(4);
        root.left.right = new node(5);
        root.right.right = new node(6);

    }

}
