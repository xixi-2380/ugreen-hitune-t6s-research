package p075f7;

import androidx.media3.common.d;
import com.bumptech.glide.e;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.zxing.datamatrix.decoder.a f30387d;

    @Override // com.bumptech.glide.e
    public final byte[] a() {
        byte[] bArrA = this.f30387d.a();
        byte[] bArr = new byte[bArrA.length + 1];
        bArr[0] = (byte) 15;
        System.arraycopy(bArrA, 0, bArr, 1, bArrA.length);
        return bArr;
    }

    @Override // com.bumptech.glide.e
    public final int d() {
        return 15;
    }

    @Override // com.bumptech.glide.e
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("CheckSha256Req(0x%02X) {", 15));
        com.google.zxing.datamatrix.decoder.a aVar = this.f30387d;
        if (aVar != null) {
            Locale locale = Locale.US;
            d.A("\n\tsha256=", aVar.toString(), sb2);
        }
        sb2.append("\n}");
        return sb2.toString();
    }
}
