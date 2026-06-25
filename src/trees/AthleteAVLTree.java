package trees;

import model.Athlete;

public class AthleteAVLTree {

    class Node {
        Athlete data;
        Node left, right;
        int height;

        Node(Athlete data) {
            this.data = data;
            height = 1;
        }
    }

    private Node root;

    int height(Node node) {
        if (node == null)
            return 0;
        return node.height;
    }

    int getBalance(Node node) {
        if (node == null)
            return 0;
        return height(node.left) - height(node.right);
    }

    Node rightRotate(Node y) {
        System.out.println("Right Rotation performed");

        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    Node leftRotate(Node x) {
        System.out.println("Left Rotation performed");

        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    public void insert(Athlete athlete) {
        root = insert(root, athlete);
    }

    private Node insert(Node node, Athlete athlete) {
        if (node == null)
            return new Node(athlete);

        if (athlete.getAthleteId() < node.data.getAthleteId())
            node.left = insert(node.left, athlete);
        else if (athlete.getAthleteId() > node.data.getAthleteId())
            node.right = insert(node.right, athlete);
        else {
            System.out.println("Duplicate ID not allowed");
            return node;
        }

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // LL Case
        if (balance > 1 && athlete.getAthleteId() < node.left.data.getAthleteId())
            return rightRotate(node);

        // RR Case
        if (balance < -1 && athlete.getAthleteId() > node.right.data.getAthleteId())
            return leftRotate(node);

        // LR Case
        if (balance > 1 && athlete.getAthleteId() > node.left.data.getAthleteId()) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RL Case
        if (balance < -1 && athlete.getAthleteId() < node.right.data.getAthleteId()) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    public Athlete search(int id) {
        return search(root, id);
    }

    private Athlete search(Node node, int id) {
        if (node == null)
            return null;

        if (id == node.data.getAthleteId())
            return node.data;
        else if (id < node.data.getAthleteId())
            return search(node.left, id);
        else
            return search(node.right, id);
    }

    public void delete(int id) {
        root = delete(root, id);
    }

    private Node delete(Node node, int id) {
        if (node == null)
            return null;

        if (id < node.data.getAthleteId())
            node.left = delete(node.left, id);
        else if (id > node.data.getAthleteId())
            node.right = delete(node.right, id);
        else {
            if (node.left == null || node.right == null) {
                Node temp = null;

                if (node.left != null)
                    temp = node.left;
                else
                    temp = node.right;

                if (temp == null)
                    node = null;
                else
                    node = temp;
            } else {
                Node temp = minValueNode(node.right);
                node.data = temp.data;
                node.right = delete(node.right, temp.data.getAthleteId());
            }
        }

        if (node == null)
            return null;

        node.height = Math.max(height(node.left), height(node.right)) + 1;

        int balance = getBalance(node);

        // LL
        if (balance > 1 && getBalance(node.left) >= 0)
            return rightRotate(node);

        // LR
        if (balance > 1 && getBalance(node.left) < 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RR
        if (balance < -1 && getBalance(node.right) <= 0)
            return leftRotate(node);

        // RL
        if (balance < -1 && getBalance(node.right) > 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    private Node minValueNode(Node node) {
        Node current = node;

        while (current.left != null)
            current = current.left;

        return current;
    }

    public void inorder() {
        inorder(root);
    }

    private void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.println(node.data);
            inorder(node.right);
        }
    }
}