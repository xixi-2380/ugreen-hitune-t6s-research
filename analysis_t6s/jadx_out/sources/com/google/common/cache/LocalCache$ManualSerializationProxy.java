package com.google.common.cache;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class LocalCache$ManualSerializationProxy<K, V> extends AbstractC1172k implements Serializable {
    private static final long serialVersionUID = 1;
    final int concurrencyLevel;
    transient InterfaceC1164c delegate;
    final long expireAfterAccessNanos;
    final long expireAfterWriteNanos;
    final com.google.common.base.o keyEquivalence;
    final LocalCache$Strength keyStrength;
    final AbstractC1170i loader;
    final long maxWeight;
    final T removalListener;
    final com.google.common.base.E ticker;
    final com.google.common.base.o valueEquivalence;
    final LocalCache$Strength valueStrength;
    final W weigher;

    private LocalCache$ManualSerializationProxy(LocalCache$Strength localCache$Strength, LocalCache$Strength localCache$Strength2, com.google.common.base.o oVar, com.google.common.base.o oVar2, long j, long j2, long j3, W w, int i3, T t3, com.google.common.base.E e10, AbstractC1170i abstractC1170i) {
        this.keyStrength = localCache$Strength;
        this.valueStrength = localCache$Strength2;
        this.keyEquivalence = oVar;
        this.valueEquivalence = oVar2;
        this.expireAfterWriteNanos = j;
        this.expireAfterAccessNanos = j2;
        this.maxWeight = j3;
        this.weigher = w;
        this.concurrencyLevel = i3;
        this.removalListener = t3;
        this.ticker = (e10 == com.google.common.base.E.f21505a || e10 == C1168g.f21585q) ? null : e10;
        this.loader = abstractC1170i;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        C1168g c1168gRecreateCacheBuilder = recreateCacheBuilder();
        c1168gRecreateCacheBuilder.a();
        this.delegate = new LocalCache$LocalManualCache(c1168gRecreateCacheBuilder);
    }

    private Object readResolve() {
        return this.delegate;
    }

    public C1168g recreateCacheBuilder() {
        C1168g c1168g = new C1168g();
        c1168g.f21586a = true;
        c1168g.f21587b = -1;
        c1168g.c = -1L;
        c1168g.f21588d = -1L;
        c1168g.f21592h = -1L;
        c1168g.f21593i = -1L;
        c1168g.f21596n = C1168g.f21583o;
        LocalCache$Strength localCache$Strength = this.keyStrength;
        LocalCache$Strength localCache$Strength2 = c1168g.f21590f;
        com.google.common.base.y.p(localCache$Strength2, "Key strength was already set to %s", localCache$Strength2 == null);
        localCache$Strength.getClass();
        c1168g.f21590f = localCache$Strength;
        LocalCache$Strength localCache$Strength3 = this.valueStrength;
        LocalCache$Strength localCache$Strength4 = c1168g.f21591g;
        com.google.common.base.y.p(localCache$Strength4, "Value strength was already set to %s", localCache$Strength4 == null);
        localCache$Strength3.getClass();
        c1168g.f21591g = localCache$Strength3;
        com.google.common.base.o oVar = this.keyEquivalence;
        com.google.common.base.o oVar2 = c1168g.j;
        com.google.common.base.y.p(oVar2, "key equivalence was already set to %s", oVar2 == null);
        oVar.getClass();
        c1168g.j = oVar;
        com.google.common.base.o oVar3 = this.valueEquivalence;
        com.google.common.base.o oVar4 = c1168g.k;
        com.google.common.base.y.p(oVar4, "value equivalence was already set to %s", oVar4 == null);
        oVar3.getClass();
        c1168g.k = oVar3;
        int i3 = this.concurrencyLevel;
        int i10 = c1168g.f21587b;
        com.google.common.base.y.o(i10, "concurrency level was already set to %s", i10 == -1);
        com.google.common.base.y.f(i3 > 0);
        c1168g.f21587b = i3;
        T t3 = this.removalListener;
        com.google.common.base.y.r(c1168g.f21594l == null);
        t3.getClass();
        c1168g.f21594l = t3;
        c1168g.f21586a = false;
        long j = this.expireAfterWriteNanos;
        if (j > 0) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long j2 = c1168g.f21592h;
            com.google.common.base.y.s(j2 == -1, "expireAfterWrite was already set to %s ns", j2);
            if (!(j >= 0)) {
                throw new IllegalArgumentException(com.google.common.base.y.y("duration cannot be negative: %s %s", Long.valueOf(j), timeUnit));
            }
            c1168g.f21592h = timeUnit.toNanos(j);
        }
        long j3 = this.expireAfterAccessNanos;
        if (j3 > 0) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            long j9 = c1168g.f21593i;
            com.google.common.base.y.s(j9 == -1, "expireAfterAccess was already set to %s ns", j9);
            if (!(j3 >= 0)) {
                throw new IllegalArgumentException(com.google.common.base.y.y("duration cannot be negative: %s %s", Long.valueOf(j3), timeUnit2));
            }
            c1168g.f21593i = timeUnit2.toNanos(j3);
        }
        W w = this.weigher;
        if (w != CacheBuilder$OneWeigher.INSTANCE) {
            com.google.common.base.y.r(c1168g.f21589e == null);
            if (c1168g.f21586a) {
                long j10 = c1168g.c;
                com.google.common.base.y.s(j10 == -1, "weigher can not be combined with maximum size (%s provided)", j10);
            }
            w.getClass();
            c1168g.f21589e = w;
            long j11 = this.maxWeight;
            if (j11 != -1) {
                long j12 = c1168g.f21588d;
                com.google.common.base.y.s(j12 == -1, "maximum weight was already set to %s", j12);
                long j13 = c1168g.c;
                com.google.common.base.y.s(j13 == -1, "maximum size was already set to %s", j13);
                com.google.common.base.y.g(j11 >= 0, "maximum weight must not be negative");
                c1168g.f21588d = j11;
            }
        } else {
            long j14 = this.maxWeight;
            if (j14 != -1) {
                long j15 = c1168g.c;
                com.google.common.base.y.s(j15 == -1, "maximum size was already set to %s", j15);
                long j16 = c1168g.f21588d;
                com.google.common.base.y.s(j16 == -1, "maximum weight was already set to %s", j16);
                com.google.common.base.y.q("maximum size can not be combined with weigher", c1168g.f21589e == null);
                com.google.common.base.y.g(j14 >= 0, "maximum size must not be negative");
                c1168g.c = j14;
            }
        }
        com.google.common.base.E e10 = this.ticker;
        if (e10 != null) {
            com.google.common.base.y.r(c1168g.f21595m == null);
            c1168g.f21595m = e10;
        }
        return c1168g;
    }

    @Override // com.google.common.collect.K0
    public InterfaceC1164c delegate() {
        return this.delegate;
    }

    public LocalCache$ManualSerializationProxy(M m2) {
        this(m2.f21561g, m2.f21562h, m2.f21559e, m2.f21560f, m2.f21564l, m2.k, m2.f21563i, m2.j, m2.f21558d, m2.f21566n, m2.f21567o, m2.f21570r);
    }
}
