package com.google.common.collect;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.google.common.collect.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1192b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21801b = -1;
    public int c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MapMakerInternalMap.Strength f21802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MapMakerInternalMap.Strength f21803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.common.base.o f21804f;

    public final MapMakerInternalMap.Strength a() {
        return (MapMakerInternalMap.Strength) com.google.common.base.y.w(this.f21802d, MapMakerInternalMap.Strength.STRONG);
    }

    public final MapMakerInternalMap.Strength b() {
        return (MapMakerInternalMap.Strength) com.google.common.base.y.w(this.f21803e, MapMakerInternalMap.Strength.STRONG);
    }

    public final ConcurrentMap c() {
        if (this.f21800a) {
            return MapMakerInternalMap.create(this);
        }
        int i3 = this.f21801b;
        if (i3 == -1) {
            i3 = 16;
        }
        int i10 = this.c;
        if (i10 == -1) {
            i10 = 4;
        }
        return new ConcurrentHashMap(i3, 0.75f, i10);
    }

    public final void d(MapMakerInternalMap.Strength strength) {
        MapMakerInternalMap.Strength strength2 = this.f21802d;
        com.google.common.base.y.p(strength2, "Key strength was already set to %s", strength2 == null);
        strength.getClass();
        this.f21802d = strength;
        if (strength != MapMakerInternalMap.Strength.STRONG) {
            this.f21800a = true;
        }
    }

    public final void e() {
        d(MapMakerInternalMap.Strength.WEAK);
    }

    public final String toString() {
        com.google.common.reflect.x xVarC = com.google.common.base.y.C(this);
        int i3 = this.f21801b;
        if (i3 != -1) {
            xVarC.m("initialCapacity", String.valueOf(i3));
        }
        int i10 = this.c;
        if (i10 != -1) {
            xVarC.m("concurrencyLevel", String.valueOf(i10));
        }
        MapMakerInternalMap.Strength strength = this.f21802d;
        if (strength != null) {
            xVarC.l(com.google.common.base.y.B(strength.toString()), "keyStrength");
        }
        MapMakerInternalMap.Strength strength2 = this.f21803e;
        if (strength2 != null) {
            xVarC.l(com.google.common.base.y.B(strength2.toString()), "valueStrength");
        }
        if (this.f21804f != null) {
            com.ugreen.unisdk.h6magic.jl.operate.c cVar = new com.ugreen.unisdk.h6magic.jl.operate.c(20, false);
            ((com.ugreen.unisdk.h6magic.jl.operate.c) xVarC.f22066d).f29911d = cVar;
            xVarC.f22066d = cVar;
            cVar.c = "keyEquivalence";
        }
        return xVarC.toString();
    }
}
