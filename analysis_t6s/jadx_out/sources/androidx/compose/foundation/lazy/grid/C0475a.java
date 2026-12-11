package androidx.compose.foundation.lazy.grid;

import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0475a implements InterfaceC0476b {
    public final ArrayList a(int i3, int i10) {
        int i11 = i3 - (2 * i10);
        int i12 = i11 / 3;
        int i13 = i11 % 3;
        ArrayList arrayList = new ArrayList(3);
        int i14 = 0;
        while (i14 < 3) {
            arrayList.add(Integer.valueOf((i14 < i13 ? 1 : 0) + i12));
            i14++;
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        return obj instanceof C0475a;
    }

    public final int hashCode() {
        return -3;
    }
}
