package androidx.compose.runtime.snapshots;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f10925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10926b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10927d;

    public g(int i3, k kVar) {
        int iA;
        int iNumberOfTrailingZeros;
        this.f10925a = kVar;
        this.f10926b = i3;
        if (i3 != 0) {
            k kVarE = e();
            Function1 function1 = l.f10936a;
            int i10 = kVarE.c;
            int[] iArr = kVarE.f10935d;
            if (iArr != null) {
                i3 = iArr[0];
            } else {
                long j = kVarE.f10934b;
                if (j != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j);
                } else {
                    long j2 = kVarE.f10933a;
                    if (j2 != 0) {
                        i10 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j2);
                    }
                }
                i3 = iNumberOfTrailingZeros + i10;
            }
            synchronized (l.c) {
                iA = l.f10940f.a(i3);
            }
        } else {
            iA = -1;
        }
        this.f10927d = iA;
    }

    public static void p(g gVar) {
        l.f10937b.w(gVar);
    }

    public final void a() {
        synchronized (l.c) {
            b();
            o();
        }
    }

    public void b() {
        l.f10938d = l.f10938d.b(d());
    }

    public abstract void c();

    public int d() {
        return this.f10926b;
    }

    public k e() {
        return this.f10925a;
    }

    public abstract Function1 f();

    public abstract boolean g();

    public int h() {
        return 0;
    }

    public abstract Function1 i();

    public final g j() {
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = l.f10937b;
        g gVar = (g) cVar.get();
        cVar.w(this);
        return gVar;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(y yVar);

    public void o() {
        int i3 = this.f10927d;
        if (i3 >= 0) {
            l.u(i3);
            this.f10927d = -1;
        }
    }

    public void q(int i3) {
        this.f10926b = i3;
    }

    public void r(k kVar) {
        this.f10925a = kVar;
    }

    public void s(int i3) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract g t(Function1 function1);
}
