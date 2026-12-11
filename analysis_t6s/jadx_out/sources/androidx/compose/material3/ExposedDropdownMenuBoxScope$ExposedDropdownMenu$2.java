package androidx.compose.material3;

import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.platform.AbstractC0801d0;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ boolean $expanded;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onDismissRequest;
    final /* synthetic */ androidx.compose.foundation.k0 $scrollState;
    final /* synthetic */ AbstractC0543b1 $tmp3_rcvr;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2(AbstractC0543b1 abstractC0543b1, boolean z10, p051dc.a aVar, androidx.compose.ui.p pVar, androidx.compose.foundation.k0 k0Var, p051dc.o oVar, int i3, int i10) {
        super(2);
        this.$tmp3_rcvr = abstractC0543b1;
        this.$expanded = z10;
        this.$onDismissRequest = aVar;
        this.$modifier = pVar;
        this.$scrollState = k0Var;
        this.$content = oVar;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        androidx.compose.ui.p pVar;
        androidx.compose.foundation.k0 k0Var;
        final AbstractC0543b1 abstractC0543b1 = this.$tmp3_rcvr;
        boolean z10 = this.$expanded;
        p051dc.a aVar = this.$onDismissRequest;
        androidx.compose.ui.p pVar2 = this.$modifier;
        androidx.compose.foundation.k0 k0VarM = this.$scrollState;
        final p051dc.o oVar = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i12 = this.$$default;
        abstractC0543b1.getClass();
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1729549851);
        if ((i12 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.g(z10) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i12 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.h(aVar) ? 32 : 16;
        }
        int i13 = i12 & 4;
        if (i13 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.f(pVar2) ? 256 : 128;
        }
        if ((iV & 3072) == 0) {
            i10 |= ((i12 & 8) == 0 && c0691n.f(k0VarM)) ? 2048 : 1024;
        }
        if ((i12 & 16) != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n.h(oVar) ? 16384 : 8192;
        }
        if ((i12 & 32) != 0) {
            i10 |= 196608;
        } else if ((iV & 196608) == 0) {
            i10 |= c0691n.f(abstractC0543b1) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((74899 & i10) == 74898 && c0691n.z()) {
            c0691n.N();
            pVar = pVar2;
            k0Var = k0VarM;
            i11 = i12;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i13 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i12 & 8) != 0) {
                    k0VarM = AbstractC0446i.m(c0691n);
                    i10 &= -7169;
                }
            } else {
                c0691n.N();
                if ((i12 & 8) != 0) {
                    i10 &= -7169;
                }
            }
            final androidx.compose.ui.p pVar3 = pVar2;
            int i14 = i10;
            final androidx.compose.foundation.k0 k0Var2 = k0VarM;
            c0691n.r();
            c0691n.U(1950029224);
            Object objJ = c0691n.J();
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (objJ == t3) {
                objJ = new androidx.compose.animation.core.I(Boolean.FALSE);
                c0691n.d0(objJ);
            }
            final androidx.compose.animation.core.I i15 = (androidx.compose.animation.core.I) objJ;
            c0691n.q(false);
            i15.f8152d.setValue(Boolean.valueOf(z10));
            if (((Boolean) i15.c.getValue()).booleanValue() || ((Boolean) i15.f8152d.getValue()).booleanValue()) {
                c0691n.U(1950029423);
                Object objJ2 = c0691n.J();
                if (objJ2 == t3) {
                    objJ2 = C0663c.J(new androidx.compose.ui.graphics.c0(androidx.compose.ui.graphics.c0.f11162b), androidx.compose.runtime.T.f10671f);
                    c0691n.d0(objJ2);
                }
                final InterfaceC0662b0 interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                c0691n.q(false);
                T.b bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                c0691n.U(1950029562);
                boolean zF = c0691n.f(bVar);
                Object objJ3 = c0691n.J();
                if (zF || objJ3 == t3) {
                    objJ3 = new W0(T.f.f4784b, bVar, new Function2() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((T.j) obj, (T.j) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(T.j jVar, T.j jVar2) {
                            interfaceC0662b0.setValue(new androidx.compose.ui.graphics.c0(K1.c(jVar, jVar2)));
                        }
                    });
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                ?? r3 = new Function2() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i16) {
                        if ((i16 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        androidx.compose.animation.core.I i17 = i15;
                        InterfaceC0662b0 interfaceC0662b1 = interfaceC0662b0;
                        androidx.compose.foundation.k0 k0Var3 = k0Var2;
                        AbstractC0543b1 abstractC0543b2 = abstractC0543b1;
                        androidx.compose.ui.p pVar4 = pVar3;
                        C0553d1 c0553d1 = (C0553d1) abstractC0543b2;
                        final androidx.compose.runtime.Z z11 = c0553d1.f10132b;
                        final androidx.compose.runtime.Z z12 = c0553d1.c;
                        final boolean z13 = true;
                        K1.a(i17, interfaceC0662b1, k0Var3, AbstractC0760q.j(pVar4, new p051dc.o() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // p051dc.o
                            public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                return m223invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                            public final androidx.compose.ui.layout.I m223invoke3p2s80s(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
                                int iN = kotlin.reflect.full.a.n(((androidx.compose.runtime.G0) z11).k(), j2);
                                int iM = kotlin.reflect.full.a.m(((androidx.compose.runtime.G0) z12).k(), j2);
                                int iK = z13 ? iN : T.a.k(j2);
                                if (!z13) {
                                    iN = T.a.i(j2);
                                }
                                final androidx.compose.ui.layout.V vC = g3.C(T.a.b(iK, j2, iN, 0, iM, 4));
                                return j.S(vC.f11483a, vC.f11484b, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1.1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.layout.U) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(androidx.compose.ui.layout.U u3) {
                                        androidx.compose.ui.layout.U.d(u3, vC, 0, 0);
                                    }
                                });
                            }
                        }), oVar, interfaceC0683j2, 48, 0);
                    }
                };
                abstractC0543b1 = abstractC0543b1;
                i11 = i12;
                androidx.compose.material3.internal.d.a(aVar, (W0) objJ3, androidx.compose.runtime.internal.b.b(c0691n, 723773237, r3), c0691n, ((i14 >> 3) & 14) | 384, 0);
            } else {
                i11 = i12;
            }
            pVar = pVar3;
            k0Var = k0Var2;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2(abstractC0543b1, z10, aVar, pVar, k0Var, oVar, iV, i11);
        }
    }
}
