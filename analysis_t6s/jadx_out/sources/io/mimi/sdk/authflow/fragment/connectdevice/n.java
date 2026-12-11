package io.mimi.sdk.authflow.fragment.connectdevice;

import Db.h0;
import Db.j0;
import Db.k0;
import androidx.p011lifecycle.i0;
import com.swmansion.rnscreens.Y;
import io.mimi.sdk.core.MimiCoreException;
import kotlin.Pair;
import kotlin.collections.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f31213b;
    public final Db.i0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Db.i0 f31214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Na.c f31215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Na.a f31216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Na.c f31217g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Y f31218h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k0 f31219i;
    public final j0 j;
    public final h0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k0 f31220l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h0 f31221m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f31222n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f31223o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f31224p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f31225q;

    public n() {
        j0 j0Var = new j0(2);
        Db.i0 i0Var = new Db.i0(2);
        Db.i0 i0Var2 = new Db.i0(3);
        Na.c cVar = new Na.c(1);
        Na.a aVar = new Na.a(1);
        Na.c cVar2 = new Na.c(2);
        Y y6 = new Y(14);
        k0 k0Var = new k0(4);
        j0 j0Var2 = new j0(3);
        h0 h0Var = new h0(2);
        k0 k0Var2 = new k0(3);
        h0 h0Var2 = new h0(3);
        this.f31213b = j0Var;
        this.c = i0Var;
        this.f31214d = i0Var2;
        this.f31215e = cVar;
        this.f31216f = aVar;
        this.f31217g = cVar2;
        this.f31218h = y6;
        this.f31219i = k0Var;
        this.j = j0Var2;
        this.k = h0Var;
        this.f31220l = k0Var2;
        this.f31221m = h0Var2;
        this.f31222n = true;
    }

    @Override // androidx.p011lifecycle.i0
    public final void f() {
        Db.i0 i0Var = this.c;
        i0Var.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) i0Var.f1015a).a(new Ja.a(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.N(new Pair("flow", "deviceAuthorization")))), null);
    }

    public final void i(MimiCoreException exception) {
        kotlin.jvm.internal.h.g(exception, "exception");
        h0 h0Var = this.k;
        h0Var.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) h0Var.f1012a).a(new e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", io.mimi.sdk.core.internal.analytics.l.a(E.J(), exception))), null);
    }
}
