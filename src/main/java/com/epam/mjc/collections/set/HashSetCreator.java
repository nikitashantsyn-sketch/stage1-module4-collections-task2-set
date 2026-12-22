package com.epam.mjc.collections.set;

import java.util.HashSet;
import java.util.List;

public class HashSetCreator {
    public HashSet<Integer> createHashSet(List<Integer> sourceList) {
        HashSet<Integer> hashSet = new HashSet<>();
        for (int i = 0; i < sourceList.size(); i++) {

            int elem = sourceList.get(i);
            if (elem % 2 == 0) {
                hashSet.add(elem);
                while (elem % 2 == 0) {
                    elem = elem / 2;
                    hashSet.add(elem);
                }
            }
            else {
                hashSet.add(elem);
                hashSet.add(elem*2);
            }
        }
        return hashSet;
    }
}
