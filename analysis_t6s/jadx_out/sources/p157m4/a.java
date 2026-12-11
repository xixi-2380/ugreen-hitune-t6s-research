package p157m4;

import C4.AbstractC0166a;
import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri[] f35857b;
    public final int[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f35858d;

    public a(int i3, int[] iArr, Uri[] uriArr, long[] jArr) {
        AbstractC0166a.e(iArr.length == uriArr.length);
        this.f35856a = i3;
        this.c = iArr;
        this.f35857b = uriArr;
        this.f35858d = jArr;
    }

    public final int a(int i3) {
        int i10;
        int i11 = i3 + 1;
        while (true) {
            int[] iArr = this.c;
            if (i11 >= iArr.length || (i10 = iArr[i11]) == 0 || i10 == 1) {
                break;
            }
            i11++;
        }
        return i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f35856a == aVar.f35856a && Arrays.equals(this.f35857b, aVar.f35857b) && Arrays.equals(this.c, aVar.c) && Arrays.equals(this.f35858d, aVar.f35858d);
    }

    public final int hashCode() {
        int i3 = (int) 0;
        return (((Arrays.hashCode(this.f35858d) + ((Arrays.hashCode(this.c) + (((((this.f35856a * 31) + i3) * 31) + Arrays.hashCode(this.f35857b)) * 31)) * 31)) * 31) + i3) * 31;
    }
}
