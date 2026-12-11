package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Build;
import androidx.compose.ui.graphics.AbstractC0722e;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D0 implements androidx.compose.ui.node.d0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Function2 f11784n = new Function2() { // from class: androidx.compose.ui.platform.RenderNodeLayer$Companion$getMatrix$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((InterfaceC0805f0) obj, (Matrix) obj2);
            return kotlin.m.f33901a;
        }

        public final void invoke(InterfaceC0805f0 interfaceC0805f0, Matrix matrix) {
            interfaceC0805f0.v(matrix);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f11785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Function1 f11786b;
    public p051dc.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0834u0 f11788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C4.u f11791h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0828r0 f11792i = new C0828r0(f11784n);
    public final G1.d j = new G1.d(23);
    public long k = androidx.compose.ui.graphics.c0.f11162b;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final InterfaceC0805f0 f11793l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11794m;

    public D0(r rVar, Function1 function1, p051dc.a aVar) {
        this.f11785a = rVar;
        this.f11786b = function1;
        this.c = aVar;
        this.f11788e = new C0834u0(rVar.getDensity());
        InterfaceC0805f0 b10 = Build.VERSION.SDK_INT >= 29 ? new B0() : new A0(rVar);
        b10.l();
        b10.f(false);
        this.f11793l = b10;
    }

    @Override // androidx.compose.ui.node.d0
    public final void a(F.b bVar, boolean z10) {
        InterfaceC0805f0 interfaceC0805f0 = this.f11793l;
        C0828r0 c0828r0 = this.f11792i;
        if (!z10) {
            androidx.compose.ui.graphics.I.c(c0828r0.b(interfaceC0805f0), bVar);
            return;
        }
        float[] fArrA = c0828r0.a(interfaceC0805f0);
        if (fArrA != null) {
            androidx.compose.ui.graphics.I.c(fArrA, bVar);
            return;
        }
        bVar.f1547b = CropImageView.DEFAULT_ASPECT_RATIO;
        bVar.c = CropImageView.DEFAULT_ASPECT_RATIO;
        bVar.f1548d = CropImageView.DEFAULT_ASPECT_RATIO;
        bVar.f1549e = CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // androidx.compose.ui.node.d0
    public final void b(float[] fArr) {
        androidx.compose.ui.graphics.I.e(fArr, this.f11792i.b(this.f11793l));
    }

    @Override // androidx.compose.ui.node.d0
    public final void c(androidx.compose.ui.graphics.T t3, LayoutDirection layoutDirection, T.b bVar) {
        p051dc.a aVar;
        int i3 = t3.f11131a | this.f11794m;
        int i10 = i3 & 4096;
        if (i10 != 0) {
            this.k = t3.k;
        }
        InterfaceC0805f0 interfaceC0805f0 = this.f11793l;
        boolean zT = interfaceC0805f0.t();
        C0834u0 c0834u0 = this.f11788e;
        boolean z10 = false;
        boolean z11 = zT && c0834u0.f12069i;
        if ((i3 & 1) != 0) {
            interfaceC0805f0.q(t3.f11132b);
        }
        if ((i3 & 2) != 0) {
            interfaceC0805f0.B(t3.c);
        }
        if ((i3 & 4) != 0) {
            interfaceC0805f0.E(t3.f11133d);
        }
        if ((i3 & 8) != 0) {
            interfaceC0805f0.G();
        }
        if ((i3 & 16) != 0) {
            interfaceC0805f0.d(t3.f11134e);
        }
        if ((i3 & 32) != 0) {
            interfaceC0805f0.i(t3.f11135f);
        }
        if ((i3 & 64) != 0) {
            interfaceC0805f0.F(androidx.compose.ui.graphics.C.s(t3.f11136g));
        }
        if ((i3 & 128) != 0) {
            interfaceC0805f0.J(androidx.compose.ui.graphics.C.s(t3.f11137h));
        }
        if ((i3 & 1024) != 0) {
            interfaceC0805f0.y(t3.f11138i);
        }
        if ((i3 & 256) != 0) {
            interfaceC0805f0.m();
        }
        if ((i3 & 512) != 0) {
            interfaceC0805f0.p();
        }
        if ((i3 & 2048) != 0) {
            interfaceC0805f0.u(t3.j);
        }
        if (i10 != 0) {
            long j = this.k;
            int i11 = androidx.compose.ui.graphics.c0.c;
            interfaceC0805f0.z(Float.intBitsToFloat((int) (j >> 32)) * interfaceC0805f0.e());
            interfaceC0805f0.A(Float.intBitsToFloat((int) (this.k & 4294967295L)) * interfaceC0805f0.getHeight());
        }
        boolean z12 = t3.f11140m;
        androidx.compose.ui.graphics.P p3 = androidx.compose.ui.graphics.C.f11108a;
        boolean z13 = z12 && t3.f11139l != p3;
        if ((i3 & 24576) != 0) {
            interfaceC0805f0.I(z13);
            interfaceC0805f0.f(t3.f11140m && t3.f11139l == p3);
        }
        if ((131072 & i3) != 0) {
            interfaceC0805f0.s(t3.f11143p);
        }
        if ((32768 & i3) != 0) {
            interfaceC0805f0.r();
        }
        boolean zD = this.f11788e.d(t3.f11139l, t3.f11133d, z13, t3.f11135f, layoutDirection, bVar);
        if (c0834u0.f12068h) {
            interfaceC0805f0.C(c0834u0.b());
        }
        if (z13 && c0834u0.f12069i) {
            z10 = true;
        }
        r rVar = this.f11785a;
        if (z11 != z10 || (z10 && zD)) {
            if (!this.f11787d && !this.f11789f) {
                rVar.invalidate();
                l(true);
            }
        } else if (Build.VERSION.SDK_INT >= 26) {
            i1.f11963a.a(rVar);
        } else {
            rVar.invalidate();
        }
        if (!this.f11790g && interfaceC0805f0.K() > CropImageView.DEFAULT_ASPECT_RATIO && (aVar = this.c) != null) {
            aVar.invoke();
        }
        if ((i3 & 7963) != 0) {
            this.f11792i.c();
        }
        this.f11794m = t3.f11131a;
    }

    @Override // androidx.compose.ui.node.d0
    public final long d(long j, boolean z10) {
        InterfaceC0805f0 interfaceC0805f0 = this.f11793l;
        C0828r0 c0828r0 = this.f11792i;
        if (!z10) {
            return androidx.compose.ui.graphics.I.b(j, c0828r0.b(interfaceC0805f0));
        }
        float[] fArrA = c0828r0.a(interfaceC0805f0);
        return fArrA != null ? androidx.compose.ui.graphics.I.b(j, fArrA) : F.c.c;
    }

    @Override // androidx.compose.ui.node.d0
    public final void destroy() {
        androidx.compose.runtime.collection.d dVar;
        Reference referencePoll;
        InterfaceC0805f0 interfaceC0805f0 = this.f11793l;
        if (interfaceC0805f0.k()) {
            interfaceC0805f0.h();
        }
        this.f11786b = null;
        this.c = null;
        this.f11789f = true;
        l(false);
        r rVar = this.f11785a;
        rVar.f12047v = true;
        if (rVar.f11988B != null) {
            Function2 function2 = T0.f11876p;
        }
        X1.b bVar = rVar.f12030m0;
        do {
            ReferenceQueue referenceQueue = (ReferenceQueue) bVar.c;
            dVar = (androidx.compose.runtime.collection.d) bVar.f5600b;
            referencePoll = referenceQueue.poll();
            if (referencePoll != null) {
                dVar.l(referencePoll);
            }
        } while (referencePoll != null);
        dVar.b(new WeakReference(this, (ReferenceQueue) bVar.c));
    }

    @Override // androidx.compose.ui.node.d0
    public final void e(long j) {
        int i3 = (int) (j >> 32);
        int i10 = (int) (j & 4294967295L);
        long j2 = this.k;
        int i11 = androidx.compose.ui.graphics.c0.c;
        float f10 = i3;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) * f10;
        InterfaceC0805f0 interfaceC0805f0 = this.f11793l;
        interfaceC0805f0.z(fIntBitsToFloat);
        float f11 = i10;
        interfaceC0805f0.A(Float.intBitsToFloat((int) (4294967295L & this.k)) * f11);
        if (interfaceC0805f0.g(interfaceC0805f0.c(), interfaceC0805f0.o(), interfaceC0805f0.c() + i3, interfaceC0805f0.o() + i10)) {
            long jA = com.bumptech.glide.d.a(f10, f11);
            C0834u0 c0834u0 = this.f11788e;
            if (!F.f.a(c0834u0.f12064d, jA)) {
                c0834u0.f12064d = jA;
                c0834u0.f12068h = true;
            }
            interfaceC0805f0.C(c0834u0.b());
            if (!this.f11787d && !this.f11789f) {
                this.f11785a.invalidate();
                l(true);
            }
            this.f11792i.c();
        }
    }

    @Override // androidx.compose.ui.node.d0
    public final void f(InterfaceC0735s interfaceC0735s) {
        Canvas canvasA = AbstractC0722e.a(interfaceC0735s);
        boolean zIsHardwareAccelerated = canvasA.isHardwareAccelerated();
        InterfaceC0805f0 interfaceC0805f0 = this.f11793l;
        if (zIsHardwareAccelerated) {
            k();
            boolean z10 = interfaceC0805f0.K() > CropImageView.DEFAULT_ASPECT_RATIO;
            this.f11790g = z10;
            if (z10) {
                interfaceC0735s.i();
            }
            interfaceC0805f0.b(canvasA);
            if (this.f11790g) {
                interfaceC0735s.n();
                return;
            }
            return;
        }
        float fC = interfaceC0805f0.c();
        float fO = interfaceC0805f0.o();
        float fH = interfaceC0805f0.H();
        float fX = interfaceC0805f0.x();
        if (interfaceC0805f0.a() < 1.0f) {
            C4.u uVarF = this.f11791h;
            if (uVarF == null) {
                uVarF = androidx.compose.ui.graphics.C.f();
                this.f11791h = uVarF;
            }
            uVarF.l(interfaceC0805f0.a());
            canvasA.saveLayer(fC, fO, fH, fX, (Paint) uVarF.f638b);
        } else {
            interfaceC0735s.m();
        }
        interfaceC0735s.g(fC, fO);
        interfaceC0735s.p(this.f11792i.b(interfaceC0805f0));
        if (interfaceC0805f0.t() || interfaceC0805f0.n()) {
            this.f11788e.a(interfaceC0735s);
        }
        Function1 function1 = this.f11786b;
        if (function1 != null) {
            function1.invoke(interfaceC0735s);
        }
        interfaceC0735s.h();
        l(false);
    }

    @Override // androidx.compose.ui.node.d0
    public final boolean g(long j) {
        float fD = F.c.d(j);
        float fE = F.c.e(j);
        InterfaceC0805f0 interfaceC0805f0 = this.f11793l;
        if (interfaceC0805f0.n()) {
            return CropImageView.DEFAULT_ASPECT_RATIO <= fD && fD < ((float) interfaceC0805f0.e()) && CropImageView.DEFAULT_ASPECT_RATIO <= fE && fE < ((float) interfaceC0805f0.getHeight());
        }
        if (interfaceC0805f0.t()) {
            return this.f11788e.c(j);
        }
        return true;
    }

    @Override // androidx.compose.ui.node.d0
    public final void h(p051dc.a aVar, Function1 function1) {
        l(false);
        this.f11789f = false;
        this.f11790g = false;
        this.k = androidx.compose.ui.graphics.c0.f11162b;
        this.f11786b = function1;
        this.c = aVar;
    }

    @Override // androidx.compose.ui.node.d0
    public final void i(float[] fArr) {
        float[] fArrA = this.f11792i.a(this.f11793l);
        if (fArrA != null) {
            androidx.compose.ui.graphics.I.e(fArr, fArrA);
        }
    }

    @Override // androidx.compose.ui.node.d0
    public final void invalidate() {
        if (this.f11787d || this.f11789f) {
            return;
        }
        this.f11785a.invalidate();
        l(true);
    }

    @Override // androidx.compose.ui.node.d0
    public final void j(long j) {
        InterfaceC0805f0 interfaceC0805f0 = this.f11793l;
        int iC = interfaceC0805f0.c();
        int iO = interfaceC0805f0.o();
        int i3 = T.i.c;
        int i10 = (int) (j >> 32);
        int i11 = (int) (j & 4294967295L);
        if (iC == i10 && iO == i11) {
            return;
        }
        if (iC != i10) {
            interfaceC0805f0.w(i10 - iC);
        }
        if (iO != i11) {
            interfaceC0805f0.j(i11 - iO);
        }
        int i12 = Build.VERSION.SDK_INT;
        r rVar = this.f11785a;
        if (i12 >= 26) {
            i1.f11963a.a(rVar);
        } else {
            rVar.invalidate();
        }
        this.f11792i.c();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    @Override // androidx.compose.ui.node.d0
    public final void k() {
        androidx.compose.ui.graphics.M m2;
        boolean z10 = this.f11787d;
        InterfaceC0805f0 interfaceC0805f0 = this.f11793l;
        if (z10 || !interfaceC0805f0.k()) {
            if (interfaceC0805f0.t()) {
                C0834u0 c0834u0 = this.f11788e;
                if (c0834u0.f12069i) {
                    c0834u0.e();
                    m2 = c0834u0.f12067g;
                } else {
                    m2 = null;
                }
            } else {
                m2 = null;
            }
            Function1 function1 = this.f11786b;
            if (function1 != null) {
                interfaceC0805f0.D(this.j, m2, function1);
            }
            l(false);
        }
    }

    public final void l(boolean z10) {
        if (z10 != this.f11787d) {
            this.f11787d = z10;
            this.f11785a.t(this, z10);
        }
    }
}
