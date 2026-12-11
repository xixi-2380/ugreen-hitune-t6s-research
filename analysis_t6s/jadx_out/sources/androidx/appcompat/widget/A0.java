package androidx.appcompat.widget;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class A0 {
    public static int a(PopupWindow popupWindow, View view, int i3, boolean z10) {
        return popupWindow.getMaxAvailableHeight(view, i3, z10);
    }
}
