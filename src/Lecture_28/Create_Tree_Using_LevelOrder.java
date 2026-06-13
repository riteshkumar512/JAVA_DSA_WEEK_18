package Lecture_28;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Create_Tree_Using_LevelOrder {
    class Node{
        int val;
        Node left;
        Node right;

        public Node(int val){
            this.val=val;
        }
    }
    private Node root;

    public  Create_Tree_Using_LevelOrder(){
        Create_Tree();
    }
    private void Create_Tree(){
        Scanner sc=new Scanner(System.in);
        int val= sc.nextInt();
        Node node=new Node(val);
        root=node;
        Queue<Node> q=new LinkedList<>();
        q.add(node);
        while (!q.isEmpty()){
            Node n=q.poll();
            int c1=sc.nextInt();
            int c2= sc.nextInt();
            if (c1 !=-1){
                Node nn=new Node(c1);
                n.left=nn;
                q.add(nn);
            }
            if (c2 !=-1){
                Node nn=new Node(c2);
                n.left=nn;
                q.add(nn);
            }

        }


    }
}
