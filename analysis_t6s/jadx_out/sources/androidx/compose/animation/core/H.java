package androidx.compose.animation.core;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class H implements InterfaceC0390s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f8151a;

    public H(G g3) {
        this.f8151a = g3;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0070 A[LOOP:0: B:5:0x0017->B:17:0x0070, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0073 A[EDGE_INSN: B:21:0x0073->B:18:0x0073 BREAK  A[LOOP:0: B:5:0x0017->B:17:0x0070], SYNTHETIC] */
    @Override // androidx.compose.animation.core.InterfaceC0390s, androidx.compose.animation.core.InterfaceC0379g
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final C4.u a(Z z10) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        G g3 = this.f8151a;
        androidx.collection.p pVar = g3.f8150b;
        int[] iArr = pVar.f8073b;
        Object[] objArr = pVar.c;
        long[] jArr = pVar.f8072a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i10 = 8;
                    int i11 = 8 - ((~(i3 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((255 & j) < 128) {
                            int i13 = (i3 << 3) + i12;
                            int i14 = iArr[i13];
                            F f10 = (F) objArr[i13];
                            linkedHashMap.put(Integer.valueOf(i14), new Pair(((a0) z10).f8211a.invoke(f10.f8147a), f10.f8148b));
                        }
                        j >>= i10;
                        i12++;
                        i10 = i10;
                    }
                    if (i11 != i10) {
                        break;
                    }
                    if (i3 != length) {
                        break;
                    }
                    i3++;
                }
            }
        }
        return new C4.u(linkedHashMap, g3.f8149a);
    }
}
