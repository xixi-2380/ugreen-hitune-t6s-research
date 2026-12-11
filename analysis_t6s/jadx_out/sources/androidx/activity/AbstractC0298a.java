package androidx.activity;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import android.window.BackEvent;

/* JADX INFO: renamed from: androidx.activity.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0298a {
    public static AccessibilityNodeInfo.AccessibilityAction a() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
    }

    public static void b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
        accessibilityNodeInfo.getBoundsInWindow(rect);
    }

    public static CharSequence c(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getContainerTitle();
    }

    public static boolean d(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isAccessibilityDataSensitive();
    }

    public static float e(BackEvent backEvent) {
        kotlin.jvm.internal.h.g(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    public static void f(TextView textView, int i3, float f10) {
        textView.setLineHeight(i3, f10);
    }

    public static int g(BackEvent backEvent) {
        kotlin.jvm.internal.h.g(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    public static float h(BackEvent backEvent) {
        kotlin.jvm.internal.h.g(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    public static float i(BackEvent backEvent) {
        kotlin.jvm.internal.h.g(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
