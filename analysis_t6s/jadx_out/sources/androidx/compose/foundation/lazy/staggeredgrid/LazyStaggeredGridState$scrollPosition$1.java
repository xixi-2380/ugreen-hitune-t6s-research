package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.appcompat.widget.d1;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class LazyStaggeredGridState$scrollPosition$1 extends FunctionReferenceImpl implements Function2 {
    public LazyStaggeredGridState$scrollPosition$1(Object obj) {
        super(2, obj, r.class, "fillNearestIndices", "fillNearestIndices(II)[I", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).intValue(), ((Number) obj2).intValue());
    }

    public final int[] invoke(int i3, int i10) {
        int iMin;
        r rVar = (r) this.receiver;
        B5.b bVar = rVar.c;
        int[] iArr = new int[i10];
        org.bouncycastle.jcajce.util.a aVar = rVar.f9065o;
        if (aVar != null) {
            if (i3 >= 0) {
                B5.b bVar2 = (B5.b) aVar.f36565b;
                if (i3 < bVar2.f319a) {
                    androidx.compose.foundation.lazy.layout.q qVar = bVar2.i(i3).c;
                    throw new ClassCastException();
                }
            } else {
                aVar.getClass();
            }
        }
        int i11 = i3 + i10;
        kotlin.collections.o oVar = (kotlin.collections.o) bVar.c;
        int i12 = bVar.f319a;
        int i13 = i11 - i12;
        if (i13 < 0 || i13 >= 131072) {
            int iMax = Math.max(i11 - (((int[]) bVar.f320b).length / 2), 0);
            bVar.f319a = iMax;
            int i14 = iMax - i12;
            if (i14 >= 0) {
                int[] iArr2 = (int[]) bVar.f320b;
                if (i14 < iArr2.length) {
                    kotlin.collections.p.f0(0, i14, iArr2, iArr2, iArr2.length);
                }
                int[] iArr3 = (int[]) bVar.f320b;
                Arrays.fill(iArr3, Math.max(0, iArr3.length - i14), ((int[]) bVar.f320b).length, 0);
            } else {
                int i15 = -i14;
                int[] iArr4 = (int[]) bVar.f320b;
                if (iArr4.length + i15 < 131072) {
                    bVar.g(iArr4.length + i15 + 1, i15);
                } else {
                    if (i15 < iArr4.length) {
                        kotlin.collections.p.f0(i15, 0, iArr4, iArr4, iArr4.length - i15);
                    }
                    int[] iArr5 = (int[]) bVar.f320b;
                    Arrays.fill(iArr5, 0, Math.min(iArr5.length, i15), 0);
                }
            }
        } else {
            bVar.g(i13 + 1, 0);
        }
        if (!oVar.isEmpty()) {
            throw null;
        }
        if (!oVar.isEmpty()) {
            throw null;
        }
        int iM = bVar.m(i3);
        if (iM == -2 || iM == -1) {
            iMin = 0;
        } else {
            if (iM < 0) {
                throw new IllegalArgumentException(d1.m(iM, "Expected positive lane number, got ", " instead.").toString());
            }
            iMin = Math.min(iM, i10);
        }
        int i16 = i3;
        for (int i17 = iMin - 1; -1 < i17; i17--) {
            do {
                i16--;
                if (-1 >= i16) {
                    i16 = -1;
                    break;
                }
            } while (!bVar.d(i16, i17));
            iArr[i17] = i16;
            if (i16 == -1) {
                kotlin.collections.p.q0(iArr, -1, i17, 2);
                break;
            }
        }
        iArr[iMin] = i3;
        while (true) {
            iMin++;
            if (iMin >= i10) {
                return iArr;
            }
            i3++;
            int length = bVar.f319a + ((int[]) bVar.f320b).length;
            while (true) {
                if (i3 >= length) {
                    i3 = bVar.f319a + ((int[]) bVar.f320b).length;
                    break;
                }
                if (bVar.d(i3, iMin)) {
                    break;
                }
                i3++;
            }
            iArr[iMin] = i3;
        }
    }
}
