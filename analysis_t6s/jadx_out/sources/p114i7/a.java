package p114i7;

import com.bumptech.glide.e;
import com.google.android.exoplayer2.AbstractC1141j;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31116f;

    @Override // com.bumptech.glide.e
    public final byte[] a() {
        int i3 = this.f31114d;
        return new byte[]{(byte) (i3 & 255), (byte) ((i3 >> 8) & 255), (byte) (this.f31115e & 255), (byte) (this.f31116f & 255)};
    }

    @Override // com.bumptech.glide.e
    public final int d() {
        return 1556;
    }

    @Override // com.bumptech.glide.e
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("ReportImageNumberCmd(0x%04X) {", 1556));
        return AbstractC1141j.r(Locale.US, "\n\t%d/%d imageId=0x%04X", new Object[]{Integer.valueOf(this.f31115e), Integer.valueOf(this.f31116f), Integer.valueOf(this.f31114d)}, sb2, "\n}");
    }
}
