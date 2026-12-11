package androidx.core.view;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L0 f12687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p093h0.c[] f12688b;

    public B0() {
        this(new L0((L0) null));
    }

    public final void a() {
        p093h0.c[] cVarArr = this.f12688b;
        if (cVarArr != null) {
            p093h0.c cVarG = cVarArr[0];
            p093h0.c cVarG2 = cVarArr[1];
            L0 l3 = this.f12687a;
            if (cVarG2 == null) {
                cVarG2 = l3.f12715a.g(2);
            }
            if (cVarG == null) {
                cVarG = l3.f12715a.g(1);
            }
            g(p093h0.c.a(cVarG, cVarG2));
            p093h0.c cVar = this.f12688b[AbstractC0880j0.f(16)];
            if (cVar != null) {
                f(cVar);
            }
            p093h0.c cVar2 = this.f12688b[AbstractC0880j0.f(32)];
            if (cVar2 != null) {
                d(cVar2);
            }
            p093h0.c cVar3 = this.f12688b[AbstractC0880j0.f(64)];
            if (cVar3 != null) {
                h(cVar3);
            }
        }
    }

    public abstract L0 b();

    public void c(int i3, p093h0.c cVar) {
        if (this.f12688b == null) {
            this.f12688b = new p093h0.c[10];
        }
        for (int i10 = 1; i10 <= 512; i10 <<= 1) {
            if ((i3 & i10) != 0) {
                this.f12688b[AbstractC0880j0.f(i10)] = cVar;
            }
        }
    }

    public abstract void e(p093h0.c cVar);

    public abstract void g(p093h0.c cVar);

    public B0(L0 l3) {
        this.f12687a = l3;
    }

    public void d(p093h0.c cVar) {
    }

    public void f(p093h0.c cVar) {
    }

    public void h(p093h0.c cVar) {
    }
}
