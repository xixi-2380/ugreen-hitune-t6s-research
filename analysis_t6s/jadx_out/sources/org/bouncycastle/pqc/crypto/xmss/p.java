package org.bouncycastle.pqc.crypto.xmss;

import androidx.compose.runtime.changelist.D;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p130jd.C1922q;

/* JADX INFO: loaded from: classes5.dex */
public final class p {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Map f36667i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f36668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36669b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1922q f36670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f36672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f36673g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final D f36674h;

    static {
        HashMap map = new HashMap();
        C1922q c1922q = p238sd.b.f37700a;
        map.put(1, new p(10, c1922q));
        map.put(2, new p(16, c1922q));
        map.put(3, new p(20, c1922q));
        C1922q c1922q2 = p238sd.b.c;
        map.put(4, new p(10, c1922q2));
        map.put(5, new p(16, c1922q2));
        map.put(6, new p(20, c1922q2));
        C1922q c1922q3 = p238sd.b.f37705g;
        map.put(7, new p(10, c1922q3));
        map.put(8, new p(16, c1922q3));
        map.put(9, new p(20, c1922q3));
        C1922q c1922q4 = p238sd.b.f37706h;
        map.put(10, new p(10, c1922q4));
        map.put(11, new p(16, c1922q4));
        map.put(12, new p(20, c1922q4));
        f36667i = Collections.unmodifiableMap(map);
    }

    public p(int i3, C1922q c1922q) {
        if (i3 < 2) {
            throw new IllegalArgumentException("height must be >= 2");
        }
        if (c1922q == null) {
            throw new NullPointerException("digest == null");
        }
        this.f36669b = i3;
        int i10 = 2;
        while (true) {
            int i11 = this.f36669b;
            if (i10 > i11) {
                throw new IllegalStateException("should never happen...");
            }
            if ((i11 - i10) % 2 == 0) {
                this.c = i10;
                String str = (String) c.f36625b.get(c1922q);
                if (str == null) {
                    throw new IllegalArgumentException("unrecognized digest oid: " + c1922q);
                }
                this.f36672f = str;
                this.f36670d = c1922q;
                D d10 = new D(c1922q);
                this.f36674h = d10;
                int i12 = d10.f10688a;
                this.f36673g = i12;
                int i13 = d10.f10689b;
                this.f36671e = i13;
                this.f36668a = (b) b.c.get(b.a(str, i12, i13, d10.c, i3));
                return;
            }
            i10++;
        }
    }

    public p(int i3, org.bouncycastle.crypto.d dVar) {
        this(i3, c.b(dVar.b()));
    }
}
