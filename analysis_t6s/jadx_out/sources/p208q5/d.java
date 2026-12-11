package p208q5;

import com.google.zxing.NotFoundException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f37412e = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dc.d f37413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f37414b = f37412e;
    public final int[] c = new int[32];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f37415d;

    public d(Dc.d dVar) {
        this.f37413a = dVar;
    }

    public static int a(int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i3 = 0;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = iArr[i12];
            if (i13 > i3) {
                i11 = i12;
                i3 = i13;
            }
            if (i13 > i10) {
                i10 = i13;
            }
        }
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = i16 - i11;
            int i18 = iArr[i16] * i17 * i17;
            if (i18 > i15) {
                i14 = i16;
                i15 = i18;
            }
        }
        if (i11 <= i14) {
            int i19 = i11;
            i11 = i14;
            i14 = i19;
        }
        if (i11 - i14 <= length / 16) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i20 = i11 - 1;
        int i21 = -1;
        int i22 = i20;
        while (i20 > i14) {
            int i23 = i20 - i14;
            int i24 = (i10 - iArr[i20]) * (i11 - i20) * i23 * i23;
            if (i24 > i21) {
                i22 = i20;
                i21 = i24;
            }
            i20--;
        }
        return i22 << 3;
    }
}
