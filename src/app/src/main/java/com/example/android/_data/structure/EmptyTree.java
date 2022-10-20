package com.example.android._data.structure;

public abstract class EmptyTree<T extends Comparable<T>> extends Tree<T> {
    public abstract Tree<T> insert(T element);

    @Override
    public T min() {
        return null;
    }

    @Override
    public T max() {
        return null;
    }

    @Override
    public Tree<T> find(T element) {
        return null;
    }

    @Override
    public int getHeight() {
        return -1;
    }

    @Override
    public String toString() {
        return "{}";
    }

    @Override
    public String display(int tabs) {
        return "null";
    }
}