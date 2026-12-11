package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.material3.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0606o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f10375a = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f10376b = 12;

    /* JADX WARN: Type inference failed for: r14v2, types: [androidx.compose.material3.AndroidAlertDialog_androidKt$BasicAlertDialog$1, kotlin.jvm.internal.Lambda] */
    public static final void a(final p051dc.a aVar, final androidx.compose.ui.p pVar, androidx.compose.ui.window.j jVar, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        final androidx.compose.ui.window.j jVar2;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-543157267);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i11 = (c0691n.h(aVar) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        int i12 = i10 & 2;
        if (i12 != 0) {
            i11 |= 48;
        } else if ((i3 & 48) == 0) {
            i11 |= c0691n.f(pVar) ? 32 : 16;
        }
        int i13 = i10 & 4;
        if (i13 != 0) {
            i11 |= 384;
        } else if ((i3 & 384) == 0) {
            i11 |= c0691n.f(jVar) ? 256 : 128;
        }
        if ((i10 & 8) != 0) {
            i11 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i11 |= c0691n.h(function2) ? 2048 : 1024;
        }
        if ((i11 & 1171) == 1170 && c0691n.z()) {
            c0691n.N();
            jVar2 = jVar;
        } else {
            if (i12 != 0) {
                pVar = androidx.compose.ui.m.f11532a;
            }
            if (i13 != 0) {
                jVar = new androidx.compose.ui.window.j();
            }
            androidx.compose.ui.window.j jVar3 = jVar;
            androidx.compose.ui.window.c.a(aVar, jVar3, androidx.compose.runtime.internal.b.b(c0691n, -777289724, new Function2() { // from class: androidx.compose.material3.AndroidAlertDialog_androidKt$BasicAlertDialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i14) {
                    if ((i14 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    final String strL = AbstractC0581j.L(interfaceC0683j2, R.string.m3c_dialog);
                    androidx.compose.ui.p pVarN = androidx.compose.foundation.layout.j0.n(pVar, AbstractC0551d.f10123a, CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0551d.f10124b, 10);
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(-874813489);
                    boolean zF = c0691n3.f(strL);
                    Object objJ = c0691n3.J();
                    if (zF || objJ == C0681i.f10754a) {
                        objJ = new Function1() { // from class: androidx.compose.material3.AndroidAlertDialog_androidKt$BasicAlertDialog$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.m(vVar, strL);
                            }
                        };
                        c0691n3.d0(objJ);
                    }
                    c0691n3.q(false);
                    androidx.compose.ui.p pVarF0 = pVarN.f0(androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, (Function1) objJ));
                    Function2 function3 = function2;
                    c0691n3.U(733328855);
                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n3);
                    c0691n3.U(-1323940314);
                    int i15 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar2 = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar2);
                    } else {
                        c0691n3.g0();
                    }
                    C0663c.R(c0691n3, hC, C0775g.f11722f);
                    C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function4 = C0775g.f11723g;
                    if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i15))) {
                        androidx.appcompat.widget.d1.v(i15, c0691n3, i15, function4);
                    }
                    androidx.appcompat.widget.d1.y(c0691n3, aVarL, c0691n3, 0, 2058660585);
                    androidx.appcompat.widget.d1.D(function3, c0691n3, 0, false, true);
                    c0691n3.q(false);
                    c0691n3.q(false);
                }
            }), c0691n, (i11 & 14) | 384 | ((i11 >> 3) & 112), 0);
            jVar2 = jVar3;
        }
        final androidx.compose.ui.p pVar2 = pVar;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.AndroidAlertDialog_androidKt$BasicAlertDialog$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i14) {
                    AbstractC0606o.a(aVar, pVar2, jVar2, function2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }
}
