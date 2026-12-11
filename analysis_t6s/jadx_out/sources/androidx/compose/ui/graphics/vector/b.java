package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.C;
import androidx.compose.ui.graphics.C0726i;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.I;
import androidx.compose.ui.graphics.Y;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f11271b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0726i f11276h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function1 f11277i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f11278l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11279m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f11280n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f11283q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f11284r;
    public final ArrayList c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11272d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f11273e = C0737u.f11263f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f11274f = v.f11349a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11275g = true;
    public final Function1 j = new Function1() { // from class: androidx.compose.ui.graphics.vector.GroupComponent$wrappedListener$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((p) obj);
            return kotlin.m.f33901a;
        }

        public final void invoke(p pVar) {
            this.this$0.g(pVar);
            Function1 function1 = this.this$0.f11277i;
            if (function1 != null) {
                function1.invoke(pVar);
            }
        }
    };
    public String k = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f11281o = 1.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f11282p = 1.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f11285s = true;

    @Override // androidx.compose.ui.graphics.vector.p
    public final void a(G.e eVar) {
        if (this.f11285s) {
            float[] fArrA = this.f11271b;
            if (fArrA == null) {
                fArrA = I.a();
                this.f11271b = fArrA;
            } else {
                I.d(fArrA);
            }
            I.f(fArrA, this.f11283q + this.f11279m, this.f11284r + this.f11280n);
            double d10 = (((double) this.f11278l) * 3.141592653589793d) / 180.0d;
            float fCos = (float) Math.cos(d10);
            float fSin = (float) Math.sin(d10);
            float f10 = fArrA[0];
            float f11 = fArrA[4];
            float f12 = (fSin * f11) + (fCos * f10);
            float f13 = -fSin;
            float f14 = (f11 * fCos) + (f10 * f13);
            float f15 = fArrA[1];
            float f16 = fArrA[5];
            float f17 = (fSin * f16) + (fCos * f15);
            float f18 = (f16 * fCos) + (f15 * f13);
            float f19 = fArrA[2];
            float f20 = fArrA[6];
            float f21 = (fSin * f20) + (fCos * f19);
            float f22 = (f20 * fCos) + (f19 * f13);
            float f23 = fArrA[3];
            float f24 = fArrA[7];
            float f25 = (fSin * f24) + (fCos * f23);
            float f26 = (fCos * f24) + (f13 * f23);
            fArrA[0] = f12;
            fArrA[1] = f17;
            fArrA[2] = f21;
            fArrA[3] = f25;
            fArrA[4] = f14;
            fArrA[5] = f18;
            fArrA[6] = f22;
            fArrA[7] = f26;
            float f27 = this.f11281o;
            float f28 = this.f11282p;
            fArrA[0] = f12 * f27;
            fArrA[1] = f17 * f27;
            fArrA[2] = f21 * f27;
            fArrA[3] = f25 * f27;
            fArrA[4] = f14 * f28;
            fArrA[5] = f18 * f28;
            fArrA[6] = f22 * f28;
            fArrA[7] = f26 * f28;
            fArrA[8] = fArrA[8] * 1.0f;
            fArrA[9] = fArrA[9] * 1.0f;
            fArrA[10] = fArrA[10] * 1.0f;
            fArrA[11] = fArrA[11] * 1.0f;
            I.f(fArrA, -this.f11279m, -this.f11280n);
            this.f11285s = false;
        }
        if (this.f11275g) {
            if (!this.f11274f.isEmpty()) {
                C0726i c0726iG = this.f11276h;
                if (c0726iG == null) {
                    c0726iG = C.g();
                    this.f11276h = c0726iG;
                }
                r.e(this.f11274f, c0726iG);
            }
            this.f11275g = false;
        }
        A3.a aVarN0 = eVar.n0();
        long jF0 = aVarN0.F0();
        aVarN0.B0().m();
        A3.a aVar = (A3.a) ((org.bouncycastle.jcajce.util.a) aVarN0.f49b).f36565b;
        float[] fArr = this.f11271b;
        if (fArr != null) {
            aVar.B0().p(fArr);
        }
        C0726i c0726i = this.f11276h;
        if (!this.f11274f.isEmpty() && c0726i != null) {
            aVar.B0().o(c0726i);
        }
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((p) arrayList.get(i3)).a(eVar);
        }
        aVarN0.B0().h();
        aVarN0.Q0(jF0);
    }

    @Override // androidx.compose.ui.graphics.vector.p
    public final Function1 b() {
        return this.f11277i;
    }

    @Override // androidx.compose.ui.graphics.vector.p
    public final void d(Function1 function1) {
        this.f11277i = function1;
    }

    public final void e(int i3, p pVar) {
        ArrayList arrayList = this.c;
        if (i3 < arrayList.size()) {
            arrayList.set(i3, pVar);
        } else {
            arrayList.add(pVar);
        }
        g(pVar);
        pVar.d(this.j);
        c();
    }

    public final void f(long j) {
        if (this.f11272d) {
            long j2 = C0737u.f11263f;
            if (j != j2) {
                long j3 = this.f11273e;
                if (j3 == j2) {
                    this.f11273e = j;
                    return;
                }
                EmptyList emptyList = v.f11349a;
                if (C0737u.h(j3) == C0737u.h(j) && C0737u.g(j3) == C0737u.g(j) && C0737u.e(j3) == C0737u.e(j)) {
                    return;
                }
                this.f11272d = false;
                this.f11273e = j2;
            }
        }
    }

    public final void g(p pVar) {
        if (!(pVar instanceof f)) {
            if (pVar instanceof b) {
                b bVar = (b) pVar;
                if (bVar.f11272d && this.f11272d) {
                    f(bVar.f11273e);
                    return;
                } else {
                    this.f11272d = false;
                    this.f11273e = C0737u.f11263f;
                    return;
                }
            }
            return;
        }
        f fVar = (f) pVar;
        AbstractC0734q abstractC0734q = fVar.f11305b;
        if (this.f11272d && abstractC0734q != null) {
            if (abstractC0734q instanceof Y) {
                f(((Y) abstractC0734q).f11159a);
            } else {
                this.f11272d = false;
                this.f11273e = C0737u.f11263f;
            }
        }
        AbstractC0734q abstractC0734q2 = fVar.f11309g;
        if (this.f11272d && abstractC0734q2 != null) {
            if (abstractC0734q2 instanceof Y) {
                f(((Y) abstractC0734q2).f11159a);
            } else {
                this.f11272d = false;
                this.f11273e = C0737u.f11263f;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("VGroup: ");
        sb2.append(this.k);
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            p pVar = (p) arrayList.get(i3);
            sb2.append("\t");
            sb2.append(pVar.toString());
            sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        return sb2.toString();
    }
}
