package DSA;

public class CRUDinBST {
    static class node {
        int data;
        node left;
        node right;

        node(int data) {
            this.data = data;
        }
    }
    static node insert(node root,int key){
        if(root==null){
            return new node(key);
        }
        if(key<root.data){
             root.left=insert(root.left, key);
        }
        else if(key>root.data){
            root.right=insert(root.right,key);
        }
        return root;
    }
    static void inorder(node root){
        if(root==null){
            return;
        }
        inorder(root.left);
       System.out.print(root.data+" ");
        inorder(root.right);
    }
    static boolean search(node root,int key){
        if(root==null) return false;
        if(key==root.data) return true;
        if(key<root.data) 
            return search(root.left,key);
        else
            return search(root.right,key);
    }
    static node delete(node root,int del){
        if(root==null) return root;
        if(del==root.data){
        root=root.right;
        return root;
        } 
        if(del<root.data) {
        
            
        }
            
        else
            return delete(root.right,del);
        return root;
    }
    public static void main(String[] args) {
        node root=null;
        int[] value={7,6,8,5,4,6,7,2,1,3,8,9,0};
        for(int val:value){
root =insert(root,val);
        }System.out.print("binary search tree inorder traversal:");
inorder(root);
System.out.println("searching a node "+search(root,12));
    }

}
