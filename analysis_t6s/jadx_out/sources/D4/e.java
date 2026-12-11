package D4;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f832b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean[] f836g = new boolean[15];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f837h;

    public final boolean a() {
        return this.f833d > 15 && this.f837h == 0;
    }

    public final void b(long j) {
        long j2 = this.f833d;
        if (j2 == 0) {
            this.f831a = j;
        } else if (j2 == 1) {
            long j3 = j - this.f831a;
            this.f832b = j3;
            this.f835f = j3;
            this.f834e = 1L;
        } else {
            long j9 = j - this.c;
            int i3 = (int) (j2 % 15);
            long jAbs = Math.abs(j9 - this.f832b);
            boolean[] zArr = this.f836g;
            if (jAbs <= 1000000) {
                this.f834e++;
                this.f835f += j9;
                if (zArr[i3]) {
                    zArr[i3] = false;
                    this.f837h--;
                }
            } else if (!zArr[i3]) {
                zArr[i3] = true;
                this.f837h++;
            }
        }
        this.f833d++;
        this.c = j;
    }

    public final void c() {
        this.f833d = 0L;
        this.f834e = 0L;
        this.f835f = 0L;
        this.f837h = 0;
        Arrays.fill(this.f836g, false);
    }
}
