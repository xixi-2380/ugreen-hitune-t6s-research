package p099h7;

import com.th3rdwave.safeareacontext.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f30814b;
    public final byte[] c;

    public b(int i3, byte[] bArr) {
        this.f30813a = i3;
        this.f30814b = bArr;
        byte[] bArr2 = new byte[34];
        this.c = bArr2;
        bArr2[0] = (byte) (i3 & 255);
        bArr2[1] = (byte) ((i3 >> 8) & 255);
        if (bArr.length >= 32) {
            System.arraycopy(bArr, 0, bArr2, 2, 32);
        }
    }

    public final String toString() {
        return String.format("imageId=0x%04X, sha256=%s", Integer.valueOf(this.f30813a), g.d(this.f30814b));
    }
}
