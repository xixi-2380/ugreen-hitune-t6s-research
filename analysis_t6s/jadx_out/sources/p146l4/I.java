package p146l4;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Random f35547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f35548b;
    public final int[] c;

    public I() {
        this(new Random());
    }

    public final I a(int i3) {
        int[] iArr;
        Random random;
        int[] iArr2 = new int[i3];
        int[] iArr3 = new int[i3];
        int i10 = 0;
        while (true) {
            iArr = this.f35548b;
            random = this.f35547a;
            if (i10 >= i3) {
                break;
            }
            iArr2[i10] = random.nextInt(iArr.length + 1);
            int i11 = i10 + 1;
            int iNextInt = random.nextInt(i11);
            iArr3[i10] = iArr3[iNextInt];
            iArr3[iNextInt] = i10;
            i10 = i11;
        }
        Arrays.sort(iArr2);
        int[] iArr4 = new int[iArr.length + i3];
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < iArr.length + i3; i14++) {
            if (i12 >= i3 || i13 != iArr2[i12]) {
                int i15 = i13 + 1;
                int i16 = iArr[i13];
                iArr4[i14] = i16;
                if (i16 >= 0) {
                    iArr4[i14] = i16 + i3;
                }
                i13 = i15;
            } else {
                iArr4[i14] = iArr3[i12];
                i12++;
            }
        }
        return new I(iArr4, new Random(random.nextLong()));
    }

    public I(int[] iArr, Random random) {
        this.f35548b = iArr;
        this.f35547a = random;
        this.c = new int[iArr.length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            this.c[iArr[i3]] = i3;
        }
    }

    public I(Random random) {
        this(new int[0], random);
    }
}
