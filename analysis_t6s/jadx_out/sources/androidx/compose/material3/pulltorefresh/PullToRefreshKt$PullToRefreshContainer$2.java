package androidx.compose.material3.pulltorefresh;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.foundation.layout.j0;
import androidx.compose.material3.AbstractC0572h0;
import androidx.compose.material3.AbstractC0640v0;
import androidx.compose.material3.C0562f0;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.runtime.Q0;
import androidx.compose.ui.graphics.C;
import androidx.compose.ui.graphics.D;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.W;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.H;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.p;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.h;
import kotlin.m;
import p051dc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class PullToRefreshKt$PullToRefreshContainer$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ o $indicator;
    final /* synthetic */ p $modifier;
    final /* synthetic */ W $shape;
    final /* synthetic */ d $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PullToRefreshKt$PullToRefreshContainer$2(d dVar, p pVar, o oVar, W w, long j, long j2, int i3, int i10) {
        super(2);
        this.$state = dVar;
        this.$modifier = pVar;
        this.$indicator = oVar;
        this.$shape = w;
        this.$containerColor = j;
        this.$contentColor = j2;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        final long j;
        final W w;
        final d dVar;
        o oVar;
        long j2;
        final d dVar2 = this.$state;
        p pVar = this.$modifier;
        o oVar2 = this.$indicator;
        W w3 = this.$shape;
        long j3 = this.$containerColor;
        long j9 = this.$contentColor;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        float f10 = c.f10397a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-801976958);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.f(dVar2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i12 = i11 & 2;
        if (i12 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.f(pVar) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.h(oVar2) ? 256 : 128;
        }
        int i14 = i11 & 8;
        if (i14 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.f(w3) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i11 & 16) == 0 && c0691n.e(j3)) ? 16384 : 8192;
        }
        if ((196608 & iV) == 0) {
            i10 |= ((i11 & 32) == 0 && c0691n.e(j9)) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((74899 & i10) == 74898 && c0691n.z()) {
            c0691n.N();
            j2 = j9;
            j = j3;
            w = w3;
            oVar = oVar2;
            dVar = dVar2;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i12 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i13 != 0) {
                    oVar2 = a.f10394a;
                }
                if (i14 != 0) {
                    w3 = b.f10396b;
                }
                if ((i11 & 16) != 0) {
                    b bVar = b.f10395a;
                    c0691n.U(1066257972);
                    j3 = ((C0562f0) c0691n.k(AbstractC0572h0.f10251a)).f10161G;
                    c0691n.q(false);
                }
                if ((i11 & 32) != 0) {
                    b bVar2 = b.f10395a;
                    c0691n.U(813427380);
                    j9 = ((C0562f0) c0691n.k(AbstractC0572h0.f10251a)).f10211s;
                    c0691n.q(false);
                }
            } else {
                c0691n.N();
            }
            long j10 = j9;
            final o oVar3 = oVar2;
            j = j3;
            w = w3;
            c0691n.r();
            c0691n.U(751291370);
            Object objJ = c0691n.J();
            if (objJ == C0681i.f10754a) {
                objJ = C0663c.A(new p051dc.a() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$showElevation$1$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Boolean invoke() {
                        return Boolean.valueOf(((f) dVar2).c.k() > 1.0f || ((f) dVar2).a());
                    }
                });
                c0691n.d0(objJ);
            }
            final Q0 q3 = (Q0) objJ;
            c0691n.q(false);
            dVar = dVar2;
            final p pVar2 = pVar;
            C0663c.a(androidx.compose.foundation.text.o.f(j10, AbstractC0640v0.f10525a), androidx.compose.runtime.internal.b.b(c0691n, 935555266, new Function2() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i15) {
                    if ((i15 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    p pVarL = j0.l(pVar2, c.f10399d);
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(-1737250521);
                    boolean zF = c0691n3.f(dVar);
                    final d dVar3 = dVar;
                    Object objJ2 = c0691n3.J();
                    if (zF || objJ2 == C0681i.f10754a) {
                        objJ2 = new Function1() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1$1$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((D) obj);
                                return m.f33901a;
                            }

                            public final void invoke(D d10) {
                                T t3 = (T) d10;
                                t3.r(((f) dVar3).c.k() - F.f.b(t3.f11141n));
                            }
                        };
                        c0691n3.d0(objJ2);
                    }
                    c0691n3.q(false);
                    p pVarC = AbstractC0446i.c(androidx.compose.ui.draw.f.h(C.l(pVarL, (Function1) objJ2), ((Boolean) q3.getValue()).booleanValue() ? c.f10400e : 0, w, true), j, w);
                    o oVar4 = oVar3;
                    d dVar4 = dVar;
                    c0691n3.U(733328855);
                    H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n3);
                    c0691n3.U(-1323940314);
                    int i16 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar);
                    } else {
                        c0691n3.g0();
                    }
                    C0663c.R(c0691n3, hC, C0775g.f11722f);
                    C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function2 = C0775g.f11723g;
                    if (c0691n3.f10797O || !h.b(c0691n3.J(), Integer.valueOf(i16))) {
                        d1.v(i16, c0691n3, i16, function2);
                    }
                    d1.y(c0691n3, aVarL, c0691n3, 0, 2058660585);
                    oVar4.invoke(dVar4, c0691n3, 0);
                    d1.A(c0691n3, false, true, false, false);
                }
            }), c0691n, 56);
            pVar = pVar2;
            oVar = oVar3;
            j2 = j10;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new PullToRefreshKt$PullToRefreshContainer$2(dVar, pVar, oVar, w, j, j2, iV, i11);
        }
    }
}
