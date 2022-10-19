package com.example.android._data.structure;

import com.example.android._data.model.AppleProduct;
import com.example.android._data.model.Product;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DatePair extends Pair {
    private static SimpleDateFormat format = new SimpleDateFormat("dd/MM/yy");
    private Date date;

    public DatePair(Product product) {
        super(product);
        try {
            this.date = format.parse(((AppleProduct)product).getPublishDate());
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    @Override
    public int compareTo(Pair o) {
        DatePair dp = (DatePair) o;
        return this.date.compareTo(dp.date);
    }

    @Override
    public String toString() {
        return format.format(date);
    }
}
