package coil.request;

import android.os.Looper;
import android.view.View;
import androidx.p011lifecycle.AbstractC0960s;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.Z;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f14440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.bouncycastle.jcajce.util.a f14441b;
    public x0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r f14442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14443e;

    public s(View view) {
        this.f14440a = view;
    }

    public final synchronized void a() {
        try {
            x0 x0Var = this.c;
            if (x0Var != null) {
                x0Var.a(null);
            }
            Z z10 = Z.f35069a;
            Zc.e eVar = L.f35054a;
            this.c = D.A(z10, kotlinx.coroutines.internal.m.f35302a.f35075f, null, new ViewTargetRequestManager$dispose$1(this, null), 2);
            this.f14441b = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized org.bouncycastle.jcajce.util.a b() {
        org.bouncycastle.jcajce.util.a aVar = this.f14441b;
        if (aVar != null && kotlin.jvm.internal.h.b(Looper.myLooper(), Looper.getMainLooper()) && this.f14443e) {
            this.f14443e = false;
            return aVar;
        }
        x0 x0Var = this.c;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.c = null;
        org.bouncycastle.jcajce.util.a aVar2 = new org.bouncycastle.jcajce.util.a(this.f14440a, 22);
        this.f14441b = aVar2;
        return aVar2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        r rVar = this.f14442d;
        if (rVar == null) {
            return;
        }
        this.f14443e = true;
        rVar.f14436a.b(rVar.f14437b);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        r rVar = this.f14442d;
        if (rVar != null) {
            AbstractC0960s abstractC0960s = rVar.f14438d;
            rVar.f14439e.a(null);
            p205q1.a aVar = rVar.c;
            if (aVar != null) {
                abstractC0960s.c(aVar);
            }
            abstractC0960s.c(rVar);
        }
    }
}
