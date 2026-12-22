package com.epam.mjc.collections.set;

import java.util.HashSet;
import java.util.Set;

public class SetCombinationCreator {
    public Set<String> createSetCombination(Set<String> firstSet, Set<String> secondSet, Set<String> thirdSet) {
        Set<String> firstSet1 = new HashSet<>(firstSet);
        Set<String> secondSet1 = new HashSet<>(secondSet);
        secondSet1.removeAll(thirdSet);
        firstSet1.removeAll(thirdSet);
        firstSet1.retainAll(secondSet1);
        thirdSet.removeAll(firstSet);
        thirdSet.removeAll(secondSet);
        Set<String>megaSet = new HashSet<>();
        megaSet.addAll(firstSet1);
        //megaSet.addAll(secondSet);
        megaSet.addAll(thirdSet);

    return megaSet;}
}
