package p090gd;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f30686a = new d(new f(0));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f30687b = new d(new f(1));
    public static final d c = new d(new f(2));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f30688d = new d(new f(3));

    public static /* synthetic */ String b(String str) {
        return new String(Base64.getDecoder().decode(str), StandardCharsets.ISO_8859_1);
    }
}
