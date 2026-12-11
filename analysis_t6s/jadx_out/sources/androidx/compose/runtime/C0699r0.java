package androidx.compose.runtime;

import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.runtime.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0699r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0700s f10838b;
    public C0661b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function2 f10839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.collection.r f10841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.collection.t f10842g;

    public C0699r0(C0700s c0700s) {
        this.f10838b = c0700s;
    }

    public static boolean a(D d10, androidx.collection.t tVar) {
        kotlin.jvm.internal.h.e(d10, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        L0 l3 = d10.c;
        if (l3 == null) {
            l3 = T.f10671f;
        }
        return !l3.a(d10.l().f10627f, tVar.b(d10));
    }

    public final boolean b() {
        if (this.f10838b != null) {
            C0661b c0661b = this.c;
            if (c0661b != null ? c0661b.a() : false) {
                return true;
            }
        }
        return false;
    }

    public final InvalidationResult c(Object obj) {
        InvalidationResult invalidationResultP;
        C0700s c0700s = this.f10838b;
        return (c0700s == null || (invalidationResultP = c0700s.p(this, obj)) == null) ? InvalidationResult.IGNORED : invalidationResultP;
    }

    public final void d() {
        C0700s c0700s = this.f10838b;
        if (c0700s != null) {
            c0700s.f10854o = true;
        }
        this.f10838b = null;
        this.f10841f = null;
        this.f10842g = null;
    }

    public final void e(boolean z10) {
        if (z10) {
            this.f10837a |= 32;
        } else {
            this.f10837a &= -33;
        }
    }
}
