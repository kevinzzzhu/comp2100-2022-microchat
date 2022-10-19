package com.example.android._data.util;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class PredicateGenerator {
    private static PredicateGenerator instance = null;

    private PredicateGenerator() {

    }

    public static PredicateGenerator getInstance(){
        if (instance == null) {
            instance = new PredicateGenerator();
        }
        return instance;
    }

    // tags: ["color:withe", "color:black", "condition:new"] \
    // regex: ":"
    public Collection<StringPredicate> getPredicate (List<String> tags, String regex) {
        Map<String, StringPredicate> predicateMap = new HashMap<>(0);
        predicateMap.put("conditions",new ConditionPredicate());
        predicateMap.put("color",new ColorPredicate());
        tags.forEach(tag->{
            String[] pair = tag.split(regex);
            predicateMap.get(pair[0]).add(pair[1]);
        });
        return predicateMap.values();
    }
}
