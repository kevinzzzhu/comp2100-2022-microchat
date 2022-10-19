package com.example.android._data.util;

import com.example.android._data.model.AppleProduct;
import com.example.android._data.model.Product;

public class ConditionPredicate extends StringPredicate {

    public ConditionPredicate() {
        super();
    }

    @Override
    public boolean test(Product product) {
        flag = false;
        list.forEach(str->{
            if(((AppleProduct)product).getCondition().equalsIgnoreCase(str)){
                flag = true;
                return;
            }
        });
        return flag;
    }
}