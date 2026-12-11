package p160m7;

import com.bumptech.glide.e;
import com.google.android.exoplayer2.AbstractC1141j;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35888e;

    @Override // com.bumptech.glide.e
    public final byte[] a() {
        int i3 = this.f35887d;
        int i10 = this.f35888e;
        return new byte[]{(byte) (i3 & 255), (byte) (i3 >> 8), (byte) (i10 & 255), (byte) ((i10 >> 8) & 255)};
    }

    @Override // com.bumptech.glide.e
    public final int d() {
        return 1544;
    }

    @Override // com.bumptech.glide.e
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("BufferCheckReq(0x%04X) {", 1544));
        return AbstractC1141j.r(Locale.US, "\n\tbufferSize=%d, crc16=0x%02X", new Object[]{Integer.valueOf(this.f35887d), Integer.valueOf(this.f35888e)}, sb2, "\n}");
    }
}
