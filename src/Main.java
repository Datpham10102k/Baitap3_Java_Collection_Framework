//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BST tree = new BST();

        // tạo cây giống hình 25.13
        tree.root = new Node(20);
        tree.root.left = new Node(10);
        tree.root.left.right = new Node(16);
        tree.root.left.right.left = new Node(14);
        tree.root.right = new Node(40);
        tree.root.right.left = new Node(30);
        tree.root.right.left.left = new Node(27);
        tree.root.right.left.right = new Node(50);
        tree.root.right.right = new Node(80);

        System.out.println("Cây ban đầu (inorder):");
        tree.inorder(tree.root);

        // Xoá 20
        System.out.println("\n\nXoá 20...");
        tree.delete(20);

        System.out.println("Cây sau khi xoá (inorder):");
        tree.inorder(tree.root);
    }
}