package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0993m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13494b;

    public final void a(M0 m2) {
        View view = m2.itemView;
        this.f13493a = view.getLeft();
        this.f13494b = view.getTop();
        view.getRight();
        view.getBottom();
    }
}
