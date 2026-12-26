package ru.holocube;

import java.util.*;

final class LayoutOrder {
  // Face order follows the initial view: left, right, top, then the reverse sides.
  static String[] fill(Collection<String> ids, int n) {
    Map<String, String> unique = new LinkedHashMap<>();
    for (String id : ids) unique.putIfAbsent(id.split("/", 2)[0], id);
    List<String> apps = new ArrayList<>(unique.values());
    if (apps.isEmpty()) return new String[0];
    String[] cells = new String[6 * n * n];
    int next = 0;
    for (int face : new int[] {4, 0, 3, 5, 1, 2}) {
      for (int row = 0; row < n; row++)
        for (int col = 0; col < n; col++) {
          int local = face == 0 ? (n - 1 - col) * n + row : row * n + col;
          cells[TileProjection.index(face, local, n)] = apps.get(next++ % apps.size());
        }
    }
    return cells;
  }
}
