package Y3;

import C4.AbstractC0166a;
import R3.u;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6155b;
    public final u c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f6157e;

    public r(boolean z10, String str, int i3, byte[] bArr, int i10, int i11, byte[] bArr2) {
        byte b10 = 0;
        int i12 = 1;
        AbstractC0166a.e((i3 == 0) ^ (bArr2 == null));
        this.f6154a = z10;
        this.f6155b = str;
        this.f6156d = i3;
        this.f6157e = bArr2;
        if (str != null) {
            switch (str.hashCode()) {
                case 3046605:
                    if (!str.equals("cbc1")) {
                        b10 = -1;
                    }
                    break;
                case 3046671:
                    b10 = !str.equals("cbcs") ? (byte) -1 : (byte) 1;
                    break;
                case 3049879:
                    b10 = !str.equals("cenc") ? (byte) -1 : (byte) 2;
                    break;
                case 3049895:
                    b10 = !str.equals("cens") ? (byte) -1 : (byte) 3;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                case 1:
                    i12 = 2;
                    break;
                case 2:
                case 3:
                    break;
                default:
                    StringBuilder sb2 = new StringBuilder(str.length() + 68);
                    sb2.append("Unsupported protection scheme type '");
                    sb2.append(str);
                    sb2.append("'. Assuming AES-CTR crypto mode.");
                    Log.w("TrackEncryptionBox", sb2.toString());
                    break;
            }
        }
        this.c = new u(i12, i10, i11, bArr);
    }
}
