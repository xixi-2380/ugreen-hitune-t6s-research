package androidx.compose.foundation.text;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.j0;
import androidx.compose.foundation.text.selection.AbstractC0508a;
import androidx.compose.foundation.text.selection.HandleReferencePoint;
import androidx.compose.foundation.text.selection.InterfaceC0517j;
import androidx.compose.foundation.text.selection.S;
import androidx.compose.foundation.text.selection.T;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.AbstractC0720c;
import androidx.compose.ui.graphics.AbstractC0738v;
import androidx.compose.ui.graphics.C0729l;
import androidx.compose.ui.graphics.C0731n;
import androidx.compose.ui.platform.AbstractC0825p0;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.foundation.text.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0495b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f9229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f9230b;

    static {
        float f10 = 25;
        f9229a = f10;
        f9230b = (f10 * 2.0f) / 2.4142137f;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.compose.foundation.text.AndroidCursorHandle_androidKt$CursorHandle$2, kotlin.jvm.internal.Lambda] */
    public static final void a(final long j, final androidx.compose.ui.p pVar, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-5185995);
        if ((i3 & 14) == 0) {
            i10 = (c0691n.e(j) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 112) == 0) {
            i10 |= c0691n.f(pVar) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i10 |= c0691n.h(function2) ? 256 : 128;
        }
        if ((i10 & 731) == 146 && c0691n.z()) {
            c0691n.N();
        } else {
            c0691n.U(-1739374713);
            boolean zE = c0691n.e(j);
            Object objJ = c0691n.J();
            if (zE || objJ == C0681i.f10754a) {
                objJ = new C0494a(j);
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            AbstractC0508a.a((InterfaceC0517j) objJ, HandleReferencePoint.TopMiddle, androidx.compose.runtime.internal.b.b(c0691n, -1458480226, new Function2() { // from class: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$CursorHandle$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) {
                    if ((i11 & 11) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    if (function2 == null) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        c0691n3.U(1275643845);
                        AbstractC0495b.b(pVar, c0691n3, 0);
                        c0691n3.q(false);
                        return;
                    }
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(1275643915);
                    function2.invoke(c0691n4, 0);
                    c0691n4.q(false);
                }
            }), c0691n, 432);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$CursorHandle$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) {
                    AbstractC0495b.a(j, pVar, function2, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final void b(final androidx.compose.ui.p pVar, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(694251107);
        if ((i3 & 14) == 0) {
            i10 = (c0691n.f(pVar) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i10 & 11) == 2 && c0691n.z()) {
            c0691n.N();
        } else {
            AbstractC0451b.d(c0691n, androidx.compose.ui.a.b(j0.m(pVar, f9230b, f9229a), AbstractC0825p0.f11982a, new p051dc.o() { // from class: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$drawCursorHandle$1
                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return invoke((androidx.compose.ui.p) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                }

                public final androidx.compose.ui.p invoke(androidx.compose.ui.p pVar2, InterfaceC0683j interfaceC0683j2, int i11) {
                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                    c0691n2.U(-2126899193);
                    final long j = ((S) c0691n2.k(T.f9434a)).f9432a;
                    c0691n2.U(-1739374137);
                    boolean zE = c0691n2.e(j);
                    Object objJ = c0691n2.J();
                    if (zE || objJ == C0681i.f10754a) {
                        objJ = new Function1() { // from class: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$drawCursorHandle$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final androidx.compose.ui.draw.g invoke(androidx.compose.ui.draw.c cVar) {
                                final float fD = F.f.d(cVar.f11046a.c()) / 2.0f;
                                final androidx.compose.ui.graphics.F fP = AbstractC0508a.p(cVar, fD);
                                long j2 = j;
                                final C0729l c0729l = new C0729l(j2, 5, Build.VERSION.SDK_INT >= 29 ? C0731n.f11246a.a(j2, 5) : new PorterDuffColorFilter(androidx.compose.ui.graphics.C.s(j2), AbstractC0720c.b(5)));
                                return cVar.a(new Function1() { // from class: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$drawCursorHandle$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((G.c) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(G.c cVar2) {
                                        androidx.compose.ui.node.D d10 = (androidx.compose.ui.node.D) cVar2;
                                        d10.a();
                                        float f10 = fD;
                                        androidx.compose.ui.graphics.F f11 = fP;
                                        AbstractC0738v abstractC0738v = c0729l;
                                        A3.a aVar = d10.f11578a.f2093b;
                                        long jF0 = aVar.F0();
                                        aVar.B0().m();
                                        org.bouncycastle.jcajce.util.a aVar2 = (org.bouncycastle.jcajce.util.a) aVar.f49b;
                                        aVar2.Q(f10, CropImageView.DEFAULT_ASPECT_RATIO);
                                        aVar2.N(45.0f, F.c.f1550b);
                                        G.e.Y(d10, f11, abstractC0738v);
                                        aVar.B0().h();
                                        aVar.Q0(jF0);
                                    }
                                });
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    androidx.compose.ui.p pVarF0 = pVar2.f0(androidx.compose.ui.draw.f.e(androidx.compose.ui.m.f11532a, (Function1) objJ));
                    c0691n2.q(false);
                    return pVarF0;
                }
            }));
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$DefaultCursorHandle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) {
                    AbstractC0495b.b(pVar, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }
}
