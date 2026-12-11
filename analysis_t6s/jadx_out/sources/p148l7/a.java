package p148l7;

import com.bumptech.glide.e;
import com.google.android.exoplayer2.AbstractC1141j;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f35642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35643e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i3) {
        super(8);
        this.f35642d = i3;
    }

    @Override // com.bumptech.glide.e
    public final byte[] a() {
        switch (this.f35642d) {
            case 0:
                int i3 = this.f35643e;
                return new byte[]{(byte) (i3 & 255), (byte) ((i3 >> 8) & 255)};
            default:
                int i10 = this.f35643e;
                return new byte[]{(byte) (i10 & 255), (byte) ((i10 >> 8) & 255)};
        }
    }

    @Override // com.bumptech.glide.e
    public final int d() {
        switch (this.f35642d) {
        }
        return 1545;
    }

    @Override // com.bumptech.glide.e
    public final String toString() {
        switch (this.f35642d) {
            case 0:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(String.format("GeTargetImageInfoReq(0x%04X) {", 1545));
                return AbstractC1141j.r(Locale.US, "\n\timageId=0x%02X", new Object[]{Integer.valueOf(this.f35643e)}, sb2, "\n}");
            default:
                StringBuilder sb3 = new StringBuilder();
                sb3.append(String.format("GeTargetImageInfoReq(0x%04X) {", 1545));
                return AbstractC1141j.r(Locale.US, "\n\timageId=0x%02X", new Object[]{Integer.valueOf(this.f35643e)}, sb3, "\n}");
        }
    }
}
