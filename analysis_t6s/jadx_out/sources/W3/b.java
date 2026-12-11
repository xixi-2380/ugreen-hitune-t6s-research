package W3;

import R3.k;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f5440a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f5441b = new ArrayDeque();
    public final f c = new f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public org.bouncycastle.jcajce.util.a f5442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f5445g;

    public final long a(k kVar, int i3) {
        byte[] bArr = this.f5440a;
        kVar.readFully(bArr, 0, i3);
        long j = 0;
        for (int i10 = 0; i10 < i3; i10++) {
            j = (j << 8) | ((long) (bArr[i10] & 255));
        }
        return j;
    }
}
