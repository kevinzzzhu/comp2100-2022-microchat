package com.example.android._data.util;

import com.example.android._data.model.AppleProduct;
import com.example.android._data.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Search {
    public static List<String> getSearchSuggestions(String keyword, List<Product> list){
        List<String> results = new ArrayList<>(0);
        Pattern pattern = Pattern.compile(keyword);
        Set<String> set = list.stream()
                .map(p -> ((AppleProduct)p).getModelName())
                .collect(Collectors.toSet());
        for (String str:set) {
            if (pattern.matcher(str).find()) {
                results.add(str);
            }
            if (results.size()>=10) {
                break;
            }
        }
        return results;
    }

    public static List<Product> search(String keyword, List<Product> list){
        Pattern pattern = Pattern.compile(keyword);
        return list.stream()
                .filter(p->pattern.matcher(((AppleProduct)p).getModelName()).find())
                .collect(Collectors.toList());
    }
}
