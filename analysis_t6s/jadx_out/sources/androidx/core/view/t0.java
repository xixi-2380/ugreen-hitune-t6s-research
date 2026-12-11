package androidx.core.view;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t0 extends WindowInsetsAnimation$Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0888n0 f12791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f12792b;
    public ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f12793d;

    public t0(AbstractC0888n0 abstractC0888n0) {
        super(abstractC0888n0.getDispatchMode());
        this.f12793d = new HashMap();
        this.f12791a = abstractC0888n0;
    }

    public final w0 a(WindowInsetsAnimation windowInsetsAnimation) {
        w0 w0Var = (w0) this.f12793d.get(windowInsetsAnimation);
        if (w0Var == null) {
            w0Var = new w0(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                w0Var.f12802a = new u0(windowInsetsAnimation);
            }
            this.f12793d.put(windowInsetsAnimation, w0Var);
        }
        return w0Var;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.f12791a.onEnd(a(windowInsetsAnimation));
        this.f12793d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.f12791a.onPrepare(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.f12792b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) list.get(size);
            w0 w0VarA = a(windowInsetsAnimation);
            w0VarA.f12802a.d(windowInsetsAnimation.getFraction());
            this.c.add(w0VarA);
        }
        return this.f12791a.onProgress(L0.g(null, windowInsets), this.f12792b).f();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        C0886m0 c0886m0OnStart = this.f12791a.onStart(a(windowInsetsAnimation), new C0886m0(bounds));
        c0886m0OnStart.getClass();
        s0.c();
        return s0.a(c0886m0OnStart.f12767a.d(), c0886m0OnStart.f12768b.d());
    }
}
