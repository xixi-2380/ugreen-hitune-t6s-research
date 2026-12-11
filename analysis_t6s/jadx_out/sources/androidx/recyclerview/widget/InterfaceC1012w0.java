package androidx.recyclerview.widget;

import android.view.MotionEvent;

/* JADX INFO: renamed from: androidx.recyclerview.widget.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1012w0 {
    boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent);

    void onRequestDisallowInterceptTouchEvent(boolean z10);

    void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent);
}
