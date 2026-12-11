package androidx.compose.foundation.text.selection;

import android.content.ClipDescription;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.platform.C0810i;
import androidx.compose.ui.platform.InterfaceC0795a0;
import androidx.compose.ui.platform.J0;
import androidx.compose.ui.platform.TextToolbarStatus;
import androidx.compose.ui.text.C0848d;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.text.L f9411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.compose.ui.text.input.q f9412b = androidx.compose.foundation.text.M.f9224a;
    public Function1 c = new Function1() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$onValueChange$1
        public final void invoke(androidx.compose.ui.text.input.w wVar) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.text.input.w) obj);
            return kotlin.m.f33901a;
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.foundation.text.I f9413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0682i0 f9414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC0795a0 f9415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public J0 f9416g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public H.a f9417h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.compose.ui.focus.p f9418i;
    public final C0682i0 j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Integer f9419l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f9420m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0682i0 f9421n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0682i0 f9422o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f9423p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public androidx.compose.ui.text.input.w f9424q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public J f9425r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final L f9426s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final M f9427t;

    public N(androidx.compose.foundation.text.L l3) {
        this.f9411a = l3;
        androidx.compose.ui.text.input.w wVar = new androidx.compose.ui.text.input.w((String) null, 0L, 7);
        androidx.compose.runtime.T t3 = androidx.compose.runtime.T.f10671f;
        this.f9414e = C0663c.J(wVar, t3);
        this.j = C0663c.J(Boolean.TRUE, t3);
        long j = F.c.f1550b;
        this.k = j;
        this.f9420m = j;
        this.f9421n = C0663c.J(null, t3);
        this.f9422o = C0663c.J(null, t3);
        this.f9423p = -1;
        this.f9424q = new androidx.compose.ui.text.input.w((String) null, 0L, 7);
        this.f9426s = new L(this, 1);
        this.f9427t = new M(this);
    }

    public static final void a(N n6, Handle handle) {
        n6.f9421n.setValue(handle);
    }

    public static final long b(N n6, androidx.compose.ui.text.input.w wVar, long j, boolean z10, boolean z11, InterfaceC0524q interfaceC0524q, boolean z12) {
        androidx.compose.foundation.text.J jD;
        char c;
        H.a aVar;
        androidx.compose.foundation.text.I i3 = n6.f9413d;
        if (i3 == null || (jD = i3.d()) == null) {
            return androidx.compose.ui.text.A.f12167b;
        }
        androidx.compose.ui.text.input.q qVar = n6.f9412b;
        long j2 = wVar.f12345b;
        androidx.compose.ui.text.f fVar = wVar.f12344a;
        int i10 = androidx.compose.ui.text.A.c;
        long jB = androidx.compose.ui.text.x.b(qVar.g((int) (j2 >> 32)), n6.f9412b.g((int) (j2 & 4294967295L)));
        int iB = jD.b(j, false);
        int i11 = (z11 || z10) ? iB : (int) (jB >> 32);
        int i12 = (!z11 || z10) ? iB : (int) (jB & 4294967295L);
        J j3 = n6.f9425r;
        int i13 = -1;
        if (z10 || j3 == null) {
            c = ' ';
        } else {
            c = ' ';
            int i14 = n6.f9423p;
            if (i14 != -1) {
                i13 = i14;
            }
        }
        J jV = AbstractC0508a.v(jD.f9217a, i11, i12, i13, jB, z10, z11);
        if (jV.j(j3)) {
            n6.f9425r = jV;
            n6.f9423p = iB;
            C0521n c0521nA = interfaceC0524q.a(jV);
            long jB2 = androidx.compose.ui.text.x.b(n6.f9412b.e(c0521nA.f9461a.f9460b), n6.f9412b.e(c0521nA.f9462b.f9460b));
            if (!androidx.compose.ui.text.A.b(jB2, j2)) {
                boolean z13 = androidx.compose.ui.text.A.g(jB2) != androidx.compose.ui.text.A.g(j2) && androidx.compose.ui.text.A.b(androidx.compose.ui.text.x.b((int) (4294967295L & jB2), (int) (jB2 >> c)), j2);
                boolean z14 = androidx.compose.ui.text.A.c(jB2) && androidx.compose.ui.text.A.c(j2);
                if (z12 && fVar.f12237a.length() > 0 && !z13 && !z14 && (aVar = n6.f9417h) != null) {
                    ((H.b) aVar).a();
                }
                androidx.compose.ui.text.input.w wVarD = d(fVar, jB2);
                n6.c.invoke(wVarD);
                n6.m(androidx.compose.ui.text.A.c(wVarD.f12345b) ? HandleState.Cursor : HandleState.Selection);
                androidx.compose.foundation.text.I i15 = n6.f9413d;
                if (i15 != null) {
                    i15.f9211q.setValue(Boolean.valueOf(z12));
                }
                androidx.compose.foundation.text.I i16 = n6.f9413d;
                if (i16 != null) {
                    i16.f9207m.setValue(Boolean.valueOf(AbstractC0508a.x(n6, true)));
                }
                androidx.compose.foundation.text.I i17 = n6.f9413d;
                if (i17 == null) {
                    return jB2;
                }
                i17.f9208n.setValue(Boolean.valueOf(AbstractC0508a.x(n6, false)));
                return jB2;
            }
        }
        return j2;
    }

    public static androidx.compose.ui.text.input.w d(androidx.compose.ui.text.f fVar, long j) {
        return new androidx.compose.ui.text.input.w(fVar, j, (androidx.compose.ui.text.A) null);
    }

    public final void c(boolean z10) {
        if (androidx.compose.ui.text.A.c(j().f12345b)) {
            return;
        }
        InterfaceC0795a0 interfaceC0795a0 = this.f9415f;
        if (interfaceC0795a0 != null) {
            ((C0810i) interfaceC0795a0).b(R5.a.y(j()));
        }
        if (z10) {
            int iE = androidx.compose.ui.text.A.e(j().f12345b);
            this.c.invoke(d(j().f12344a, androidx.compose.ui.text.x.b(iE, iE)));
            m(HandleState.None);
        }
    }

    public final void e() {
        if (androidx.compose.ui.text.A.c(j().f12345b)) {
            return;
        }
        InterfaceC0795a0 interfaceC0795a0 = this.f9415f;
        if (interfaceC0795a0 != null) {
            ((C0810i) interfaceC0795a0).b(R5.a.y(j()));
        }
        androidx.compose.ui.text.f fVarA = R5.a.A(j(), j().f12344a.f12237a.length());
        androidx.compose.ui.text.f fVarZ = R5.a.z(j(), j().f12344a.f12237a.length());
        C0848d c0848d = new C0848d(fVarA);
        c0848d.b(fVarZ);
        androidx.compose.ui.text.f fVarC = c0848d.c();
        int iF = androidx.compose.ui.text.A.f(j().f12345b);
        this.c.invoke(d(fVarC, androidx.compose.ui.text.x.b(iF, iF)));
        m(HandleState.None);
        this.f9411a.f9223e = true;
    }

    public final void f(F.c cVar) {
        if (!androidx.compose.ui.text.A.c(j().f12345b)) {
            androidx.compose.foundation.text.I i3 = this.f9413d;
            androidx.compose.foundation.text.J jD = i3 != null ? i3.d() : null;
            int iE = (cVar == null || jD == null) ? androidx.compose.ui.text.A.e(j().f12345b) : this.f9412b.e(jD.b(cVar.f1553a, true));
            this.c.invoke(androidx.compose.ui.text.input.w.a(j(), null, androidx.compose.ui.text.x.b(iE, iE), 5));
        }
        m((cVar == null || j().f12344a.f12237a.length() <= 0) ? HandleState.None : HandleState.Cursor);
        o(false);
    }

    public final void g(boolean z10) {
        androidx.compose.ui.focus.p pVar;
        androidx.compose.foundation.text.I i3 = this.f9413d;
        if (i3 != null && !i3.b() && (pVar = this.f9418i) != null) {
            pVar.a();
        }
        this.f9424q = j();
        o(z10);
        m(HandleState.Selection);
    }

    public final F.c h() {
        return (F.c) this.f9422o.getValue();
    }

    public final long i(boolean z10) {
        androidx.compose.foundation.text.J jD;
        androidx.compose.ui.text.z zVar;
        long j;
        androidx.compose.foundation.text.I i3 = this.f9413d;
        if (i3 == null || (jD = i3.d()) == null || (zVar = jD.f9217a) == null) {
            return F.c.f1551d;
        }
        androidx.compose.foundation.text.I i10 = this.f9413d;
        androidx.compose.ui.text.f fVar = i10 != null ? i10.f9198a.f9524a : null;
        if (fVar == null) {
            return F.c.f1551d;
        }
        if (!kotlin.jvm.internal.h.b(fVar.f12237a, zVar.f12468a.f12460a.f12237a)) {
            return F.c.f1551d;
        }
        androidx.compose.ui.text.input.w wVarJ = j();
        if (z10) {
            long j2 = wVarJ.f12345b;
            int i11 = androidx.compose.ui.text.A.c;
            j = j2 >> 32;
        } else {
            long j3 = wVarJ.f12345b;
            int i12 = androidx.compose.ui.text.A.c;
            j = j3 & 4294967295L;
        }
        return AbstractC0508a.t(zVar, this.f9412b.g((int) j), z10, androidx.compose.ui.text.A.g(j().f12345b));
    }

    public final androidx.compose.ui.text.input.w j() {
        return (androidx.compose.ui.text.input.w) this.f9414e.getValue();
    }

    public final void k() {
        J0 j2;
        J0 j3 = this.f9416g;
        if ((j3 != null ? j3.getStatus() : null) != TextToolbarStatus.Shown || (j2 = this.f9416g) == null) {
            return;
        }
        j2.hide();
    }

    public final void l() {
        androidx.compose.ui.text.f fVarA;
        InterfaceC0795a0 interfaceC0795a0 = this.f9415f;
        if (interfaceC0795a0 == null || (fVarA = ((C0810i) interfaceC0795a0).a()) == null) {
            return;
        }
        C0848d c0848d = new C0848d(R5.a.A(j(), j().f12344a.f12237a.length()));
        c0848d.b(fVarA);
        androidx.compose.ui.text.f fVarC = c0848d.c();
        androidx.compose.ui.text.f fVarZ = R5.a.z(j(), j().f12344a.f12237a.length());
        C0848d c0848d2 = new C0848d(fVarC);
        c0848d2.b(fVarZ);
        androidx.compose.ui.text.f fVarC2 = c0848d2.c();
        int length = fVarA.f12237a.length() + androidx.compose.ui.text.A.f(j().f12345b);
        this.c.invoke(d(fVarC2, androidx.compose.ui.text.x.b(length, length)));
        m(HandleState.None);
        this.f9411a.f9223e = true;
    }

    public final void m(HandleState handleState) {
        androidx.compose.foundation.text.I i3 = this.f9413d;
        if (i3 != null) {
            if (i3.a() == handleState) {
                i3 = null;
            }
            if (i3 != null) {
                i3.k.setValue(handleState);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:78:0x018a  */
    public final void n() {
        p051dc.a aVar;
        F.d dVar;
        float fE;
        InterfaceC0759p interfaceC0759pC;
        androidx.compose.ui.text.z zVar;
        InterfaceC0759p interfaceC0759pC2;
        androidx.compose.ui.text.z zVar2;
        InterfaceC0759p interfaceC0759pC3;
        InterfaceC0759p interfaceC0759pC4;
        InterfaceC0795a0 interfaceC0795a0;
        androidx.compose.foundation.text.I i3 = this.f9413d;
        if (i3 == null || ((Boolean) i3.f9211q.getValue()).booleanValue()) {
            p051dc.a aVar2 = !androidx.compose.ui.text.A.c(j().f12345b) ? new p051dc.a() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$copy$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m155invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m155invoke() {
                    this.this$0.c(true);
                    this.this$0.k();
                }
            } : null;
            boolean zC = androidx.compose.ui.text.A.c(j().f12345b);
            C0682i0 c0682i0 = this.j;
            p051dc.a aVar3 = (zC || !((Boolean) c0682i0.getValue()).booleanValue()) ? null : new p051dc.a() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$cut$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m156invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m156invoke() {
                    this.this$0.e();
                    this.this$0.k();
                }
            };
            if (!((Boolean) c0682i0.getValue()).booleanValue() || (interfaceC0795a0 = this.f9415f) == null) {
                aVar = null;
            } else {
                ClipDescription primaryClipDescription = ((C0810i) interfaceC0795a0).f11960a.getPrimaryClipDescription();
                if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                    aVar = new p051dc.a() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$paste$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m157invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m157invoke() {
                            this.this$0.l();
                            this.this$0.k();
                        }
                    };
                } else {
                    aVar = null;
                }
            }
            p051dc.a aVar4 = androidx.compose.ui.text.A.d(j().f12345b) != j().f12344a.f12237a.length() ? new p051dc.a() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$selectAll$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m158invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m158invoke() {
                    N n6 = this.this$0;
                    androidx.compose.ui.text.input.w wVarD = N.d(n6.j().f12344a, androidx.compose.ui.text.x.b(0, n6.j().f12344a.f12237a.length()));
                    n6.c.invoke(wVarD);
                    n6.f9424q = androidx.compose.ui.text.input.w.a(n6.f9424q, null, wVarD.f12345b, 5);
                    n6.g(true);
                }
            } : null;
            J0 j2 = this.f9416g;
            if (j2 != null) {
                androidx.compose.foundation.text.I i10 = this.f9413d;
                if (i10 == null) {
                    dVar = F.d.f1554e;
                } else {
                    androidx.compose.foundation.text.I i11 = i10.f9210p ? null : i10;
                    if (i11 != null) {
                        int iG = this.f9412b.g((int) (j().f12345b >> 32));
                        int iG2 = this.f9412b.g((int) (j().f12345b & 4294967295L));
                        androidx.compose.foundation.text.I i12 = this.f9413d;
                        long jK = (i12 == null || (interfaceC0759pC4 = i12.c()) == null) ? F.c.f1550b : interfaceC0759pC4.K(i(true));
                        androidx.compose.foundation.text.I i13 = this.f9413d;
                        long jK2 = (i13 == null || (interfaceC0759pC3 = i13.c()) == null) ? F.c.f1550b : interfaceC0759pC3.K(i(false));
                        androidx.compose.foundation.text.I i14 = this.f9413d;
                        float fE2 = CropImageView.DEFAULT_ASPECT_RATIO;
                        if (i14 == null || (interfaceC0759pC2 = i14.c()) == null) {
                            fE = 0.0f;
                        } else {
                            androidx.compose.foundation.text.J jD = i11.d();
                            fE = F.c.e(interfaceC0759pC2.K(p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, (jD == null || (zVar2 = jD.f9217a) == null) ? 0.0f : zVar2.c(iG).f1556b)));
                        }
                        androidx.compose.foundation.text.I i15 = this.f9413d;
                        if (i15 != null && (interfaceC0759pC = i15.c()) != null) {
                            androidx.compose.foundation.text.J jD2 = i11.d();
                            fE2 = F.c.e(interfaceC0759pC.K(p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, (jD2 == null || (zVar = jD2.f9217a) == null) ? 0.0f : zVar.c(iG2).f1556b)));
                        }
                        dVar = new F.d(Math.min(F.c.d(jK), F.c.d(jK2)), Math.min(fE, fE2), Math.max(F.c.d(jK), F.c.d(jK2)), (i11.f9198a.f9529g.b() * 25) + Math.max(F.c.e(jK), F.c.e(jK2)));
                    } else {
                        dVar = F.d.f1554e;
                    }
                }
                j2.a(dVar, aVar2, aVar, aVar3, aVar4);
            }
        }
    }

    public final void o(boolean z10) {
        androidx.compose.foundation.text.I i3 = this.f9413d;
        if (i3 != null) {
            i3.f9206l.setValue(Boolean.valueOf(z10));
        }
        if (z10) {
            n();
        } else {
            k();
        }
    }
}
