package org.bouncycastle.pqc.crypto.xmss;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static final Map c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36623b;

    static {
        HashMap map = new HashMap();
        map.put(a(MessageDigestAlgorithms.SHA_256, 32, 16, 67, 10), new b(1, "XMSS_SHA2_10_256"));
        map.put(a(MessageDigestAlgorithms.SHA_256, 32, 16, 67, 16), new b(2, "XMSS_SHA2_16_256"));
        map.put(a(MessageDigestAlgorithms.SHA_256, 32, 16, 67, 20), new b(3, "XMSS_SHA2_20_256"));
        map.put(a(MessageDigestAlgorithms.SHA_512, 64, 16, 131, 10), new b(4, "XMSS_SHA2_10_512"));
        map.put(a(MessageDigestAlgorithms.SHA_512, 64, 16, 131, 16), new b(5, "XMSS_SHA2_16_512"));
        map.put(a(MessageDigestAlgorithms.SHA_512, 64, 16, 131, 20), new b(6, "XMSS_SHA2_20_512"));
        map.put(a("SHAKE128", 32, 16, 67, 10), new b(7, "XMSS_SHAKE_10_256"));
        map.put(a("SHAKE128", 32, 16, 67, 16), new b(8, "XMSS_SHAKE_16_256"));
        map.put(a("SHAKE128", 32, 16, 67, 20), new b(9, "XMSS_SHAKE_20_256"));
        map.put(a("SHAKE256", 64, 16, 131, 10), new b(10, "XMSS_SHAKE_10_512"));
        map.put(a("SHAKE256", 64, 16, 131, 16), new b(11, "XMSS_SHAKE_16_512"));
        map.put(a("SHAKE256", 64, 16, 131, 20), new b(12, "XMSS_SHAKE_20_512"));
        c = Collections.unmodifiableMap(map);
    }

    public b(int i3, String str) {
        this.f36622a = i3;
        this.f36623b = str;
    }

    public static String a(String str, int i3, int i10, int i11, int i12) {
        return str + "-" + i3 + "-" + i10 + "-" + i11 + "-" + i12;
    }

    public final String toString() {
        return this.f36623b;
    }
}
