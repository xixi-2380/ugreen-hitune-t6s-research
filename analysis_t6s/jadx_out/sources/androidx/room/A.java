package androidx.room;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A implements T0.d, T0.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final TreeMap f13582i = new TreeMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile String f13584b;
    public final long[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double[] f13585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f13586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[][] f13587f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f13588g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13589h;

    public A(int i3) {
        this.f13583a = i3;
        int i10 = i3 + 1;
        this.f13588g = new int[i10];
        this.c = new long[i10];
        this.f13585d = new double[i10];
        this.f13586e = new String[i10];
        this.f13587f = new byte[i10][];
    }

    public static final A a(int i3, String query) {
        kotlin.jvm.internal.h.g(query, "query");
        TreeMap treeMap = f13582i;
        synchronized (treeMap) {
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i3));
            if (entryCeilingEntry == null) {
                A a2 = new A(i3);
                a2.f13584b = query;
                a2.f13589h = i3;
                return a2;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            A a10 = (A) entryCeilingEntry.getValue();
            a10.getClass();
            a10.f13584b = query;
            a10.f13589h = i3;
            return a10;
        }
    }

    @Override // T0.d
    public final String B() {
        String str = this.f13584b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // T0.c
    public final void H(int i3, String value) {
        kotlin.jvm.internal.h.g(value, "value");
        this.f13588g[i3] = 4;
        this.f13586e[i3] = value;
    }

    @Override // T0.c
    public final void L(int i3, long j) {
        this.f13588g[i3] = 2;
        this.c[i3] = j;
    }

    @Override // T0.c
    public final void O(int i3, byte[] bArr) {
        this.f13588g[i3] = 5;
        this.f13587f[i3] = bArr;
    }

    @Override // T0.c
    public final void V(double d10, int i3) {
        this.f13588g[i3] = 3;
        this.f13585d[i3] = d10;
    }

    @Override // T0.c
    public final void W(int i3) {
        this.f13588g[i3] = 1;
    }

    public final void c() {
        TreeMap treeMap = f13582i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f13583a), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                kotlin.jvm.internal.h.f(it, "queryPool.descendingKeySet().iterator()");
                while (true) {
                    int i3 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i3;
                }
            }
        }
    }

    @Override // T0.d
    public final void p0(T0.c cVar) {
        int i3 = this.f13589h;
        if (1 > i3) {
            return;
        }
        int i10 = 1;
        while (true) {
            int i11 = this.f13588g[i10];
            if (i11 == 1) {
                cVar.W(i10);
            } else if (i11 == 2) {
                cVar.L(i10, this.c[i10]);
            } else if (i11 == 3) {
                cVar.V(this.f13585d[i10], i10);
            } else if (i11 == 4) {
                String str = this.f13586e[i10];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                cVar.H(i10, str);
            } else if (i11 == 5) {
                byte[] bArr = this.f13587f[i10];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                cVar.O(i10, bArr);
            }
            if (i10 == i3) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
