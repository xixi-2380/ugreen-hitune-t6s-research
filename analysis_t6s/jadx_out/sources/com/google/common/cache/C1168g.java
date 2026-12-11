package com.google.common.cache;

import java.util.logging.Level;

/* JADX INFO: renamed from: com.google.common.cache.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1168g {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final com.google.common.base.C f21583o = com.google.common.base.y.A(new C1165d());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C1171j f21584p = new C1171j(0, 0, 0, 0, 0, 0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C1166e f21585q = new C1166e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21587b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f21588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public W f21589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LocalCache$Strength f21590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LocalCache$Strength f21591g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f21592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f21593i;
    public com.google.common.base.o j;
    public com.google.common.base.o k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public T f21594l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.common.base.E f21595m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.google.common.base.C f21596n;

    public final void a() {
        if (this.f21589e == null) {
            com.google.common.base.y.q("maximumWeight requires weigher", this.f21588d == -1);
        } else if (this.f21586a) {
            com.google.common.base.y.q("weigher requires maximumWeight", this.f21588d != -1);
        } else if (this.f21588d == -1) {
            AbstractC1167f.f21582a.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
        }
    }

    public final String toString() {
        com.google.common.reflect.x xVarC = com.google.common.base.y.C(this);
        int i3 = this.f21587b;
        if (i3 != -1) {
            xVarC.m("concurrencyLevel", String.valueOf(i3));
        }
        long j = this.c;
        if (j != -1) {
            xVarC.k(j, "maximumSize");
        }
        long j2 = this.f21588d;
        if (j2 != -1) {
            xVarC.k(j2, "maximumWeight");
        }
        if (this.f21592h != -1) {
            xVarC.l(D0.c.n(new StringBuilder(), "ns", this.f21592h), "expireAfterWrite");
        }
        if (this.f21593i != -1) {
            xVarC.l(D0.c.n(new StringBuilder(), "ns", this.f21593i), "expireAfterAccess");
        }
        LocalCache$Strength localCache$Strength = this.f21590f;
        if (localCache$Strength != null) {
            xVarC.l(com.google.common.base.y.B(localCache$Strength.toString()), "keyStrength");
        }
        LocalCache$Strength localCache$Strength2 = this.f21591g;
        if (localCache$Strength2 != null) {
            xVarC.l(com.google.common.base.y.B(localCache$Strength2.toString()), "valueStrength");
        }
        if (this.j != null) {
            com.ugreen.unisdk.h6magic.jl.operate.c cVar = new com.ugreen.unisdk.h6magic.jl.operate.c(20, false);
            ((com.ugreen.unisdk.h6magic.jl.operate.c) xVarC.f22066d).f29911d = cVar;
            xVarC.f22066d = cVar;
            cVar.c = "keyEquivalence";
        }
        if (this.k != null) {
            com.ugreen.unisdk.h6magic.jl.operate.c cVar2 = new com.ugreen.unisdk.h6magic.jl.operate.c(20, false);
            ((com.ugreen.unisdk.h6magic.jl.operate.c) xVarC.f22066d).f29911d = cVar2;
            xVarC.f22066d = cVar2;
            cVar2.c = "valueEquivalence";
        }
        if (this.f21594l != null) {
            com.ugreen.unisdk.h6magic.jl.operate.c cVar3 = new com.ugreen.unisdk.h6magic.jl.operate.c(20, false);
            ((com.ugreen.unisdk.h6magic.jl.operate.c) xVarC.f22066d).f29911d = cVar3;
            xVarC.f22066d = cVar3;
            cVar3.c = "removalListener";
        }
        return xVarC.toString();
    }
}
