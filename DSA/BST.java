// package DSA;

// /* Type Your Code */
// import java.util.*;
// class Node{
//     int data;
//     Node left,right;
//   Node(int item){
//     data=item;
//     left=right=null;
//   }
// }
// public class BST{
//     Node insert(Node root,int data){
//         if(root==null) 
//             return new Node(data);
//         if(data<root.data) {
//             if(root.left==null){
//                 root.left=new Node(data);
//             }else{
//                 insert(root.left,data);
//             }
//         }
//         else if(data>root.data) {
//              if(root.right==null){
//                 root.right=new Node(data);
//             }else{
//                 insert(root.right,data);
//             }
//         }
            
//         return root;
//     }
//     int height(Node root){
//         if(root==null){
//             return 0;
//         }
//         else{
//             int leftheight=height(root.left);
//             int rightheight=height(root.right);
//             return Math.max(leftheight,rightheight)+1;
//         }
//     }
//     public static void main(String args[]){
       
//         binarytree tree=new binarytree();
//         Node root=null;
//          Scanner sc=new Scanner(System.in);
        
//         while(true){
//             int data=sc.nextInt();
//             if(data<1){
//                 break;
//             }
//             if(root==null){
//                 root=new Node(data);
//             }else{
//                 tree.insert(root,data);
//             }
//         }
//         System.out.println(tree.height(root));
//     }
// }
