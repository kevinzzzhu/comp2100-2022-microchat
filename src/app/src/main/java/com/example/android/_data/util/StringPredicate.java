package com.example.android._data.util;

import com.example.android._data.model.Product;

import java.util.function.Predicate;

public interface StringPredicate extends Predicate<Product> {
    void add(String str);
}
