package androidx.compose.animation.core;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f8177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0682i0 f8178b = C0663c.J(null, androidx.compose.runtime.T.f10671f);
    public final /* synthetic */ W c;

    public S(W w, Z z10, String str) {
        this.c = w;
        this.f8177a = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Q a(Function1 function1, Function1 function2) {
        C0682i0 c0682i0 = this.f8178b;
        Q q3 = (Q) c0682i0.getValue();
        W w = this.c;
        if (q3 == null) {
            Object objInvoke = function2.invoke(w.b());
            Object objInvoke2 = function2.invoke(w.b());
            Z z10 = this.f8177a;
            AbstractC0385m abstractC0385m = (AbstractC0385m) ((a0) z10).f8211a.invoke(objInvoke2);
            abstractC0385m.d();
            V v3 = new V(w, objInvoke, abstractC0385m, z10);
            q3 = new Q(this, v3, function1, function2);
            c0682i0.setValue(q3);
            w.f8195h.add(v3);
        }
        q3.c = (Lambda) function2;
        q3.f8175b = function1;
        q3.b(w.c());
        return q3;
    }
}
