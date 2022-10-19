package com.example.android._data.util;

import com.example.android._data.model.AppleProduct;
import com.example.android._data.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class ConditionPredicate implements StringPredicate {
    private boolean flag;
    private List<String> conditions;

    public ConditionPredicate() {
        super();
        this.conditions = new ArrayList<>();
        this.flag = false;
    }

    public void add(String s) {
        this.conditions.add(s);
    }

    @Override
    public boolean test(Product product) {
        conditions.forEach(str->{
            if(((AppleProduct)product).getCondition().equalsIgnoreCase(str)){
                flag = true;
                return;
            }
        });
        return flag;
    }
}