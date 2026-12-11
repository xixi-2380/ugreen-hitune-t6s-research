package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0969a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1004s0 f13444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13445b = Integer.MIN_VALUE;
    public final Rect c = new Rect();

    public AbstractC0969a0(AbstractC1004s0 abstractC1004s0) {
        this.f13444a = abstractC1004s0;
    }

    public static AbstractC0969a0 a(AbstractC1004s0 abstractC1004s0, int i3) {
        if (i3 == 0) {
            return new Z(abstractC1004s0, 0);
        }
        if (i3 == 1) {
            return new Z(abstractC1004s0, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m(View view);

    public abstract int n(View view);

    public abstract void o(int i3);
}
