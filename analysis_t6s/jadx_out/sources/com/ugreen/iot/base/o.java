package com.ugreen.iot.base;

import F9.h0;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.AbstractC0880j0;
import androidx.core.view.B;
import androidx.core.view.L0;
import androidx.core.view.M0;
import androidx.core.view.N0;
import androidx.core.view.O0;
import androidx.core.view.P0;
import androidx.core.view.U;
import androidx.core.view.W;
import com.ugreen.uikit.widget.UPageTitleLayout;
import java.util.WeakHashMap;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class o extends f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f28372i = kotlin.d.b(new j(this, 1));
    public p015b1.a j;
    public p015b1.a k;

    public abstract UPageTitleLayout A();

    public final p015b1.a B() {
        p015b1.a aVar = this.k;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.h.n("subChildBinding");
        throw null;
    }

    public abstract void C();

    public abstract void D(Bundle bundle);

    public final void E(ViewGroup insetTarget) {
        AbstractC0880j0 n6;
        kotlin.jvm.internal.h.g(insetTarget, "insetTarget");
        final int paddingBottom = insetTarget.getPaddingBottom();
        B b10 = new B() { // from class: com.ugreen.iot.base.n
            @Override // androidx.core.view.B
            public final L0 onApplyWindowInsets(View view, L0 l3) {
                kotlin.jvm.internal.h.g(view, "view");
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), paddingBottom + l3.f12715a.g(2).f30717d);
                return l3;
            }
        };
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        W.m(insetTarget, b10);
        AbstractC0880j0.k(getWindow(), false);
        getWindow().setNavigationBarColor(0);
        if (Build.VERSION.SDK_INT >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
        }
        Window window = getWindow();
        G1.b bVar = new G1.b(getWindow().getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            n6 = new P0(window, bVar);
        } else if (i3 >= 30) {
            n6 = new O0(window, bVar);
        } else {
            n6 = i3 >= 26 ? new N0(window, bVar) : new M0(window, bVar);
        }
        n6.i(true);
        z().f1925b.setVisibility(8);
        U.c(z().f1924a);
    }

    @Override // com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(z().f1924a);
        this.j = w();
        z().c.addView(y().getRoot());
        this.k = x();
        LinearLayout linearLayout = z().f1924a;
        int i3 = 0;
        l lVar = new l(this, i3);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        W.m(linearLayout, lVar);
        A().setOnBackClickListener(new m(this, i3));
        D(bundle);
        C();
    }

    @Override // android.app.Activity
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        A().setTitle(charSequence);
    }

    public abstract p015b1.a w();

    public abstract p015b1.a x();

    public final p015b1.a y() {
        p015b1.a aVar = this.j;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.h.n("binding");
        throw null;
    }

    public final h0 z() {
        return (h0) this.f28372i.getValue();
    }
}
