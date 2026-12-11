package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.recyclerview.widget.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class C1006t0 extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public M0 f13536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f13537b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13538d;

    public C1006t0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13537b = new Rect();
        this.c = true;
        this.f13538d = false;
    }

    public C1006t0(int i3, int i10) {
        super(i3, i10);
        this.f13537b = new Rect();
        this.c = true;
        this.f13538d = false;
    }

    public C1006t0(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f13537b = new Rect();
        this.c = true;
        this.f13538d = false;
    }

    public C1006t0(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f13537b = new Rect();
        this.c = true;
        this.f13538d = false;
    }

    public C1006t0(C1006t0 c1006t0) {
        super((ViewGroup.LayoutParams) c1006t0);
        this.f13537b = new Rect();
        this.c = true;
        this.f13538d = false;
    }
}
