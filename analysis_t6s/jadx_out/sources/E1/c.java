package E1;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f1174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f1175b;

    public c(int[] iArr, float[] fArr) {
        this.f1174a = fArr;
        this.f1175b = iArr;
    }

    public final void a(c cVar) {
        int i3 = 0;
        while (true) {
            int[] iArr = cVar.f1175b;
            if (i3 >= iArr.length) {
                return;
            }
            this.f1174a[i3] = cVar.f1174a[i3];
            this.f1175b[i3] = iArr[i3];
            i3++;
        }
    }

    public final c b(float[] fArr) {
        int iS;
        int[] iArr = new int[fArr.length];
        for (int i3 = 0; i3 < fArr.length; i3++) {
            float f10 = fArr[i3];
            float[] fArr2 = this.f1174a;
            int iBinarySearch = Arrays.binarySearch(fArr2, f10);
            int[] iArr2 = this.f1175b;
            if (iBinarySearch >= 0) {
                iS = iArr2[iBinarySearch];
            } else {
                int i10 = -(iBinarySearch + 1);
                if (i10 == 0) {
                    iS = iArr2[0];
                } else if (i10 == iArr2.length - 1) {
                    iS = iArr2[iArr2.length - 1];
                } else {
                    int i11 = i10 - 1;
                    float f11 = fArr2[i11];
                    iS = com.ugreen.unisdk.h6magic.custom.ota.a.s(iArr2[i11], (f10 - f11) / (fArr2[i10] - f11), iArr2[i10]);
                }
            }
            iArr[i3] = iS;
        }
        return new c(iArr, fArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (Arrays.equals(this.f1174a, cVar.f1174a) && Arrays.equals(this.f1175b, cVar.f1175b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f1175b) + (Arrays.hashCode(this.f1174a) * 31);
    }
}
