public class Main {

    public static void main(String[] args) {


        BinaryTreeNode<Character> n5 = new BinaryTreeNode<>('e', null, null);
        BinaryTreeNode<Character> n4 = new BinaryTreeNode<>('d', n5, null);
        BinaryTreeNode<Character> n2 = new BinaryTreeNode<>('b', n4, null);
        BinaryTreeNode<Character> n3 = new BinaryTreeNode<>('c', null, null);
        BinaryTreeNode<Character> n1 = new BinaryTreeNode<>('a', n2, n3);

        BinaryTree<Character> bt1 = new BinaryTree<>(5, n1);

        BinaryTreeNode<Double> d4 = new BinaryTreeNode<>(-9.3, null, null);
        BinaryTreeNode<Double> d2 = new BinaryTreeNode<>(-1.5, d4, null);
        BinaryTreeNode<Double> d3 = new BinaryTreeNode<>(2.9, null, null);
        BinaryTreeNode<Double> d1 = new BinaryTreeNode<>(3.4, d2, d3);

        BinaryTree<Double> bt2 = new BinaryTree<>(4, d1);

        System.out.println("bt1 root: " + bt1.getRoot().getValue());
        System.out.println("bt2 root: " + bt2.getRoot().getValue());
    }
}
