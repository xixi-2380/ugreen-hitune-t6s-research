package p301z4;

import A4.f;
import C4.AbstractC0166a;
import com.google.android.exoplayer2.C1155y;
import com.google.common.collect.C1196c1;
import java.util.ArrayList;
import java.util.Arrays;
import p146l4.K;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f39493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39494b;
    public final int[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1155y[] f39495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f39496e;

    public b(K k, int[] iArr) {
        AbstractC0166a.i(iArr.length > 0);
        k.getClass();
        C1155y[] c1155yArr = k.f35555b;
        this.f39493a = k;
        int length = iArr.length;
        this.f39494b = length;
        this.f39495d = new C1155y[length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            this.f39495d[i3] = c1155yArr[iArr[i3]];
        }
        Arrays.sort(this.f39495d, new f(19));
        this.c = new int[this.f39494b];
        int i10 = 0;
        while (true) {
            int i11 = this.f39494b;
            if (i10 >= i11) {
                long[] jArr = new long[i11];
                return;
            }
            int[] iArr2 = this.c;
            C1155y c1155y = this.f39495d[i10];
            int i12 = 0;
            while (true) {
                if (i12 >= c1155yArr.length) {
                    i12 = -1;
                    break;
                } else if (c1155y == c1155yArr[i12]) {
                    break;
                } else {
                    i12++;
                }
            }
            iArr2[i10] = i12;
            i10++;
        }
    }

    public static void a(ArrayList arrayList, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            C1196c1 c1196c1 = (C1196c1) arrayList.get(i3);
            if (c1196c1 != null) {
                c1196c1.d(new a(j, jArr[i3]));
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f39493a == bVar.f39493a && Arrays.equals(this.c, bVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f39496e == 0) {
            this.f39496e = Arrays.hashCode(this.c) + (System.identityHashCode(this.f39493a) * 31);
        }
        return this.f39496e;
    }
}
