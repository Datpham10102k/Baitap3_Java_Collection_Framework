public class BST {
    Node root;

    // Hàm xoá node
    boolean delete(int key) {
        Node parent = null;
        Node current = root;

        // B1: Tìm node cần xoá
        while (current != null && current.key != key) {
            parent = current;
            if (key < current.key) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        if (current == null) return false; // không tìm thấy

        // B2: Xử lý Trường hợp 1: không có con trái
        if (current.left == null) {
            if (parent == null) { // xoá root
                root = current.right;
            } else if (parent.left == current) {
                parent.left = current.right;
            } else {
                parent.right = current.right;
            }
        }
        // B3: Trường hợp 2: có con trái
        else {
            Node parentOfRightMost = current;
            Node rightMost = current.left;

            // tìm phần tử lớn nhất bên trái
            while (rightMost.right != null) {
                parentOfRightMost = rightMost;
                rightMost = rightMost.right;
            }

            // thay thế giá trị
            current.key = rightMost.key;

            // nối lại cây
            if (parentOfRightMost.right == rightMost) {
                parentOfRightMost.right = rightMost.left;
            } else {
                parentOfRightMost.left = rightMost.left;
            }
        }
        return true;
    }

    // Hàm in-order để test
    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.key + " ");
            inorder(root.right);
        }
    }
}
