package androidx.appcompat.widget;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p1 extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7926b;

    public p1(int i3) {
        super(-2, i3);
        this.f7926b = 0;
        this.f7925a = 8388627;
    }

    public p1(p1 p1Var) {
        super((ViewGroup.MarginLayoutParams) p1Var);
        this.f7925a = 0;
        this.f7925a = p1Var.f7925a;
    }

    public p1(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f7925a = 0;
    }
}
