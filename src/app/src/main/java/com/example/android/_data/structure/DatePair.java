package com.example.android._data.structure;

import com.example.android._data.model.AppleProduct;
import com.example.android._data.model.Product;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DatePair extends Pair {
    private static Map<Date, List<Product>> dateMap = new HashMap<>();
    private static SimpleDateFormat format = new SimpleDateFormat("dd/MM/yy");
    private Date date;

    public static List<Product> getProducts(Pair datePair) {
        return dateMap.get(((DatePair)datePair).date);
    }

    public DatePair(Product product) {
        super();
        try {
            this.date = format.parse(((AppleProduct)product).getPublishDate());
            if (!dateMap.containsKey(this.date)) {
                dateMap.put(this.date, new ArrayList<>());
            }
            dateMap.get(this.date).add(product);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public DatePair(String dateStr) {
        super();
        try {
            this.date = format.parse(dateStr);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public DatePair(Date date) {
        super();
        this.date = date;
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
