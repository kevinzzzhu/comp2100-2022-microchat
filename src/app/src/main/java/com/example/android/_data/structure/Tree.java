package com.example.android._data.structure;

import java.util.LinkedList;
import java.util.List;

public abstract class Tree<T extends Comparable<T>> {
    public final T value;
    public Tree<T> leftNode;
    public Tree<T> rightNode;

    public Tree() {
        value = null;
    }

    public Tree(T value) {
        if (value == null)
            throw new IllegalArgumentException("Input cannot be null");

        this.value = value;
    }

    public Tree(T value, Tree<T> leftNode, Tree<T> rightNode) {
        // Ensure inputs are not null.
        if (value == null || leftNode == null || rightNode == null)
            throw new IllegalArgumentException("Inputs cannot be null");

        this.value = value;
        this.leftNode = leftNode;
        this.rightNode = rightNode;
    }

    public abstract T min();

    public abstract T max();

    public abstract Tree<T> find(T element);

    public abstract Tree<T> insert(T element);

    public int getHeight() {
        int leftNodeHeight = leftNode instanceof EmptyTree ? 0 : 1 + leftNode.getHeight();
        int rightNodeHeight = rightNode instanceof EmptyTree ? 0 : 1 + rightNode.getHeight();
        return Math.max(leftNodeHeight, rightNodeHeight);
    }

    @Override
    public String toString() {
        return "{" +
                "value=" + value +
                ", leftNode=" + leftNode +
                ", rightNode=" + rightNode +
                '}';
    }

    public String display() {
        return display(0);
    }

    public String display(int tabs) {
        assert value != null;
        StringBuilder sb = new StringBuilder(value.toString());
        sb.append("\n").append("\t".repeat(tabs)).append("├─").append(leftNode.display(tabs + 1));
        sb.append("\n").append("\t".repeat(tabs)).append("├─").append(rightNode.display(tabs + 1));
        return sb.toString();
    }

    public List<T> inOrder() {
		return this.treeToListInOrder(this);
	}

	private List<T> treeToListInOrder(Tree<T> tree) {
		List<T> list = new LinkedList<>();

        if (tree.leftNode != null) {
            if (tree.leftNode.value != null) {
                list.addAll(treeToListInOrder(tree.leftNode));
            }
        }

        if (tree.value != null) {
            list.add(tree.value);
        }

        if (tree.rightNode != null) {
            if (tree.rightNode.value != null) {
                list.addAll(treeToListInOrder(tree.rightNode));
            }
        }

		return list;
	}

    public List<T> inOrderWithRange(T l, T r) {
        return this.dfsWithRange(this,l,r);
    }

    private List<T> dfsWithRange(Tree<T> tree, T l, T r) {
        List<T> list = new LinkedList<>();

        if (tree.leftNode != null) {
            if (tree.leftNode.value != null) {
                if (l.compareTo(tree.value)<0) {
                    list.addAll(dfsWithRange(tree.leftNode,l,r));
                }
            }
        }

        if (tree.value != null) {
            if (l.compareTo(tree.value)<=0&&r.compareTo(tree.value)>=0) {
                list.add(tree.value);
            }
        }

        if (tree.rightNode != null) {
            if (tree.rightNode.value != null) {
                if (r.compareTo(tree.value)>0) {
                    list.addAll(dfsWithRange(tree.rightNode,l,r));
                }
            }
        }

        return list;
    }
}
