package com.example.android._data.util;

import com.example.android._data.model.AppleProduct;
import com.example.android._data.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class ColorPredicate implements StringPredicate {
    private boolean flag;
    private List<String> colors;

    public ColorPredicate() {
        super();
        this.colors = new ArrayList<>();
        this.flag = false;
    }

    public void add(String s) {
        this.colors.add(s);
    }

    @Override
    public boolean test(Product product) {
        colors.forEach(str->{
            if(((AppleProduct)product).getColor().equalsIgnoreCase(str)){
                flag = true;
                return;
            }
        });
        return flag;
    }
}