package org.example;

import java.util.ArrayList;
import java.util.List;

public class Zip {
    //merge loop with basic error handling
    public static <T> List<T> zip(List<T> list1, List<T> list2) {
        try {
            // Runtime type check for raw lists
            if (!list1.isEmpty() && !list2.isEmpty()) {
                Class<?> c1 = list1.get(0).getClass();
                Class<?> c2 = list2.get(0).getClass();

                 if (!c1.equals(c2)) {
                    throw new IllegalArgumentException(
                        "Lists contain elements of different types: " +
                        c1.getName() + " and " + c2.getName()
                    );
                }
            }
        } catch (IllegalArgumentException ex) {
            System.err.println("Cannot zip lists: " + ex.getMessage());
            return List.of(); // gracefully return empty list
        }

        List<T> result = new ArrayList<>();
         int max = Math.max(list1.size(), list2.size());

        for (int i = 0; i < max; i++) {
            if (i < list1.size()) result.add(list1.get(i));
             if (i < list2.size()) result.add(list2.get(i));
        }

        return result;
    }
}
