public class BSTree {

    private BSTNode root;

    public BSTNode getRoot() {
        return root;
    }

    // Додавання в корінь з ротаціями
    public void insert(Student student) {
        root = insertRoot(root, student);
    }

    private BSTNode insertRoot(BSTNode node, Student student) {

        if (node == null) {
            return new BSTNode(student);
        }

        if (student.getGroup().compareTo(node.data.getGroup()) < 0) {

            node.left = insertRoot(node.left, student);
            node = rotateRight(node);

        } else {

            node.right = insertRoot(node.right, student);
            node = rotateLeft(node);
        }

        return node;
    }

    // Пошук
    public Student search(String group) {

        BSTNode current = root;

        while (current != null) {

            int cmp = group.compareTo(current.data.getGroup());

            if (cmp == 0) {
                return current.data;
            }

            if (cmp < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return null;
    }

    // Ротація вліво
    private BSTNode rotateLeft(BSTNode node) {

        BSTNode temp = node.right;
        node.right = temp.left;
        temp.left = node;

        return temp;
    }

    // Ротація вправо
    private BSTNode rotateRight(BSTNode node) {

        BSTNode temp = node.left;
        node.left = temp.right;
        temp.right = node;

        return temp;
    }

    // Обхід у ширину
    public void printBreadth() {

        if (root == null) {
            return;
        }

        MyQueue queue = new MyQueue(100);

        queue.enqueue(root);

        while (!queue.isEmpty()) {

            BSTNode current = queue.dequeue();

            System.out.println(current.data);

            if (current.left != null) {
                queue.enqueue(current.left);
            }

            if (current.right != null) {
                queue.enqueue(current.right);
            }
        }
    }
}