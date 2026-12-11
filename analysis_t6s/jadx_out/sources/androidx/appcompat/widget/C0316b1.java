package androidx.appcompat.widget;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: androidx.appcompat.widget.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0316b1 extends TouchDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f7793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f7794b;
    public final Rect c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f7795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7797f;

    public C0316b1(View view, Rect rect, Rect rect2) {
        super(rect, view);
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.f7796e = scaledTouchSlop;
        Rect rect3 = new Rect();
        this.f7794b = rect3;
        Rect rect4 = new Rect();
        this.f7795d = rect4;
        Rect rect5 = new Rect();
        this.c = rect5;
        rect3.set(rect);
        rect4.set(rect);
        int i3 = -scaledTouchSlop;
        rect4.inset(i3, i3);
        rect5.set(rect2);
        this.f7793a = view;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        int x = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z12 = true;
        if (action != 0) {
            if (action == 1 || action == 2) {
                z11 = this.f7797f;
                if (z11 && !this.f7795d.contains(x, y6)) {
                    z12 = z11;
                    z10 = false;
                }
            } else if (action != 3) {
                z10 = true;
                z12 = false;
            } else {
                z11 = this.f7797f;
                this.f7797f = false;
            }
            z12 = z11;
            z10 = true;
        } else if (this.f7794b.contains(x, y6)) {
            this.f7797f = true;
            z10 = true;
        } else {
            z10 = true;
            z12 = false;
        }
        if (!z12) {
            return false;
        }
        Rect rect = this.c;
        View view = this.f7793a;
        if (!z10 || rect.contains(x, y6)) {
            motionEvent.setLocation(x - rect.left, y6 - rect.top);
        } else {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        }
        return view.dispatchTouchEvent(motionEvent);
    }
}
