package Lecture_28;

public class BinaryTree_Client {
    public static void main(String[] args) {
        BinaryTree bt=new BinaryTree();
        bt.display();
        System.out.println(bt.max());
        System.out.println(bt.height());
        bt.PreOrder();
        bt.Inorder();
        bt.Postorder();
        bt.LevelOrder();
    }
}
