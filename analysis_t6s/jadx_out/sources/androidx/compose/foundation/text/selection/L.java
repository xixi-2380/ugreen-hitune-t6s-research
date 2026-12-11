package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.runtime.C0682i0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class L implements androidx.compose.foundation.text.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N f9409b;

    public /* synthetic */ L(N n6, int i3) {
        this.f9408a = i3;
        this.f9409b = n6;
    }

    @Override // androidx.compose.foundation.text.z
    public final void a() {
        int i3 = this.f9408a;
    }

    @Override // androidx.compose.foundation.text.z
    public final void b(long j) {
        androidx.compose.foundation.text.J jD;
        N n6;
        long j2;
        androidx.compose.foundation.text.J jD2;
        androidx.compose.foundation.text.J jD3;
        switch (this.f9408a) {
            case 0:
                N n8 = this.f9409b;
                long jA = AbstractC0526t.a(n8.i(true));
                androidx.compose.foundation.text.I i3 = n8.f9413d;
                if (i3 != null && (jD = i3.d()) != null) {
                    long jE = jD.e(jA);
                    n8.k = jE;
                    n8.f9422o.setValue(new F.c(jE));
                    n8.f9420m = F.c.f1550b;
                    n8.f9421n.setValue(Handle.Cursor);
                    n8.o(false);
                    break;
                }
                break;
            default:
                N n10 = this.f9409b;
                C0682i0 c0682i0 = n10.f9421n;
                if (((Handle) c0682i0.getValue()) == null) {
                    c0682i0.setValue(Handle.SelectionEnd);
                    n10.f9423p = -1;
                    n10.k();
                    androidx.compose.foundation.text.I i10 = n10.f9413d;
                    if (i10 == null || (jD3 = i10.d()) == null || !jD3.c(j)) {
                        n6 = n10;
                        j2 = j;
                        androidx.compose.foundation.text.I i11 = n6.f9413d;
                        if (i11 != null && (jD2 = i11.d()) != null) {
                            int iE = n6.f9412b.e(jD2.b(j2, true));
                            androidx.compose.ui.text.input.w wVarD = N.d(n6.j().f12344a, androidx.compose.ui.text.x.b(iE, iE));
                            n6.g(false);
                            n6.m(HandleState.Cursor);
                            H.a aVar = n6.f9417h;
                            if (aVar != null) {
                                ((H.b) aVar).a();
                            }
                            n6.c.invoke(wVarD);
                        }
                    } else if (n10.j().f12344a.f12237a.length() != 0) {
                        n10.g(false);
                        n6 = n10;
                        j2 = j;
                        n6.f9419l = Integer.valueOf((int) (N.b(n10, androidx.compose.ui.text.input.w.a(n10.j(), null, androidx.compose.ui.text.A.f12167b, 5), j, true, false, C0523p.f9469h, true) >> 32));
                    }
                    n6.k = j2;
                    n6.f9422o.setValue(new F.c(j2));
                    n6.f9420m = F.c.f1550b;
                    break;
                }
                break;
        }
    }

    @Override // androidx.compose.foundation.text.z
    public final void c() {
        switch (this.f9408a) {
            case 0:
                N n6 = this.f9409b;
                N.a(n6, null);
                n6.f9422o.setValue(null);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0093  */
    /* JADX WARN: Code duplicated, block: B:21:0x0097  */
    /* JADX WARN: Code duplicated, block: B:22:0x009c  */
    @Override // androidx.compose.foundation.text.z
    public final void d(long j) {
        androidx.compose.foundation.text.J jD;
        H.a aVar;
        androidx.compose.foundation.text.J jD2;
        Integer num;
        int iB;
        switch (this.f9408a) {
            case 0:
                N n6 = this.f9409b;
                n6.f9420m = F.c.g(n6.f9420m, j);
                androidx.compose.foundation.text.I i3 = n6.f9413d;
                if (i3 != null && (jD = i3.d()) != null) {
                    n6.f9422o.setValue(new F.c(F.c.g(n6.k, n6.f9420m)));
                    androidx.compose.ui.text.input.q qVar = n6.f9412b;
                    F.c cVarH = n6.h();
                    kotlin.jvm.internal.h.d(cVarH);
                    int iE = qVar.e(jD.b(cVarH.f1553a, true));
                    long jB = androidx.compose.ui.text.x.b(iE, iE);
                    if (!androidx.compose.ui.text.A.b(jB, n6.j().f12345b)) {
                        androidx.compose.foundation.text.I i10 = n6.f9413d;
                        if ((i10 == null || ((Boolean) i10.f9211q.getValue()).booleanValue()) && (aVar = n6.f9417h) != null) {
                            ((H.b) aVar).a();
                        }
                        n6.c.invoke(N.d(n6.j().f12344a, jB));
                        break;
                    }
                }
                break;
            default:
                C0522o c0522o = C0523p.f9469h;
                N n8 = this.f9409b;
                if (n8.j().f12344a.f12237a.length() != 0) {
                    n8.f9420m = F.c.g(n8.f9420m, j);
                    androidx.compose.foundation.text.I i11 = n8.f9413d;
                    if (i11 != null && (jD2 = i11.d()) != null) {
                        n8.f9422o.setValue(new F.c(F.c.g(n8.k, n8.f9420m)));
                        if (n8.f9419l == null) {
                            F.c cVarH2 = n8.h();
                            kotlin.jvm.internal.h.d(cVarH2);
                            if (jD2.c(cVarH2.f1553a)) {
                                num = n8.f9419l;
                                if (num != null) {
                                    iB = num.intValue();
                                } else {
                                    iB = jD2.b(n8.k, false);
                                }
                                F.c cVarH3 = n8.h();
                                kotlin.jvm.internal.h.d(cVarH3);
                                int iB2 = jD2.b(cVarH3.f1553a, false);
                                if (n8.f9419l == null || iB != iB2) {
                                    androidx.compose.ui.text.input.w wVarJ = n8.j();
                                    F.c cVarH4 = n8.h();
                                    kotlin.jvm.internal.h.d(cVarH4);
                                    N.b(n8, wVarJ, cVarH4.f1553a, false, false, c0522o, true);
                                }
                            } else {
                                int iE2 = n8.f9412b.e(jD2.b(n8.k, true));
                                androidx.compose.ui.text.input.q qVar2 = n8.f9412b;
                                F.c cVarH5 = n8.h();
                                kotlin.jvm.internal.h.d(cVarH5);
                                if (iE2 == qVar2.e(jD2.b(cVarH5.f1553a, true))) {
                                    c0522o = C0523p.f9465d;
                                }
                                androidx.compose.ui.text.input.w wVarJ2 = n8.j();
                                F.c cVarH6 = n8.h();
                                kotlin.jvm.internal.h.d(cVarH6);
                                N.b(n8, wVarJ2, cVarH6.f1553a, false, false, c0522o, true);
                            }
                        } else {
                            num = n8.f9419l;
                            if (num != null) {
                                iB = num.intValue();
                            } else {
                                iB = jD2.b(n8.k, false);
                            }
                            F.c cVarH7 = n8.h();
                            kotlin.jvm.internal.h.d(cVarH7);
                            int iB3 = jD2.b(cVarH7.f1553a, false);
                            if (n8.f9419l == null) {
                            }
                            androidx.compose.ui.text.input.w wVarJ3 = n8.j();
                            F.c cVarH8 = n8.h();
                            kotlin.jvm.internal.h.d(cVarH8);
                            N.b(n8, wVarJ3, cVarH8.f1553a, false, false, c0522o, true);
                        }
                        int i12 = androidx.compose.ui.text.A.c;
                    }
                    n8.o(false);
                    break;
                }
                break;
        }
    }

    @Override // androidx.compose.foundation.text.z
    public final void onCancel() {
        int i3 = this.f9408a;
    }

    @Override // androidx.compose.foundation.text.z
    public final void onStop() {
        switch (this.f9408a) {
            case 0:
                N n6 = this.f9409b;
                N.a(n6, null);
                n6.f9422o.setValue(null);
                break;
            default:
                N n8 = this.f9409b;
                n8.f9421n.setValue(null);
                n8.f9422o.setValue(null);
                n8.o(true);
                n8.f9419l = null;
                break;
        }
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i() {
    }
}
