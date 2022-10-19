package com.example.android._data.structure;

import com.example.android._data.model.AppleProduct;
import com.example.android._data.model.Product;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DatePair extends Pair {
    private static SimpleDateFormat format = new SimpleDateFormat("yyyy/MM/dd");
    private Date date;

    public DatePair(Product product) throws ParseException {
        super(product);
        this.date = format.parse(((AppleProduct)product).getPublishDate());
    }

    @Override
    public int compareTo(Pair o) {
        DatePair dp = (DatePair) o;
        return this.date.compareTo(dp.date);
    }
}
