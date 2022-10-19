package com.example.android._data.util;

import com.example.android._data.model.AppleProduct;
import com.example.android._data.model.Product;

public class ColorPredicate extends StringPredicate {

    public ColorPredicate() {
        super();
    }

    @Override
    public boolean test(Product product) {
        flag = false;
        list.forEach(str->{
            if(((AppleProduct)product).getColor().equalsIgnoreCase(str)){
                flag = true;
                return;
            }
        });
        return flag;
    }
}