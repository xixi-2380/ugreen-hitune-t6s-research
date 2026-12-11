package org.bouncycastle.pqc.crypto.xmss;

import androidx.appcompat.widget.d1;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import p167n.B;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public static final Map c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36621b;

    static {
        HashMap map = new HashMap();
        B.j(1, "XMSSMT_SHA2_20/2_256", map, a(32, MessageDigestAlgorithms.SHA_256, 16, 67, 20, 2));
        B.j(2, "XMSSMT_SHA2_20/4_256", map, a(32, MessageDigestAlgorithms.SHA_256, 16, 67, 20, 4));
        B.j(3, "XMSSMT_SHA2_40/2_256", map, a(32, MessageDigestAlgorithms.SHA_256, 16, 67, 40, 2));
        B.j(4, "XMSSMT_SHA2_40/4_256", map, a(32, MessageDigestAlgorithms.SHA_256, 16, 67, 40, 2));
        B.j(5, "XMSSMT_SHA2_40/8_256", map, a(32, MessageDigestAlgorithms.SHA_256, 16, 67, 40, 4));
        B.j(6, "XMSSMT_SHA2_60/3_256", map, a(32, MessageDigestAlgorithms.SHA_256, 16, 67, 60, 8));
        B.j(7, "XMSSMT_SHA2_60/6_256", map, a(32, MessageDigestAlgorithms.SHA_256, 16, 67, 60, 6));
        B.j(8, "XMSSMT_SHA2_60/12_256", map, a(32, MessageDigestAlgorithms.SHA_256, 16, 67, 60, 12));
        B.j(9, "XMSSMT_SHA2_20/2_512", map, a(64, MessageDigestAlgorithms.SHA_512, 16, 131, 20, 2));
        B.j(10, "XMSSMT_SHA2_20/4_512", map, a(64, MessageDigestAlgorithms.SHA_512, 16, 131, 20, 4));
        B.j(11, "XMSSMT_SHA2_40/2_512", map, a(64, MessageDigestAlgorithms.SHA_512, 16, 131, 40, 2));
        B.j(12, "XMSSMT_SHA2_40/4_512", map, a(64, MessageDigestAlgorithms.SHA_512, 16, 131, 40, 4));
        B.j(13, "XMSSMT_SHA2_40/8_512", map, a(64, MessageDigestAlgorithms.SHA_512, 16, 131, 40, 8));
        B.j(14, "XMSSMT_SHA2_60/3_512", map, a(64, MessageDigestAlgorithms.SHA_512, 16, 131, 60, 3));
        B.j(15, "XMSSMT_SHA2_60/6_512", map, a(64, MessageDigestAlgorithms.SHA_512, 16, 131, 60, 6));
        B.j(16, "XMSSMT_SHA2_60/12_512", map, a(64, MessageDigestAlgorithms.SHA_512, 16, 131, 60, 12));
        B.j(17, "XMSSMT_SHAKE_20/2_256", map, a(32, "SHAKE128", 16, 67, 20, 2));
        B.j(18, "XMSSMT_SHAKE_20/4_256", map, a(32, "SHAKE128", 16, 67, 20, 4));
        B.j(19, "XMSSMT_SHAKE_40/2_256", map, a(32, "SHAKE128", 16, 67, 40, 2));
        B.j(20, "XMSSMT_SHAKE_40/4_256", map, a(32, "SHAKE128", 16, 67, 40, 4));
        B.j(21, "XMSSMT_SHAKE_40/8_256", map, a(32, "SHAKE128", 16, 67, 40, 8));
        B.j(22, "XMSSMT_SHAKE_60/3_256", map, a(32, "SHAKE128", 16, 67, 60, 3));
        B.j(23, "XMSSMT_SHAKE_60/6_256", map, a(32, "SHAKE128", 16, 67, 60, 6));
        B.j(24, "XMSSMT_SHAKE_60/12_256", map, a(32, "SHAKE128", 16, 67, 60, 12));
        B.j(25, "XMSSMT_SHAKE_20/2_512", map, a(64, "SHAKE256", 16, 131, 20, 2));
        B.j(26, "XMSSMT_SHAKE_20/4_512", map, a(64, "SHAKE256", 16, 131, 20, 4));
        B.j(27, "XMSSMT_SHAKE_40/2_512", map, a(64, "SHAKE256", 16, 131, 40, 2));
        B.j(28, "XMSSMT_SHAKE_40/4_512", map, a(64, "SHAKE256", 16, 131, 40, 4));
        B.j(29, "XMSSMT_SHAKE_40/8_512", map, a(64, "SHAKE256", 16, 131, 40, 8));
        B.j(30, "XMSSMT_SHAKE_60/3_512", map, a(64, "SHAKE256", 16, 131, 60, 3));
        B.j(31, "XMSSMT_SHAKE_60/6_512", map, a(64, "SHAKE256", 16, 131, 60, 6));
        map.put(a(64, "SHAKE256", 16, 131, 60, 12), new a(32, "XMSSMT_SHAKE_60/12_512"));
        c = Collections.unmodifiableMap(map);
    }

    public a(int i3, String str) {
        this.f36620a = i3;
        this.f36621b = str;
    }

    public static String a(int i3, String str, int i10, int i11, int i12, int i13) {
        if (str == null) {
            throw new NullPointerException("algorithmName == null");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("-");
        sb2.append(i3);
        sb2.append("-");
        sb2.append(i10);
        sb2.append("-");
        sb2.append(i11);
        sb2.append("-");
        sb2.append(i12);
        return d1.r(sb2, i13, "-");
    }

    public final String toString() {
        return this.f36621b;
    }
}
