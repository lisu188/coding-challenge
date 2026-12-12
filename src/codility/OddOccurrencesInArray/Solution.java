package codility.OddOccurrencesInArray;

import java.util.HashSet;
import java.util.Set;

public class Solution {
  public int solution(int[] A) {
    Set<Integer> set = new HashSet<>();
    for (int val : A) {
      if (set.contains(val)) {
        set.remove(val);
      } else {
        set.add(val);
      }
    }
    return set.iterator().next();
  }
}
