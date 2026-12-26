package ru.holocube;

import java.util.*;

class LayoutOrderTest {
  public static void main(String[] args) {
    for (int n = 2; n <= 7; n++) {
      for (int count : new int[] {1, 5, 18, 54, 300}) {
        List<String> apps = new ArrayList<>();
        for (int i = 0; i < count; i++) {
          apps.add(i + "/main");
          apps.add(i + "/second");
        }
        String[] cells = LayoutOrder.fill(apps, n);
        if (cells.length != 6 * n * n) throw new AssertionError();
        Map<String, Integer> totals = new HashMap<>();
        for (String id : cells) {
          if (id == null || !id.endsWith("/main")) throw new AssertionError();
          totals.merge(id, 1, Integer::sum);
        }
        if (totals.size() != Math.min(count, cells.length)
            || Collections.max(totals.values()) - Collections.min(totals.values()) > 1)
          throw new AssertionError();
      }
    }
    System.out.println("Layout: all 30 cases passed");
  }
}
