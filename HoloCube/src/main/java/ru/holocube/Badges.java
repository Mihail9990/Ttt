package ru.holocube;

import android.service.notification.*;
import java.util.*;

public class Badges extends NotificationListenerService {
  static volatile Map<String, Integer> counts = Collections.emptyMap();

  public void onListenerConnected() {
    refresh();
  }

  public void onListenerDisconnected() {
    counts = Collections.emptyMap();
  }

  public void onNotificationPosted(StatusBarNotification s) {
    refresh();
  }

  public void onNotificationRemoved(StatusBarNotification s) {
    refresh();
  }

  void refresh() {
    HashMap<String, Integer> m = new HashMap<>();
    for (StatusBarNotification n : getActiveNotifications())
      if (n.isClearable() && (n.getNotification().flags & 512) == 0)
        m.merge(n.getPackageName(), 1, Integer::sum);
    counts = m;
  }
}
