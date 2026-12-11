package p160m7;

import com.bumptech.glide.e;
import com.th3rdwave.safeareacontext.g;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f35890e;

    @Override // com.bumptech.glide.e
    public final byte[] a() {
        byte[] bArr = this.f35890e;
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 2];
        int i3 = this.f35889d;
        bArr2[0] = (byte) (i3 & 255);
        bArr2[1] = (byte) (i3 >> 8);
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 2, length);
        }
        return bArr2;
    }

    @Override // com.bumptech.glide.e
    public final int d() {
        return 1555;
    }

    @Override // com.bumptech.glide.e
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("CheckPubKeyHashReq(0x%04X) {", 1555));
        Locale locale = Locale.US;
        sb2.append("\n\tnumber=" + this.f35889d + ", keys=" + g.d(this.f35890e));
        sb2.append("\n}");
        return sb2.toString();
    }
}
