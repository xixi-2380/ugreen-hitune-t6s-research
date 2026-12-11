package org.bouncycastle.pqc.crypto.xmss;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f36642b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36643a;

    static {
        HashMap map = new HashMap();
        map.put(a(32, 67, MessageDigestAlgorithms.SHA_256), new j(16777217, "WOTSP_SHA2-256_W16"));
        map.put(a(64, 131, MessageDigestAlgorithms.SHA_512), new j(33554434, "WOTSP_SHA2-512_W16"));
        map.put(a(32, 67, "SHAKE128"), new j(50331651, "WOTSP_SHAKE128_W16"));
        map.put(a(64, 131, "SHAKE256"), new j(67108868, "WOTSP_SHAKE256_W16"));
        f36642b = Collections.unmodifiableMap(map);
    }

    public j(int i3, String str) {
        this.f36643a = str;
    }

    public static String a(int i3, int i10, String str) {
        return str + "-" + i3 + "-16-" + i10;
    }

    public final String toString() {
        return this.f36643a;
    }
}
