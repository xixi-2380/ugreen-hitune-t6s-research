package j$.time.format;

import j$.time.LocalDate;
import j$.time.chrono.Chronology;
import j$.time.chrono.InterfaceC1893b;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final LocalDate f33308h = LocalDate.of(2000, 1, 1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InterfaceC1893b f33309g;

    @Override // j$.time.format.i
    public final boolean b(u uVar) {
        if (uVar.c) {
            return super.b(uVar);
        }
        return false;
    }

    public o(j$.time.temporal.q qVar, int i3, int i10, InterfaceC1893b interfaceC1893b, int i11) {
        super(qVar, i3, i10, C.NOT_NEGATIVE, i11);
        this.f33309g = interfaceC1893b;
    }

    @Override // j$.time.format.i
    public final long a(w wVar, long j) {
        long jAbs = Math.abs(j);
        InterfaceC1893b interfaceC1893b = this.f33309g;
        long jH = interfaceC1893b != null ? Chronology.q(wVar.f33331a).G(interfaceC1893b).h(this.f33289a) : 0;
        long[] jArr = i.f33288f;
        if (j >= jH) {
            long j2 = jArr[this.f33290b];
            if (j < jH + j2) {
                return jAbs % j2;
            }
        }
        return jAbs % jArr[this.c];
    }

    @Override // j$.time.format.i
    public final int c(u uVar, long j, int i3, int i10) {
        final o oVar;
        final u uVar2;
        final long j2;
        final int i11;
        final int i12;
        int iH;
        long j3;
        InterfaceC1893b interfaceC1893b = this.f33309g;
        if (interfaceC1893b != null) {
            Chronology chronology = uVar.c().c;
            if (chronology == null && (chronology = uVar.f33324a.f33263e) == null) {
                chronology = j$.time.chrono.q.f33224d;
            }
            iH = chronology.G(interfaceC1893b).h(this.f33289a);
            oVar = this;
            uVar2 = uVar;
            j2 = j;
            i11 = i3;
            i12 = i10;
            Consumer consumer = new Consumer() { // from class: j$.time.format.n
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f33304a.c(uVar2, j2, i11, i12);
                }
            };
            if (uVar2.f33327e == null) {
                uVar2.f33327e = new ArrayList();
            }
            uVar2.f33327e.add(consumer);
        } else {
            oVar = this;
            uVar2 = uVar;
            j2 = j;
            i11 = i3;
            i12 = i10;
            iH = 0;
        }
        int i13 = i12 - i11;
        int i14 = oVar.f33290b;
        if (i13 != i14 || j2 < 0) {
            j3 = j2;
        } else {
            long j9 = i.f33288f[i14];
            long j10 = iH;
            long j11 = j10 - (j10 % j9);
            long j12 = iH > 0 ? j11 + j2 : j11 - j2;
            j3 = j12 < j10 ? j12 + j9 : j12;
        }
        return uVar2.f(oVar.f33289a, j3, i11, i12);
    }

    @Override // j$.time.format.i
    public final i d() {
        if (this.f33292e == -1) {
            return this;
        }
        return new o(this.f33289a, this.f33290b, this.c, this.f33309g, -1);
    }

    @Override // j$.time.format.i
    public final i e(int i3) {
        return new o(this.f33289a, this.f33290b, this.c, this.f33309g, this.f33292e + i3);
    }

    @Override // j$.time.format.i
    public final String toString() {
        InterfaceC1893b interfaceC1893b = this.f33309g;
        return "ReducedValue(" + this.f33289a + "," + this.f33290b + "," + this.c + "," + (interfaceC1893b != null ? interfaceC1893b : 0) + ")";
    }
}
