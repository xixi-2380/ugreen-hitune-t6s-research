package p157m4;

import C4.G;
import D0.c;
import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final b c = new b(new a[0]);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f35859d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a[] f35861b;

    static {
        int iMax = Math.max(0, 0);
        int[] iArrCopyOf = Arrays.copyOf(new int[0], iMax);
        Arrays.fill(iArrCopyOf, 0, iMax, 0);
        int iMax2 = Math.max(0, 0);
        long[] jArrCopyOf = Arrays.copyOf(new long[0], iMax2);
        Arrays.fill(jArrCopyOf, 0, iMax2, -9223372036854775807L);
        f35859d = new a(0, iArrCopyOf, (Uri[]) Arrays.copyOf(new Uri[0], 0), jArrCopyOf);
    }

    public b(a[] aVarArr) {
        this.f35860a = aVarArr.length;
        this.f35861b = aVarArr;
    }

    public final a a(int i3) {
        return i3 < 0 ? f35859d : this.f35861b[i3];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        int i3 = G.f575a;
        return this.f35860a == bVar.f35860a && Arrays.equals(this.f35861b, bVar.f35861b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f35861b) + (((((this.f35860a * 961) + ((int) 0)) * 31) + ((int) (-9223372036854775807L))) * 961);
    }

    public final String toString() {
        return c.k("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[", "])");
    }
}
