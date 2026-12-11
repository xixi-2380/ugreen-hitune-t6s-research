package org.bouncycastle.pqc.crypto.xmss;

import java.util.HashMap;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import p130jd.C1922q;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f36624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f36625b;

    static {
        HashMap map = new HashMap();
        f36624a = map;
        HashMap map2 = new HashMap();
        f36625b = map2;
        C1922q c1922q = p238sd.b.f37700a;
        map.put(MessageDigestAlgorithms.SHA_256, c1922q);
        C1922q c1922q2 = p238sd.b.c;
        map.put(MessageDigestAlgorithms.SHA_512, c1922q2);
        C1922q c1922q3 = p238sd.b.f37705g;
        map.put("SHAKE128", c1922q3);
        C1922q c1922q4 = p238sd.b.f37706h;
        map.put("SHAKE256", c1922q4);
        map2.put(c1922q, MessageDigestAlgorithms.SHA_256);
        map2.put(c1922q2, MessageDigestAlgorithms.SHA_512);
        map2.put(c1922q3, "SHAKE128");
        map2.put(c1922q4, "SHAKE256");
    }

    public static org.bouncycastle.crypto.d a(C1922q c1922q) {
        if (c1922q.o(p238sd.b.f37700a)) {
            return new Dd.h();
        }
        if (c1922q.o(p238sd.b.c)) {
            return new Dd.k();
        }
        if (c1922q.o(p238sd.b.f37705g)) {
            return new Dd.l(128);
        }
        if (c1922q.o(p238sd.b.f37706h)) {
            return new Dd.l();
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + c1922q);
    }

    public static C1922q b(String str) {
        C1922q c1922q = (C1922q) f36624a.get(str);
        if (c1922q != null) {
            return c1922q;
        }
        throw new IllegalArgumentException(D0.c.k("unrecognized digest name: ", str));
    }
}
