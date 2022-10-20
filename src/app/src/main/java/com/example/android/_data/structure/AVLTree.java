package com.example.android._data.structure;

public class AVLTree<T extends Comparable<T>> extends BinarySearchTree<T> {

    public AVLTree(T value) {
        super(value);
        this.leftNode = new EmptyAVL<>();
        this.rightNode = new EmptyAVL<>();
    }

    public AVLTree(T value, Tree<T> leftNode, Tree<T> rightNode) {
        super(value, leftNode, rightNode);
    }


    public int getBalanceFactor() {

        return leftNode.getHeight() - rightNode.getHeight();
    }

    @Override
    public AVLTree<T> insert(T element) {

        if (element == null)
            throw new IllegalArgumentException("Input cannot be null");
        AVLTree output;
        if (element.compareTo(value) > 0) {
            output = new AVLTree<>(value, leftNode, rightNode.insert(element));
        } else if (element.compareTo(value) < 0) {
            output = new AVLTree<>(value, leftNode.insert(element), rightNode);
        } else {
            output = this;
        }
        if (output.getBalanceFactor() > 1) {
            if (output.leftNode.leftNode.getHeight() - output.leftNode.rightNode.getHeight() < 0) {
                AVLTree<T> left = (AVLTree<T>) output.leftNode;
                output.leftNode = left.leftRotate();
            }
            output = output.rightRotate();
        }
        if (output.getBalanceFactor() < -1) {
            if (output.rightNode.leftNode.getHeight() - output.rightNode.rightNode.getHeight() > 0) {
                AVLTree<T> right = (AVLTree<T>) output.rightNode;
                output.rightNode = right.rightRotate();
            }
            output = output.leftRotate();
        }

        return output;
    }

    public AVLTree<T> leftRotate() {
        Tree<T> newParent = this.rightNode;
        this.rightNode = newParent.leftNode;
        newParent.leftNode = this;

        return (AVLTree<T>) newParent;
    }

    public AVLTree<T> rightRotate() {
        Tree<T> newParent = this.leftNode;
        this.leftNode = newParent.rightNode;
        newParent.rightNode = this;

        return (AVLTree<T>) newParent;
    }

    public static class EmptyAVL<T extends Comparable<T>> extends EmptyTree<T> {
        @Override
        public Tree<T> insert(T element) {
            return new AVLTree<T>(element);
        }
    }
}
