package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.AbstractC0872f0;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f7933a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k1 f7935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k1 f7936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k1 f7937f;
    public int c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0353u f7934b = C0353u.a();

    public r(View view) {
        this.f7933a = view;
    }

    public final void a() {
        View view = this.f7933a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.f7935d != null) {
                if (this.f7937f == null) {
                    this.f7937f = new k1();
                }
                k1 k1Var = this.f7937f;
                k1Var.c = null;
                k1Var.f7886b = false;
                k1Var.f7887d = null;
                k1Var.f7885a = false;
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                ColorStateList colorStateListC = androidx.core.view.W.c(view);
                if (colorStateListC != null) {
                    k1Var.f7886b = true;
                    k1Var.c = colorStateListC;
                }
                PorterDuff.Mode modeD = androidx.core.view.W.d(view);
                if (modeD != null) {
                    k1Var.f7885a = true;
                    k1Var.f7887d = modeD;
                }
                if (k1Var.f7886b || k1Var.f7885a) {
                    C0353u.e(background, k1Var, view.getDrawableState());
                    return;
                }
            }
            k1 k1Var2 = this.f7936e;
            if (k1Var2 != null) {
                C0353u.e(background, k1Var2, view.getDrawableState());
                return;
            }
            k1 k1Var3 = this.f7935d;
            if (k1Var3 != null) {
                C0353u.e(background, k1Var3, view.getDrawableState());
            }
        }
    }

    public final ColorStateList b() {
        k1 k1Var = this.f7936e;
        if (k1Var != null) {
            return (ColorStateList) k1Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        k1 k1Var = this.f7936e;
        if (k1Var != null) {
            return (PorterDuff.Mode) k1Var.f7887d;
        }
        return null;
    }

    public final void d(AttributeSet attributeSet, int i3) {
        ColorStateList colorStateListF;
        View view = this.f7933a;
        Context context = view.getContext();
        int[] iArr = p092h.a.f30689A;
        com.ugreen.unisdk.h6magic.jl.operate.c cVarT = com.ugreen.unisdk.h6magic.jl.operate.c.t(context, attributeSet, iArr, i3);
        TypedArray typedArray = (TypedArray) cVarT.c;
        View view2 = this.f7933a;
        AbstractC0872f0.n(view2, view2.getContext(), iArr, attributeSet, (TypedArray) cVarT.c, i3, 0);
        try {
            if (typedArray.hasValue(0)) {
                this.c = typedArray.getResourceId(0, -1);
                C0353u c0353u = this.f7934b;
                Context context2 = view.getContext();
                int i10 = this.c;
                synchronized (c0353u) {
                    colorStateListF = c0353u.f7957a.f(i10, context2);
                }
                if (colorStateListF != null) {
                    g(colorStateListF);
                }
            }
            if (typedArray.hasValue(1)) {
                androidx.core.view.W.i(view, cVarT.o(1));
            }
            if (typedArray.hasValue(2)) {
                androidx.core.view.W.j(view, AbstractC0343o0.c(typedArray.getInt(2, -1), null));
            }
            cVarT.v();
        } catch (Throwable th) {
            cVarT.v();
            throw th;
        }
    }

    public final void e() {
        this.c = -1;
        g(null);
        a();
    }

    public final void f(int i3) {
        ColorStateList colorStateListF;
        this.c = i3;
        C0353u c0353u = this.f7934b;
        if (c0353u != null) {
            Context context = this.f7933a.getContext();
            synchronized (c0353u) {
                colorStateListF = c0353u.f7957a.f(i3, context);
            }
        } else {
            colorStateListF = null;
        }
        g(colorStateListF);
        a();
    }

    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f7935d == null) {
                this.f7935d = new k1();
            }
            k1 k1Var = this.f7935d;
            k1Var.c = colorStateList;
            k1Var.f7886b = true;
        } else {
            this.f7935d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (this.f7936e == null) {
            this.f7936e = new k1();
        }
        k1 k1Var = this.f7936e;
        k1Var.c = colorStateList;
        k1Var.f7886b = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.f7936e == null) {
            this.f7936e = new k1();
        }
        k1 k1Var = this.f7936e;
        k1Var.f7887d = mode;
        k1Var.f7885a = true;
        a();
    }
}
