package com.example.android._data.util;

import com.example.android._data.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public abstract class StringPredicate implements Predicate<Product> {
    protected boolean flag;
    protected List<String> list;

    public StringPredicate() {
        super();
        this.list = new ArrayList<>();
        this.flag = false;
    }

    public void add(String s) {
        this.list.add(s);
    }
}
