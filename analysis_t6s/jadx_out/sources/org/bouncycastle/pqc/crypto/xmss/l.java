package org.bouncycastle.pqc.crypto.xmss;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p130jd.C1922q;
import p167n.B;

/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map f36647e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f36648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f36649b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36650d;

    static {
        HashMap map = new HashMap();
        C1922q c1922q = p238sd.b.f37700a;
        map.put(1, new l(20, 2, c1922q));
        B.h(20, 4, c1922q, map, 2);
        B.h(40, 2, c1922q, map, 3);
        B.h(40, 4, c1922q, map, 4);
        B.h(40, 8, c1922q, map, 5);
        B.h(60, 3, c1922q, map, 6);
        B.h(60, 6, c1922q, map, 7);
        B.h(60, 12, c1922q, map, 8);
        C1922q c1922q2 = p238sd.b.c;
        map.put(9, new l(20, 2, c1922q2));
        B.h(20, 4, c1922q2, map, 10);
        B.h(40, 2, c1922q2, map, 11);
        B.h(40, 4, c1922q2, map, 12);
        B.h(40, 8, c1922q2, map, 13);
        B.h(60, 3, c1922q2, map, 14);
        B.h(60, 6, c1922q2, map, 15);
        B.h(60, 12, c1922q2, map, 16);
        C1922q c1922q3 = p238sd.b.f37705g;
        map.put(17, new l(20, 2, c1922q3));
        B.h(20, 4, c1922q3, map, 18);
        B.h(40, 2, c1922q3, map, 19);
        B.h(40, 4, c1922q3, map, 20);
        B.h(40, 8, c1922q3, map, 21);
        B.h(60, 3, c1922q3, map, 22);
        B.h(60, 6, c1922q3, map, 23);
        B.h(60, 12, c1922q3, map, 24);
        C1922q c1922q4 = p238sd.b.f37706h;
        map.put(25, new l(20, 2, c1922q4));
        B.h(20, 4, c1922q4, map, 26);
        B.h(40, 2, c1922q4, map, 27);
        B.h(40, 4, c1922q4, map, 28);
        B.h(40, 8, c1922q4, map, 29);
        B.h(60, 3, c1922q4, map, 30);
        B.h(60, 6, c1922q4, map, 31);
        B.h(60, 12, c1922q4, map, 32);
        f36647e = Collections.unmodifiableMap(map);
    }

    public l(int i3, int i10, C1922q c1922q) {
        this.c = i3;
        this.f36650d = i10;
        if (i3 < 2) {
            throw new IllegalArgumentException("totalHeight must be > 1");
        }
        if (i3 % i10 != 0) {
            throw new IllegalArgumentException("layers must divide totalHeight without remainder");
        }
        int i11 = i3 / i10;
        if (i11 == 1) {
            throw new IllegalArgumentException("height / layers must be greater than 1");
        }
        p pVar = new p(i11, c1922q);
        this.f36649b = pVar;
        int i12 = pVar.f36674h.c;
        String str = pVar.f36672f;
        if (str != null) {
            this.f36648a = (a) a.c.get(a.a(pVar.f36673g, str, pVar.f36671e, i12, i3, i10));
        } else {
            Map map = a.c;
            throw new NullPointerException("algorithmName == null");
        }
    }

    public l(int i3, int i10, org.bouncycastle.crypto.d dVar) {
        this(i3, i10, c.b(dVar.b()));
    }
}
