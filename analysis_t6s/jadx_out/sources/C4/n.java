package C4;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f617b = new long[32];

    public void a(long j) {
        int i3 = this.f616a;
        long[] jArr = this.f617b;
        if (i3 == jArr.length) {
            this.f617b = Arrays.copyOf(jArr, i3 * 2);
        }
        long[] jArr2 = this.f617b;
        int i10 = this.f616a;
        this.f616a = i10 + 1;
        jArr2[i10] = j;
    }

    public void b(long j) {
        int i3 = this.f616a;
        for (int i10 = 0; i10 < i3; i10++) {
            if (this.f617b[i10] == j) {
                return;
            }
        }
        int i11 = this.f616a;
        long[] jArr = this.f617b;
        if (i11 >= jArr.length) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i11 + 1, jArr.length * 2));
            kotlin.jvm.internal.h.f(jArrCopyOf, "copyOf(this, newSize)");
            this.f617b = jArrCopyOf;
        }
        this.f617b[i11] = j;
        if (i11 >= this.f616a) {
            this.f616a = i11 + 1;
        }
    }

    public long c(int i3) {
        if (i3 >= 0 && i3 < this.f616a) {
            return this.f617b[i3];
        }
        int i10 = this.f616a;
        StringBuilder sb2 = new StringBuilder(46);
        sb2.append("Invalid index ");
        sb2.append(i3);
        sb2.append(", size is ");
        sb2.append(i10);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    public void d(int i3) {
        int i10 = this.f616a;
        if (i3 < i10) {
            int i11 = i10 - 1;
            while (i3 < i11) {
                long[] jArr = this.f617b;
                int i12 = i3 + 1;
                jArr[i3] = jArr[i12];
                i3 = i12;
            }
            this.f616a--;
        }
    }
}
