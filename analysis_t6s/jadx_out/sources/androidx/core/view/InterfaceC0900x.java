package androidx.core.view;

import android.view.View;

/* JADX INFO: renamed from: androidx.core.view.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0900x extends InterfaceC0902z {
    void onNestedPreScroll(View view, int i3, int i10, int[] iArr, int i11);

    void onNestedScroll(View view, int i3, int i10, int i11, int i12, int i13);

    void onNestedScrollAccepted(View view, View view2, int i3, int i10);

    boolean onStartNestedScroll(View view, View view2, int i3, int i10);

    void onStopNestedScroll(View view, int i3);
}
