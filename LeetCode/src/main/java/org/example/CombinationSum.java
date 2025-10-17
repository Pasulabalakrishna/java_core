package org.example;

import javax.xml.transform.Source;
import java.util.*;

public class CombinationSum {
    public static void main(String[] args) {
        int nums[] = {2, 3, 6, 7};
        int target = 7;
        List<List<Integer>> lists = findCombination(nums, target);
       for (List<Integer> list:lists){
           list.stream()
                   .forEach(l->System.out.print(l));
           System.out.println();
       }
    }

    private static List<List<Integer>> findCombination(int[] nums, int target) {
        List<List<Integer>> lists = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        for (int num : nums) {
            if (target % num == 0) {
                List<Integer> list = new ArrayList<>();
                for (int i = 0; i < target / num; i++) {
                    list.add(num);
                }
                lists.add(new ArrayList<>(list)); // create copy
            } else {
                int value = target;
                List<Integer> list = new ArrayList<>();
                while (value >= num) { // ✅ removed (value - num) > num condition
                    value = value - num;
                    list.add(num);

                    if (set.contains(value)) {
                        List<Integer> newList = new ArrayList<>(list); // ✅ create a fresh copy
                        newList.add(value);
                        lists.add(newList);
                    }
                }
            }
        }
        return lists;

    }
}
