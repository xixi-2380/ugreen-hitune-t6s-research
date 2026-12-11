package androidx.compose.material3.pulltorefresh;

import G.i;
import android.graphics.Matrix;
import android.graphics.Path;
import androidx.appcompat.widget.d1;
import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.AbstractC0375c;
import androidx.compose.animation.core.AbstractC0393v;
import androidx.compose.animation.core.Y;
import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.layout.j0;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.Q0;
import androidx.compose.runtime.T;
import androidx.compose.ui.graphics.C;
import androidx.compose.ui.graphics.C0726i;
import androidx.compose.ui.graphics.M;
import androidx.compose.ui.p;
import androidx.compose.ui.semantics.g;
import androidx.compose.ui.semantics.n;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.v;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import p285y.AbstractC2197l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f10397a = (float) 2.5d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f10398b = (float) 5.5d;
    public static final float c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f10399d = 40;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f10400e = AbstractC2197l.c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f10401f = 10;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f10402g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Y f10403h = AbstractC0374b.x(300, 0, AbstractC0393v.f8275d, 2);

    public static final void a(final p051dc.a aVar, final long j, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-569718810);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.h(aVar) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.e(j) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && c0691n.z()) {
            c0691n.N();
        } else {
            c0691n.U(-656076138);
            Object objJ = c0691n.J();
            T t3 = C0681i.f10754a;
            Object obj = objJ;
            if (objJ == t3) {
                C0726i c0726iG = C.g();
                c0726iG.f(1);
                c0691n.d0(c0726iG);
                obj = c0726iG;
            }
            final M m2 = (M) obj;
            Object objI = d1.i(-656075976, c0691n, false);
            if (objI == t3) {
                objI = C0663c.A(new p051dc.a() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$targetAlpha$2$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(((Number) aVar.invoke()).floatValue() < 1.0f ? 0.3f : 1.0f);
                    }
                });
                c0691n.d0(objI);
            }
            c0691n.q(false);
            final Q0 q0B = AbstractC0375c.b(((Number) ((Q0) objI).getValue()).floatValue(), f10403h, c0691n, 48);
            c0691n.U(-656075714);
            int i11 = i10 & 14;
            boolean z10 = i11 == 4;
            Object objJ2 = c0691n.J();
            if (z10 || objJ2 == t3) {
                objJ2 = new Function1() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((v) obj2);
                        return m.f33901a;
                    }

                    public final void invoke(v vVar) {
                        t.o(vVar, new g(((Number) aVar.invoke()).floatValue(), new p119ic.e(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 0));
                    }
                };
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            p pVarL = j0.l(n.b(androidx.compose.ui.m.f11532a, true, (Function1) objJ2), c);
            c0691n.U(-656075558);
            boolean zF = (i11 == 4) | c0691n.f(q0B) | ((i10 & 112) == 32) | c0691n.h(m2);
            Object objJ3 = c0691n.J();
            if (zF || objJ3 == t3) {
                Function1 function1 = new Function1() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((G.e) obj2);
                        return m.f33901a;
                    }

                    public final void invoke(G.e eVar) {
                        float fFloatValue = ((Number) aVar.invoke()).floatValue();
                        float f10 = c.f10397a;
                        float fMax = (Math.max(Math.min(1.0f, fFloatValue) - 0.4f, CropImageView.DEFAULT_ASPECT_RATIO) * 5) / 3;
                        float fO = p000a.a.o(Math.abs(fFloatValue) - 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, 2.0f);
                        float fPow = (((0.4f * fMax) - 0.25f) + (fO - (((float) Math.pow(fO, 2)) / 4))) * 0.5f;
                        float f11 = 360;
                        float f12 = fPow * f11;
                        float f13 = ((0.8f * fMax) + fPow) * f11;
                        float fMin = Math.min(1.0f, fMax);
                        float fFloatValue2 = ((Number) q0B.getValue()).floatValue();
                        long j2 = j;
                        M m3 = m2;
                        long jT0 = eVar.t0();
                        A3.a aVarN0 = eVar.n0();
                        long jF0 = aVarN0.F0();
                        aVarN0.B0().m();
                        ((org.bouncycastle.jcajce.util.a) aVarN0.f49b).N(fPow, jT0);
                        float fK0 = eVar.k0(c.f10398b);
                        float f14 = c.f10397a;
                        float fK1 = (eVar.k0(f14) / 2.0f) + fK0;
                        long jE = com.bumptech.glide.d.E(eVar.c());
                        F.d dVar = new F.d(F.c.d(jE) - fK1, F.c.e(jE) - fK1, F.c.d(jE) + fK1, F.c.e(jE) + fK1);
                        G.e.M(eVar, j2, f12, f13 - f12, dVar.f(), dVar.e(), fFloatValue2, new i(eVar.k0(f14), CropImageView.DEFAULT_ASPECT_RATIO, 0, 0, 26), 768);
                        C0726i c0726i = (C0726i) m3;
                        c0726i.e();
                        Path path = c0726i.f11241a;
                        path.moveTo(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
                        float f15 = c.f10401f;
                        c0726i.c((eVar.k0(f15) * fMin) / 2, eVar.k0(c.f10402g) * fMin);
                        c0726i.c(eVar.k0(f15) * fMin, CropImageView.DEFAULT_ASPECT_RATIO);
                        long jB = p000a.a.b((F.c.d(dVar.c()) + (Math.min(dVar.g(), dVar.d()) / 2.0f)) - ((eVar.k0(f15) * fMin) / 2.0f), F.c.e(dVar.c()) - eVar.k0(f14));
                        Matrix matrix = c0726i.f11243d;
                        if (matrix == null) {
                            c0726i.f11243d = new Matrix();
                        } else {
                            matrix.reset();
                        }
                        Matrix matrix2 = c0726i.f11243d;
                        h.d(matrix2);
                        matrix2.setTranslate(F.c.d(jB), F.c.e(jB));
                        Matrix matrix3 = c0726i.f11243d;
                        h.d(matrix3);
                        path.transform(matrix3);
                        float fK2 = f13 - eVar.k0(f14);
                        long jT1 = eVar.t0();
                        A3.a aVarN1 = eVar.n0();
                        long jF1 = aVarN1.F0();
                        aVarN1.B0().m();
                        ((org.bouncycastle.jcajce.util.a) aVarN1.f49b).N(fK2, jT1);
                        G.e.s0(eVar, c0726i, j2, fFloatValue2, new i(eVar.k0(f14), CropImageView.DEFAULT_ASPECT_RATIO, 0, 0, 30), 48);
                        aVarN1.B0().h();
                        aVarN1.Q0(jF1);
                        aVarN0.B0().h();
                        aVarN0.Q0(jF0);
                    }
                };
                c0691n.d0(function1);
                objJ3 = function1;
            }
            c0691n.q(false);
            AbstractC0446i.b(pVarL, (Function1) objJ3, c0691n, 0);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i12) {
                    c.a(aVar, j, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }
}
