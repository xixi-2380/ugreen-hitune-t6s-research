package R3;

import C4.G;
import com.google.android.exoplayer2.AbstractC1141j;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f4455b;
    public final long[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f4456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f4457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4458f;

    public f(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f4455b = iArr;
        this.c = jArr;
        this.f4456d = jArr2;
        this.f4457e = jArr3;
        int length = iArr.length;
        this.f4454a = length;
        if (length > 0) {
            this.f4458f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f4458f = 0L;
        }
    }

    @Override // R3.s
    public final r c(long j) {
        long[] jArr = this.f4457e;
        int iD = G.d(jArr, j, true);
        long j2 = jArr[iD];
        long[] jArr2 = this.c;
        t tVar = new t(j2, jArr2[iD]);
        if (j2 >= j || iD == this.f4454a - 1) {
            return new r(tVar, tVar);
        }
        int i3 = iD + 1;
        return new r(tVar, new t(jArr[i3], jArr2[i3]));
    }

    @Override // R3.s
    public final boolean e() {
        return true;
    }

    @Override // R3.s
    public final long i() {
        return this.f4458f;
    }

    public final String toString() {
        String string = Arrays.toString(this.f4455b);
        String string2 = Arrays.toString(this.c);
        String string3 = Arrays.toString(this.f4457e);
        String string4 = Arrays.toString(this.f4456d);
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(AbstractC1141j.b(AbstractC1141j.b(AbstractC1141j.b(71, string), string2), string3), string4));
        sb2.append("ChunkIndex(length=");
        sb2.append(this.f4454a);
        sb2.append(", sizes=");
        sb2.append(string);
        D0.c.C(sb2, ", offsets=", string2, ", timeUs=", string3);
        return androidx.compose.foundation.text.o.u(sb2, ", durationsUs=", string4, ")");
    }
}
