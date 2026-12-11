package C4;

import android.os.SystemClock;
import com.google.android.exoplayer2.AbstractC1137f;
import com.google.android.exoplayer2.O;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class z implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f659b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f661e;

    public z(long j, int i3) {
        this.f658a = j;
        this.f659b = j + ((long) i3);
    }

    public void a(long j) {
        this.f658a = j;
        if (this.c) {
            ((A) this.f660d).getClass();
            this.f659b = SystemClock.elapsedRealtime();
        }
    }

    @Override // C4.o
    public O b() {
        return (O) this.f661e;
    }

    @Override // C4.o
    public long c() {
        long j = this.f658a;
        if (!this.c) {
            return j;
        }
        ((A) this.f660d).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f659b;
        O o3 = (O) this.f661e;
        return (o3.f20690a == 1.0f ? AbstractC1137f.b(jElapsedRealtime) : jElapsedRealtime * ((long) o3.c)) + j;
    }

    @Override // C4.o
    public void d(O o3) {
        if (this.c) {
            a(c());
        }
        this.f661e = o3;
    }

    public void e() {
        if (this.c) {
            return;
        }
        ((A) this.f660d).getClass();
        this.f659b = SystemClock.elapsedRealtime();
        this.c = true;
    }
}
