package g6;

import Nb.x;
import com.polidea.rxandroidble3.exceptions.BleScanException;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f30605d = TimeUnit.SECONDS.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f30606a = new long[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f30607b;
    public final x c;

    public k(j jVar, x xVar) {
        this.f30607b = jVar;
        this.c = xVar;
    }

    @Override // g6.i
    public final void a(boolean z10) {
        long[] jArr;
        this.f30607b.a(z10);
        long j = Long.MAX_VALUE;
        int i3 = -1;
        int i10 = 0;
        while (true) {
            jArr = this.f30606a;
            if (i10 >= 5) {
                break;
            }
            long j2 = jArr[i10];
            if (j2 < j) {
                i3 = i10;
                j = j2;
            }
            i10++;
        }
        long j3 = jArr[i3];
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.c.getClass();
        long jA = x.a(timeUnit);
        long j9 = jA - j3;
        long j10 = f30605d;
        if (j9 < j10) {
            throw new BleScanException(2147483646, new Date(j3 + j10));
        }
        jArr[i3] = jA;
    }
}
