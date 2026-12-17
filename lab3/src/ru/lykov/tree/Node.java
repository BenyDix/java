package ru.lykov.tree;

public class Node {
    private int value;
    private boolean hasValue;
    private Node parent;
    private Node left;
    private Node right;

    public Node() {
        this.hasValue = false;
    }

    public void add(int newValue) {
        if (!hasValue) {
            this.value = newValue;
            this.hasValue = true;
            return;
        }

        if (newValue > value) {
            if (right == null) {
                right = new Node();
                right.parent = this;
            }
            right.add(newValue);
        } else {
            if (left == null) {
                left = new Node();
                left.parent = this;
            }
            left.add(newValue);
        }
    }

    public boolean contains(int searchValue) {
        if (!hasValue) {
            return false;
        }
        if (value == searchValue) {
            return true;
        }
        if (searchValue > value) {
            if (right == null) {
                return false;
            }
            return right.contains(searchValue);
        }

        if (left == null) {
            return false;
        }
        return left.contains(searchValue);
    }

    public Node remove(int removeValue) {
        return removeNode(this, removeValue, null);
    }

    private Node removeNode(Node current, int removeValue, Node newParent) {
        if (current == null) {
            return null;
        }
        if (!current.hasValue) {
            current.parent = newParent;
            return current;
        }

        if (removeValue < current.value) {
            current.left = removeNode(current.left, removeValue, current);
        } else if (removeValue > current.value) {
            current.right = removeNode(current.right, removeValue, current);
        } else {
            if (current.left == null) {
                Node child = current.right;
                if (child != null) {
                    child.parent = newParent;
                }
                return child;
            }

            if (current.right == null) {
                Node child = current.left;
                if (child != null) {
                    child.parent = newParent;
                }
                return child;
            }

            Node next = current.right;
            while (next.left != null) {
                next = next.left;
            }
            current.value = next.value;
            current.right = removeNode(current.right, next.value, current);
        }

        current.parent = newParent;
        return current;
    }

    public Node getParent() {
        return parent;
    }

    public Node getLeft() {
        return left;
    }

    public Node getRight() {
        return right;
    }

    private String getValues() {
        String result = "";

        if (left != null) {
            result += left.getValues();
        }

        if (hasValue) {
            if (!result.isEmpty()) {
                result += ", ";
            }
            result += value;
        }

        if (right != null) {
            String rightValues = right.getValues();
            if (!rightValues.isEmpty()) {
                if (!result.isEmpty()) {
                    result += ", ";
                }
                result += rightValues;
            }
        }

        return result;
    }

    @Override
    public String toString() {
        return "[" + getValues() + "]";
    }
}
