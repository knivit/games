package com.tsoft.civilization.entity.nation.action;

import com.tsoft.civilization.entity.nation.NationCatalog;

import java.util.List;
import java.util.Set;

import static com.tsoft.civilization.utils.random.RandomGenerator.RND;

public class AddRandomNationsAction {

    public static Set<String> addRandomNations(int count, Set<String> nations) {
        if (count < 2 || count > 16) {
            throw new IllegalArgumentException("Invalid count");
        }

        if (nations != null && nations.size() > count) {
            throw new IllegalArgumentException("Invalid nations list");
        }

        if (nations.size() < count) {
            List<String> unused = NationCatalog.getUnused(nations);
            for (int i = nations.size(); i < count; i ++) {
                int n = RND.nextInt(unused.size());
                nations.add(unused.get(n));
                unused.remove(n);
            }
        }

        return nations;
    }
}
