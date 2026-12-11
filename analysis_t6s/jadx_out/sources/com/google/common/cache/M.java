package com.google.common.cache;

import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.iflytek.sparkchain.utils.DataUtil;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class M extends AbstractMap implements ConcurrentMap {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Logger f21555v = Logger.getLogger(M.class.getName());
    public static final C1174m w = new C1174m();
    public static final C1175n x = new C1175n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21557b;
    public final LocalCache$Segment[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.common.base.o f21559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.common.base.o f21560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LocalCache$Strength f21561g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LocalCache$Strength f21562h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f21563i;
    public final W j;
    public final long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f21564l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AbstractQueue f21565m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final T f21566n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.common.base.E f21567o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final LocalCache$EntryFactory f21568p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final InterfaceC1163b f21569q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AbstractC1170i f21570r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C1180t f21571s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public D f21572t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C1180t f21573u;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.common.cache.M, java.util.AbstractMap] */
    public M(C1168g c1168g, AbstractC1170i abstractC1170i) {
        long j;
        ?? abstractMap = new AbstractMap();
        int i3 = c1168g.f21587b;
        com.google.common.base.C c = c1168g.f21596n;
        abstractMap.f21558d = Math.min(i3 == -1 ? 4 : i3, DataUtil.SIZE_64K);
        LocalCache$Strength localCache$Strength = c1168g.f21590f;
        LocalCache$Strength localCache$Strength2 = LocalCache$Strength.STRONG;
        LocalCache$Strength localCache$Strength3 = (LocalCache$Strength) com.google.common.base.y.w(localCache$Strength, localCache$Strength2);
        abstractMap.f21561g = localCache$Strength3;
        abstractMap.f21562h = (LocalCache$Strength) com.google.common.base.y.w(c1168g.f21591g, localCache$Strength2);
        abstractMap.f21559e = (com.google.common.base.o) com.google.common.base.y.w(c1168g.j, ((LocalCache$Strength) com.google.common.base.y.w(c1168g.f21590f, localCache$Strength2)).defaultEquivalence());
        abstractMap.f21560f = (com.google.common.base.o) com.google.common.base.y.w(c1168g.k, ((LocalCache$Strength) com.google.common.base.y.w(c1168g.f21591g, localCache$Strength2)).defaultEquivalence());
        if (c1168g.f21592h == 0 || c1168g.f21593i == 0) {
            j = 0;
        } else {
            j = c1168g.f21589e == null ? c1168g.c : c1168g.f21588d;
        }
        abstractMap.f21563i = j;
        W w3 = c1168g.f21589e;
        CacheBuilder$OneWeigher cacheBuilder$OneWeigher = CacheBuilder$OneWeigher.INSTANCE;
        W w10 = (W) com.google.common.base.y.w(w3, cacheBuilder$OneWeigher);
        abstractMap.j = w10;
        long j2 = c1168g.f21593i;
        abstractMap.k = j2 == -1 ? 0L : j2;
        long j3 = c1168g.f21592h;
        abstractMap.f21564l = j3 != -1 ? j3 : 0L;
        T t3 = c1168g.f21594l;
        CacheBuilder$NullListener cacheBuilder$NullListener = CacheBuilder$NullListener.INSTANCE;
        T t8 = (T) com.google.common.base.y.w(t3, cacheBuilder$NullListener);
        abstractMap.f21566n = t8;
        abstractMap.f21565m = t8 == cacheBuilder$NullListener ? x : new ConcurrentLinkedQueue();
        int i10 = 0;
        int i11 = 1;
        boolean z10 = abstractMap.c() || abstractMap.b();
        com.google.common.base.E e10 = c1168g.f21595m;
        if (e10 == null) {
            e10 = z10 ? com.google.common.base.E.f21505a : C1168g.f21585q;
        }
        abstractMap.f21567o = e10;
        abstractMap.f21568p = LocalCache$EntryFactory.getFactory(localCache$Strength3, abstractMap.b() || abstractMap.a() || abstractMap.b(), abstractMap.c() || abstractMap.c());
        abstractMap.f21569q = (InterfaceC1163b) c.get();
        abstractMap.f21570r = abstractC1170i;
        int iMin = Math.min(16, Pow2.MAX_POW2);
        if (abstractMap.a() && w10 == cacheBuilder$OneWeigher) {
            iMin = (int) Math.min(iMin, j);
        }
        int i12 = 0;
        int i13 = 1;
        while (i13 < abstractMap.f21558d && (!abstractMap.a() || ((long) i13) * 20 <= abstractMap.f21563i)) {
            i12++;
            i13 <<= 1;
        }
        abstractMap.f21557b = 32 - i12;
        abstractMap.f21556a = i13 - 1;
        abstractMap.c = new LocalCache$Segment[i13];
        int i14 = iMin / i13;
        while (i11 < (i14 * i13 < iMin ? i14 + 1 : i14)) {
            i11 <<= 1;
        }
        if (abstractMap.a()) {
            long j9 = abstractMap.f21563i;
            long j10 = i13;
            long j11 = (j9 / j10) + 1;
            long j12 = j9 % j10;
            while (true) {
                LocalCache$Segment[] localCache$SegmentArr = abstractMap.c;
                if (i10 >= localCache$SegmentArr.length) {
                    return;
                }
                if (i10 == j12) {
                    j11--;
                }
                long j13 = j11;
                localCache$SegmentArr[i10] = new LocalCache$Segment(abstractMap, i11, j13, (InterfaceC1163b) c.get());
                i10++;
                j11 = j13;
            }
        } else {
            int i15 = i11;
            M m2 = abstractMap;
            while (true) {
                LocalCache$Segment[] localCache$SegmentArr2 = m2.c;
                if (i10 >= localCache$SegmentArr2.length) {
                    return;
                }
                localCache$SegmentArr2[i10] = new LocalCache$Segment(m2, i15, -1L, (InterfaceC1163b) c.get());
                i10++;
                m2 = this;
            }
        }
    }

    public final boolean a() {
        return this.f21563i >= 0;
    }

    public final boolean b() {
        return this.k > 0;
    }

    public final boolean c() {
        return this.f21564l > 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        for (LocalCache$Segment localCache$Segment : this.c) {
            localCache$Segment.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iD = d(obj);
        return g(iD).containsKey(obj, iD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        int i3 = 0;
        if (obj == null) {
            return false;
        }
        long jA = this.f21567o.a();
        LocalCache$Segment[] localCache$SegmentArr = this.c;
        long j = -1;
        int i10 = 0;
        while (i10 < 3) {
            int length = localCache$SegmentArr.length;
            long j2 = 0;
            int i11 = i3 == true ? 1 : 0;
            while (i11 < length) {
                LocalCache$Segment localCache$Segment = localCache$SegmentArr[i11];
                int i12 = localCache$Segment.count;
                AtomicReferenceArray<S> atomicReferenceArray = localCache$Segment.table;
                int i13 = i3;
                while (i13 < atomicReferenceArray.length()) {
                    S next = atomicReferenceArray.get(i13);
                    while (next != null) {
                        LocalCache$Segment[] localCache$SegmentArr2 = localCache$SegmentArr;
                        Object liveValue = localCache$Segment.getLiveValue(next, jA);
                        S s10 = next;
                        if (liveValue != null && this.f21560f.equivalent(obj, liveValue)) {
                            return true;
                        }
                        next = s10.getNext();
                        localCache$SegmentArr = localCache$SegmentArr2;
                    }
                    i13++;
                }
                j2 += (long) localCache$Segment.modCount;
                i11++;
                i3 = i13;
            }
            boolean z10 = i3;
            LocalCache$Segment[] localCache$SegmentArr3 = localCache$SegmentArr;
            if (j2 == j) {
                return z10;
            }
            i10++;
            j = j2;
            i3 = z10 ? 1 : 0;
            localCache$SegmentArr = localCache$SegmentArr3;
        }
        return i3 == true ? 1 : 0;
    }

    public final int d(Object obj) {
        int iHash = this.f21559e.hash(obj);
        int i3 = iHash + ((iHash << 15) ^ (-12931));
        int i10 = i3 ^ (i3 >>> 10);
        int i11 = i10 + (i10 << 3);
        int i12 = i11 ^ (i11 >>> 6);
        int i13 = (i12 << 2) + (i12 << 14) + i12;
        return (i13 >>> 16) ^ i13;
    }

    public final boolean e(S s10, long j) {
        s10.getClass();
        if (!b() || j - s10.getAccessTime() < this.k) {
            return c() && j - s10.getWriteTime() >= this.f21564l;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C1180t c1180t = this.f21573u;
        if (c1180t != null) {
            return c1180t;
        }
        C1180t c1180t2 = new C1180t(this, 0);
        this.f21573u = c1180t2;
        return c1180t2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c7  */
    public final Map f(Set set, AbstractC1170i abstractC1170i) throws Throwable {
        InterfaceC1163b interfaceC1163b = this.f21569q;
        abstractC1170i.getClass();
        set.getClass();
        boolean z10 = true;
        com.google.common.base.y.q("This stopwatch is already running.", !false);
        long jNanoTime = System.nanoTime();
        boolean z11 = false;
        try {
            try {
                try {
                    Map<Object, Object> mapLoadAll = abstractC1170i.loadAll(set);
                    if (mapLoadAll == null) {
                        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                        interfaceC1163b.d(timeUnit.convert((System.nanoTime() - jNanoTime) + 0, timeUnit));
                        throw new CacheLoader$InvalidCacheLoadException(abstractC1170i + " returned null map from loadAll");
                    }
                    long jNanoTime2 = (System.nanoTime() - jNanoTime) + 0;
                    for (Map.Entry<Object, Object> entry : mapLoadAll.entrySet()) {
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        if (key == null || value == null) {
                            z11 = true;
                        } else {
                            put(key, value);
                        }
                    }
                    if (!z11) {
                        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                        interfaceC1163b.e(timeUnit2.convert(jNanoTime2, timeUnit2));
                        return mapLoadAll;
                    }
                    TimeUnit timeUnit3 = TimeUnit.NANOSECONDS;
                    interfaceC1163b.d(timeUnit3.convert(jNanoTime2, timeUnit3));
                    throw new CacheLoader$InvalidCacheLoadException(abstractC1170i + " returned null keys or values from loadAll");
                } catch (RuntimeException e10) {
                    throw new UncheckedExecutionException(e10);
                } catch (Exception e11) {
                    throw new ExecutionException(e11);
                }
            } catch (CacheLoader$UnsupportedLoadingOperationException e12) {
                try {
                    throw e12;
                } catch (Throwable th) {
                    th = th;
                    if (!z10) {
                        TimeUnit timeUnit4 = TimeUnit.NANOSECONDS;
                        interfaceC1163b.d(timeUnit4.convert((System.nanoTime() - jNanoTime) + 0, timeUnit4));
                    }
                    throw th;
                }
            } catch (Error e13) {
                throw new ExecutionError(e13);
            } catch (InterruptedException e14) {
                Thread.currentThread().interrupt();
                throw new ExecutionException(e14);
            }
        } catch (Throwable th2) {
            th = th2;
            z10 = false;
            if (!z10) {
                TimeUnit timeUnit5 = TimeUnit.NANOSECONDS;
                interfaceC1163b.d(timeUnit5.convert((System.nanoTime() - jNanoTime) + 0, timeUnit5));
            }
            throw th;
        }
    }

    public final LocalCache$Segment g(int i3) {
        return this.c[(i3 >>> this.f21557b) & this.f21556a];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iD = d(obj);
        return g(iD).get(obj, iD);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        LocalCache$Segment[] localCache$SegmentArr = this.c;
        long j = 0;
        for (LocalCache$Segment localCache$Segment : localCache$SegmentArr) {
            if (localCache$Segment.count != 0) {
                return false;
            }
            j += (long) localCache$Segment.modCount;
        }
        if (j == 0) {
            return true;
        }
        for (LocalCache$Segment localCache$Segment2 : localCache$SegmentArr) {
            if (localCache$Segment2.count != 0) {
                return false;
            }
            j -= (long) localCache$Segment2.modCount;
        }
        return j == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        C1180t c1180t = this.f21571s;
        if (c1180t != null) {
            return c1180t;
        }
        C1180t c1180t2 = new C1180t(this, 1);
        this.f21571s = c1180t2;
        return c1180t2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iD = d(obj);
        return g(iD).put(obj, iD, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object putIfAbsent(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iD = d(obj);
        return g(iD).put(obj, iD, obj2, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iD = d(obj);
        return g(iD).remove(obj, iD);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object replace(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iD = d(obj);
        return g(iD).replace(obj, iD, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        long jMax = 0;
        for (LocalCache$Segment localCache$Segment : this.c) {
            jMax += (long) Math.max(0, localCache$Segment.count);
        }
        return com.google.common.primitives.h.h(jMax);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        D d10 = this.f21572t;
        if (d10 != null) {
            return d10;
        }
        D d11 = new D(this);
        this.f21572t = d11;
        return d11;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iD = d(obj);
        return g(iD).remove(obj, iD, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        obj.getClass();
        obj3.getClass();
        if (obj2 == null) {
            return false;
        }
        int iD = d(obj);
        return g(iD).replace(obj, iD, obj2, obj3);
    }
}
