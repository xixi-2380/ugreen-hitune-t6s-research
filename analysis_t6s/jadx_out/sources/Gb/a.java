package Gb;

import C4.AbstractC0166a;
import R3.k;
import R3.l;
import R3.s;
import R3.v;
import V3.c;
import android.os.SystemClock;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements k, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2323b;
    public Object c;

    public /* synthetic */ a(long j, int i3, Object obj) {
        this.f2322a = i3;
        this.f2323b = j;
        this.c = obj;
    }

    @Override // R3.k
    public void a(int i3, int i10, byte[] bArr) {
        ((k) this.c).a(i3, i10, bArr);
    }

    @Override // R3.k
    public int c(int i3, int i10, byte[] bArr) {
        return ((k) this.c).c(i3, i10, bArr);
    }

    @Override // R3.k
    public boolean d(byte[] bArr, int i3, int i10, boolean z10) {
        return ((k) this.c).d(bArr, 0, i10, z10);
    }

    @Override // R3.k
    public void f() {
        ((k) this.c).f();
    }

    @Override // R3.k
    public boolean g(byte[] bArr, int i3, int i10, boolean z10) {
        return ((k) this.c).g(bArr, 0, i10, z10);
    }

    @Override // R3.k
    public long getLength() {
        return ((k) this.c).getLength() - this.f2323b;
    }

    @Override // R3.k
    public long getPosition() {
        return ((k) this.c).getPosition() - this.f2323b;
    }

    @Override // R3.k
    public long i() {
        return ((k) this.c).i() - this.f2323b;
    }

    @Override // R3.k
    public void j(int i3) {
        ((k) this.c).j(i3);
    }

    @Override // R3.l
    public void k() {
        ((l) this.c).k();
    }

    @Override // R3.l
    public void l(s sVar) {
        ((l) this.c).l(new c(this, sVar));
    }

    @Override // R3.k
    public void m(int i3) {
        ((k) this.c).m(i3);
    }

    @Override // R3.l
    public v n(int i3, int i10) {
        return ((l) this.c).n(i3, i10);
    }

    @Override // R3.k
    public int o() {
        return ((k) this.c).o();
    }

    public void p(int i3) {
        if (i3 < 64) {
            this.f2323b &= ~(1 << i3);
            return;
        }
        a aVar = (a) this.c;
        if (aVar != null) {
            aVar.p(i3 - 64);
        }
    }

    public int q(int i3) {
        a aVar = (a) this.c;
        if (aVar == null) {
            return i3 >= 64 ? Long.bitCount(this.f2323b) : Long.bitCount(this.f2323b & ((1 << i3) - 1));
        }
        if (i3 < 64) {
            return Long.bitCount(this.f2323b & ((1 << i3) - 1));
        }
        return Long.bitCount(this.f2323b) + aVar.q(i3 - 64);
    }

    public void r() {
        if (((a) this.c) == null) {
            this.c = new a(5);
        }
    }

    @Override // B4.i
    public int read(byte[] bArr, int i3, int i10) {
        return ((k) this.c).read(bArr, i3, i10);
    }

    @Override // R3.k
    public void readFully(byte[] bArr, int i3, int i10) {
        ((k) this.c).readFully(bArr, i3, i10);
    }

    public boolean s(int i3) {
        if (i3 < 64) {
            return (this.f2323b & (1 << i3)) != 0;
        }
        r();
        return ((a) this.c).s(i3 - 64);
    }

    public void t(int i3, boolean z10) {
        if (i3 >= 64) {
            r();
            ((a) this.c).t(i3 - 64, z10);
            return;
        }
        long j = this.f2323b;
        boolean z11 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i3) - 1;
        this.f2323b = ((j & (~j2)) << 1) | (j & j2);
        if (z10) {
            w(i3);
        } else {
            p(i3);
        }
        if (z11 || ((a) this.c) != null) {
            r();
            ((a) this.c).t(0, z11);
        }
    }

    public String toString() {
        switch (this.f2322a) {
            case 5:
                if (((a) this.c) == null) {
                    return Long.toBinaryString(this.f2323b);
                }
                return ((a) this.c).toString() + "xx" + Long.toBinaryString(this.f2323b);
            default:
                return super.toString();
        }
    }

    public boolean u(int i3) {
        if (i3 >= 64) {
            r();
            return ((a) this.c).u(i3 - 64);
        }
        long j = 1 << i3;
        long j2 = this.f2323b;
        boolean z10 = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.f2323b = j3;
        long j9 = j - 1;
        this.f2323b = (j3 & j9) | Long.rotateRight((~j9) & j3, 1);
        a aVar = (a) this.c;
        if (aVar != null) {
            if (aVar.s(0)) {
                w(63);
            }
            ((a) this.c).u(0);
        }
        return z10;
    }

    public void v() {
        this.f2323b = 0L;
        a aVar = (a) this.c;
        if (aVar != null) {
            aVar.v();
        }
    }

    public void w(int i3) {
        if (i3 < 64) {
            this.f2323b |= 1 << i3;
        } else {
            r();
            ((a) this.c).w(i3 - 64);
        }
    }

    public void x(Exception exc) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
            this.f2323b = 100 + jElapsedRealtime;
        }
        if (jElapsedRealtime >= this.f2323b) {
            Exception exc2 = (Exception) this.c;
            if (exc2 != exc) {
                exc2.addSuppressed(exc);
            }
            Exception exc3 = (Exception) this.c;
            this.c = null;
            throw exc3;
        }
    }

    public a(e eVar) {
        this.f2322a = 0;
    }

    public a(k kVar, long j) {
        this.f2322a = 3;
        this.c = kVar;
        AbstractC0166a.e(kVar.getPosition() >= j);
        this.f2323b = j;
    }

    public a(int i3) {
        this.f2322a = i3;
        switch (i3) {
            case 5:
                this.f2323b = 0L;
                break;
        }
    }
}
