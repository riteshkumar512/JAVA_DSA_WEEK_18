package Lecture_28;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class BinaryTree {
    class Node{
        int val;
        Node left;
        Node right;

        public Node(int val){
            this.val=val;
        }
    }
    private Node root;
    Scanner sc=new Scanner(System.in);

    public BinaryTree(){
        root=CreateTree();
    }

    private Node CreateTree() {
        int x=sc.nextInt();
        Node nn=new Node(x);

        boolean hlc=sc.nextBoolean();
        if (hlc){
            nn.left=CreateTree();
        }
        boolean hrc=sc.nextBoolean();
        if (hrc){
            nn.right=CreateTree();
        }

        return nn;
    }

    public void display(){
        display(root);
    }

    private void display(Node node){
        //Base-Case
        if (node==null){
            return;
        }

        String s= "<--"+node.val+"-->" ;
        if (node.left !=null){
            s=node.left.val+s;
        }else {
            s="."+s;
        }
        if (node.right !=null){
            s=s+node.right.val;
        }else {
            s=s+".";
        }
        System.out.println(s);
        display(node.left);
        display(node.right);
    }
    public int max(){
        return max(root);
    }
    private int max(Node nn){
        if (nn==null){
            return Integer.MIN_VALUE;
        }
        int val=nn.val;
        int left_max=max(nn.left);
        int right_max=max(nn.right);
        return Math.max(val,Math.max(left_max,right_max));
    }
    public boolean find(int val){
        return find(root,val);
    }
    private boolean find(Node nn,int val){
        if (nn==null){
            return false;
        }
        if(nn.val==val){
            return true;
        }
        boolean left=find(nn.left,val);
        boolean right=find(nn.right,val);
        return left || right;
    }
    public int height(){
        return height(root);
    }
    private int height(Node node){
        if (node==null){
            return -1;
        }
        int lh=height(node.left);
        int rh=height(node.right);
        return Math.max(lh,rh)+1;

    }
//    X----------------------------Transversal--------------------------------------------X
//    X-----PreOrder-----------X
    public void PreOrder(){
        Preorder(root);
        System.out.println();
    }

    private void Preorder(Node node) {
        if (node==null){
            return;
        }
        System.out.print(node.val+" ");
        Preorder(node.left);
        Preorder(node.right);
    }
    //    X-----InOrder-----------X
    public void Inorder(){
        InOrder(root);
        System.out.println();
    }

    private void InOrder(Node node){
        if (node==null){
            return;
        }
        Preorder(node.left);
        System.out.print(node.val+" ");
        Preorder(node.right);
    }
    //X--------PostOrder-----------X
    public void Postorder(){
        Postorder(root);
        System.out.println();
    }

    private void Postorder(Node node) {
        if (node==null){
            return;
        }
        Preorder(node.left);
        Preorder(node.right);
        System.out.print(node.val+" ");
    }
    //X----------LevelOrder-----------X
    public void LevelOrder(){
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()){
            Node rn=q.poll();
            System.out.print(rn.val+" ");
            if (rn.left != null){
                q.add(rn.left);
            }
            if (rn.right != null){
                q.add(rn.right);
            }
        }
        System.out.println();
    }
}
