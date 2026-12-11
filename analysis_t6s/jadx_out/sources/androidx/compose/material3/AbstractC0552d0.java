package androidx.compose.material3;

import androidx.compose.animation.core.C0373a;
import androidx.compose.animation.core.C0380h;
import androidx.compose.foundation.C0491q;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.foundation.layout.C0456g;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0698q0;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: renamed from: androidx.compose.material3.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0552d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f10128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.compose.foundation.layout.W f10129b;
    public static final androidx.compose.foundation.layout.W c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.foundation.layout.W f10130d;

    static {
        float f10 = 8;
        f10128a = f10;
        f10129b = AbstractC0451b.b(f10, 2);
        c = AbstractC0451b.b(f10, 2);
        f10130d = AbstractC0451b.b(f10, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v33, types: [androidx.compose.material3.ChipKt$Chip$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r9v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    public static final void a(final androidx.compose.ui.p pVar, final p051dc.a aVar, final boolean z10, final Function2 function2, final androidx.compose.ui.text.B b10, final long j, final Function2 function3, final Function2 function4, final androidx.compose.ui.graphics.W w, final C0537a0 c0537a0, final C0542b0 c0542b0, final C0491q c0491q, final float f10, final androidx.compose.foundation.layout.U u3, final androidx.compose.foundation.interaction.m mVar, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        int i12;
        float f11;
        float f12;
        C0373a c0373a;
        T.e eVar;
        boolean z11;
        C0380h c0380h;
        ?? r10;
        C0691n c0691n;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(1400504719);
        if ((i3 & 6) == 0) {
            i11 = (c0691n2.f(pVar) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        if ((i3 & 48) == 0) {
            i11 |= c0691n2.h(aVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i11 |= c0691n2.g(z10) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i11 |= c0691n2.h(function2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i11 |= c0691n2.f(b10) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i11 |= c0691n2.e(j) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((i3 & 1572864) == 0) {
            i11 |= c0691n2.h(function3) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i11 |= c0691n2.h(function4) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i11 |= c0691n2.f(w) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i11 |= c0691n2.f(c0537a0) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
        }
        if ((i10 & 6) == 0) {
            i12 = i10 | (c0691n2.f(c0542b0) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c0691n2.f(c0491q) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= c0691n2.c(f10) ? 256 : 128;
        }
        int i13 = i11;
        if ((i10 & 3072) == 0) {
            i12 |= c0691n2.f(u3) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c0691n2.f(mVar) ? 16384 : 8192;
        }
        int i14 = i12;
        if ((i13 & 306783379) == 306783378 && (i14 & 9363) == 9362 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
        } else {
            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(pVar, false, new Function1() { // from class: androidx.compose.material3.ChipKt$Chip$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                    androidx.compose.ui.semantics.t.p(vVar, 0);
                }
            });
            long j2 = z10 ? c0537a0.f10088a : c0537a0.f10091e;
            if (c0542b0 != null) {
                f11 = z10 ? c0542b0.f10106a : c0542b0.f10110f;
            } else {
                f11 = 0;
            }
            float f13 = f11;
            c0691n2.U(64045604);
            if (c0542b0 == null) {
                i13 = i13;
                c0380h = null;
                r10 = 0;
            } else {
                int i15 = ((i13 >> 6) & 14) | ((i14 >> 9) & 112) | ((i14 << 6) & 896);
                c0691n2.U(1881877139);
                c0691n2.U(-2071499570);
                c0691n2.U(-1373742275);
                Object objJ = c0691n2.J();
                Object obj = C0681i.f10754a;
                if (objJ == obj) {
                    objJ = new androidx.compose.runtime.snapshots.p();
                    c0691n2.d0(objJ);
                }
                androidx.compose.runtime.snapshots.p pVar2 = (androidx.compose.runtime.snapshots.p) objJ;
                Object objI = androidx.appcompat.widget.d1.i(-1373742197, c0691n2, false);
                if (objI == obj) {
                    objI = C0663c.J(null, androidx.compose.runtime.T.f10671f);
                    c0691n2.d0(objI);
                }
                InterfaceC0662b0 interfaceC0662b0 = (InterfaceC0662b0) objI;
                c0691n2.q(false);
                c0691n2.U(-1373742107);
                boolean z12 = true;
                boolean z13 = (((i15 & 112) ^ 48) > 32 && c0691n2.f(mVar)) || (i15 & 48) == 32;
                Object objJ2 = c0691n2.J();
                if (z13 || objJ2 == obj) {
                    objJ2 = new ChipElevation$animateElevation$1$1(mVar, pVar2, null);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                C0663c.e(c0691n2, mVar, (Function2) objJ2);
                androidx.compose.foundation.interaction.k kVar = (androidx.compose.foundation.interaction.k) kotlin.collections.s.M0(pVar2);
                if (!z10) {
                    f12 = c0542b0.f10110f;
                } else if (kVar instanceof androidx.compose.foundation.interaction.p) {
                    f12 = c0542b0.f10107b;
                } else if (kVar instanceof androidx.compose.foundation.interaction.i) {
                    f12 = c0542b0.f10108d;
                } else if (kVar instanceof androidx.compose.foundation.interaction.f) {
                    f12 = c0542b0.c;
                } else {
                    f12 = kVar instanceof androidx.compose.foundation.interaction.b ? c0542b0.f10109e : c0542b0.f10106a;
                }
                c0691n2.U(-1373740122);
                Object objJ3 = c0691n2.J();
                if (objJ3 == obj) {
                    objJ3 = new C0373a(new T.e(f12), androidx.compose.animation.core.b0.c, null, 12);
                    c0691n2.d0(objJ3);
                }
                C0373a c0373a2 = (C0373a) objJ3;
                c0691n2.q(false);
                T.e eVar2 = new T.e(f12);
                c0691n2.U(-1373740038);
                boolean zH = c0691n2.h(c0373a2) | c0691n2.c(f12);
                if ((((i15 & 14) ^ 6) <= 4 || !c0691n2.g(z10)) && (i15 & 6) != 4) {
                    z12 = false;
                }
                boolean zH2 = zH | z12 | c0691n2.h(kVar);
                Object objJ4 = c0691n2.J();
                if (zH2 || objJ4 == obj) {
                    c0373a = c0373a2;
                    eVar = eVar2;
                    z11 = false;
                    ChipElevation$animateElevation$2$1 chipElevation$animateElevation$2$1 = new ChipElevation$animateElevation$2$1(c0373a, f12, z10, kVar, interfaceC0662b0, null);
                    c0691n2.d0(chipElevation$animateElevation$2$1);
                    objJ4 = chipElevation$animateElevation$2$1;
                } else {
                    c0373a = c0373a2;
                    eVar = eVar2;
                    z11 = false;
                }
                c0691n2.q(z11);
                C0663c.e(c0691n2, eVar, (Function2) objJ4);
                c0380h = c0373a.c;
                c0691n2.q(z11);
                c0691n2.q(z11);
                r10 = z11;
            }
            c0691n2.q(r10);
            C0691n c0691n3 = c0691n2;
            AbstractC0550c3.d(aVar, pVarB, z10, w, j2, 0L, f13, c0380h != null ? ((T.e) c0380h.f8246b.getValue()).f4783a : (float) r10, c0491q, mVar, androidx.compose.runtime.internal.b.b(c0691n3, -1985962652, new Function2() { // from class: androidx.compose.material3.ChipKt$Chip$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i16) {
                    if ((i16 & 3) == 2) {
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        if (c0691n4.z()) {
                            c0691n4.N();
                            return;
                        }
                    }
                    Function2 function5 = function2;
                    androidx.compose.ui.text.B b11 = b10;
                    long j3 = j;
                    Function2 function6 = function3;
                    Function2 function7 = function4;
                    C0537a0 c0537a1 = c0537a0;
                    boolean z14 = z10;
                    AbstractC0552d0.c(function5, b11, j3, function6, null, function7, z14 ? c0537a1.c : c0537a1.f10093g, z14 ? c0537a1.f10090d : c0537a1.f10094h, f10, u3, interfaceC0683j2, 24576);
                }
            }), c0691n3, ((i13 >> 15) & 7168) | ((i13 >> 3) & 14) | (i13 & 896) | ((i14 << 21) & 234881024) | (1879048192 & (i14 << 15)), 32);
            c0691n = c0691n3;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ChipKt$Chip$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i16) {
                    AbstractC0552d0.a(pVar, aVar, z10, function2, b10, j, function3, function4, w, c0537a0, c0542b0, c0491q, f10, u3, mVar, interfaceC0683j2, C0663c.V(i3 | 1), C0663c.V(i10));
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v25, types: [androidx.compose.material3.ChipKt$SelectableChip$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v42 */
    public static final void b(final boolean z10, final androidx.compose.ui.p pVar, final p051dc.a aVar, final boolean z11, final Function2 function2, final androidx.compose.ui.text.B b10, final Function2 function3, final Function2 function4, final Function2 function5, final androidx.compose.ui.graphics.W w, final B2 b11, final C2 c10, final C0491q c0491q, final float f10, final androidx.compose.foundation.layout.U u3, final androidx.compose.foundation.interaction.m mVar, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        int i12;
        int i13;
        long j;
        float f11;
        float f12;
        boolean z12;
        C0380h c0380h;
        ?? r3;
        C0691n c0691n;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(402951308);
        if ((i3 & 6) == 0) {
            i11 = (c0691n2.g(z10) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        if ((i3 & 48) == 0) {
            i11 |= c0691n2.f(pVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i11 |= c0691n2.h(aVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i11 |= c0691n2.g(z11) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i11 |= c0691n2.h(function2) ? 16384 : 8192;
        }
        int i14 = i3 & 196608;
        int i15 = DataUtil.SIZE_64K;
        if (i14 == 0) {
            i11 |= c0691n2.f(b10) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i11 |= c0691n2.h(function3) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i11 |= c0691n2.h(function4) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i11 |= c0691n2.h(function5) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i11 |= c0691n2.f(w) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
        }
        if ((i10 & 6) == 0) {
            i12 = i10 | (c0691n2.f(b11) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c0691n2.f(c10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= c0691n2.f(c0491q) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c0691n2.c(f10) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c0691n2.f(u3) ? 16384 : 8192;
        }
        if ((i10 & 196608) == 0) {
            if (c0691n2.f(mVar)) {
                i15 = 131072;
            }
            i12 |= i15;
        }
        int i16 = i11;
        if ((i11 & 306783379) == 306783378 && (i12 & 74899) == 74898 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
        } else {
            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(pVar, false, new Function1() { // from class: androidx.compose.material3.ChipKt$SelectableChip$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                    androidx.compose.ui.semantics.t.p(vVar, 1);
                }
            });
            int i17 = (i16 >> 9) & 14;
            b11.getClass();
            c0691n2.U(-2126903408);
            if (z11) {
                i13 = i17;
                j = !z10 ? b11.f9804a : b11.f9811i;
            } else {
                i13 = i17;
                j = z10 ? b11.j : b11.f9807e;
            }
            InterfaceC0662b0 interfaceC0662b0N = C0663c.N(new C0737u(j), c0691n2);
            c0691n2.q(false);
            long j2 = ((C0737u) interfaceC0662b0N.getValue()).f11265a;
            if (c10 != null) {
                f11 = z11 ? c10.f9819a : c10.f9823f;
            } else {
                f11 = 0;
            }
            float f13 = f11;
            c0691n2.U(1036687729);
            if (c10 == null) {
                j2 = j2;
                r3 = 0;
                c0380h = null;
            } else {
                int i18 = i13 | ((i12 >> 12) & 112) | ((i12 << 3) & 896);
                c0691n2.U(-1888175651);
                c0691n2.U(664514136);
                c0691n2.U(-699454716);
                Object objJ = c0691n2.J();
                Object obj = C0681i.f10754a;
                if (objJ == obj) {
                    objJ = new androidx.compose.runtime.snapshots.p();
                    c0691n2.d0(objJ);
                }
                androidx.compose.runtime.snapshots.p pVar2 = (androidx.compose.runtime.snapshots.p) objJ;
                Object objI = androidx.appcompat.widget.d1.i(-699454638, c0691n2, false);
                if (objI == obj) {
                    objI = C0663c.J(null, androidx.compose.runtime.T.f10671f);
                    c0691n2.d0(objI);
                }
                InterfaceC0662b0 interfaceC0662b0 = (InterfaceC0662b0) objI;
                c0691n2.q(false);
                c0691n2.U(-699454548);
                boolean z13 = true;
                boolean z14 = (((i18 & 112) ^ 48) > 32 && c0691n2.f(mVar)) || (i18 & 48) == 32;
                Object objJ2 = c0691n2.J();
                if (z14 || objJ2 == obj) {
                    objJ2 = new SelectableChipElevation$animateElevation$1$1(mVar, pVar2, null);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                C0663c.e(c0691n2, mVar, (Function2) objJ2);
                androidx.compose.foundation.interaction.k kVar = (androidx.compose.foundation.interaction.k) kotlin.collections.s.M0(pVar2);
                if (!z11) {
                    f12 = c10.f9823f;
                } else if (kVar instanceof androidx.compose.foundation.interaction.p) {
                    f12 = c10.f9820b;
                } else if (kVar instanceof androidx.compose.foundation.interaction.i) {
                    f12 = c10.f9821d;
                } else if (kVar instanceof androidx.compose.foundation.interaction.f) {
                    f12 = c10.c;
                } else {
                    f12 = kVar instanceof androidx.compose.foundation.interaction.b ? c10.f9822e : c10.f9819a;
                }
                float f14 = f12;
                c0691n2.U(-699452563);
                Object objJ3 = c0691n2.J();
                if (objJ3 == obj) {
                    objJ3 = new C0373a(new T.e(f14), androidx.compose.animation.core.b0.c, null, 12);
                    c0691n2.d0(objJ3);
                }
                C0373a c0373a = (C0373a) objJ3;
                c0691n2.q(false);
                T.e eVar = new T.e(f14);
                c0691n2.U(-699452479);
                boolean zH = c0691n2.h(c0373a) | c0691n2.c(f14);
                if ((((i18 & 14) ^ 6) <= 4 || !c0691n2.g(z11)) && (i18 & 6) != 4) {
                    z13 = false;
                }
                boolean zH2 = zH | z13 | c0691n2.h(kVar);
                Object objJ4 = c0691n2.J();
                if (zH2 || objJ4 == obj) {
                    z12 = false;
                    SelectableChipElevation$animateElevation$2$1 selectableChipElevation$animateElevation$2$1 = new SelectableChipElevation$animateElevation$2$1(c0373a, f14, z11, kVar, interfaceC0662b0, null);
                    c0691n2.d0(selectableChipElevation$animateElevation$2$1);
                    objJ4 = selectableChipElevation$animateElevation$2$1;
                } else {
                    z12 = false;
                }
                c0691n2.q(z12);
                C0663c.e(c0691n2, eVar, (Function2) objJ4);
                c0380h = c0373a.c;
                c0691n2.q(z12);
                c0691n2.q(z12);
                r3 = z12;
            }
            c0691n2.q(r3);
            C0691n c0691n3 = c0691n2;
            AbstractC0550c3.b(z10, aVar, pVarB, z11, w, j2, 0L, f13, c0380h != null ? ((T.e) c0380h.f8246b.getValue()).f4783a : (float) r3, c0491q, mVar, androidx.compose.runtime.internal.b.b(c0691n2, -577614814, new Function2() { // from class: androidx.compose.material3.ChipKt$SelectableChip$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                    long j3;
                    long j9;
                    long j10;
                    if ((i19 & 3) == 2) {
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        if (c0691n4.z()) {
                            c0691n4.N();
                            return;
                        }
                    }
                    B2 b12 = b11;
                    boolean z15 = z11;
                    boolean z16 = z10;
                    if (z15) {
                        j3 = !z16 ? b12.f9805b : b12.k;
                    } else {
                        j3 = b12.f9808f;
                    }
                    long j11 = j3;
                    if (z15) {
                        j9 = !z16 ? b12.c : b12.f9812l;
                    } else {
                        j9 = b12.f9809g;
                    }
                    long j12 = j9;
                    if (z15) {
                        j10 = !z16 ? b12.f9806d : b12.f9813m;
                    } else {
                        j10 = b12.f9810h;
                    }
                    AbstractC0552d0.c(function2, b10, j11, function3, function4, function5, j12, j10, f10, u3, interfaceC0683j2, 0);
                }
            }), c0691n3, (i16 & 14) | ((i16 >> 3) & 112) | (i16 & 7168) | ((i16 >> 15) & 57344) | ((i12 << 21) & 1879048192), 64);
            c0691n = c0691n3;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ChipKt$SelectableChip$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                    AbstractC0552d0.b(z10, pVar, aVar, z11, function2, b10, function3, function4, function5, w, b11, c10, c0491q, f10, u3, mVar, interfaceC0683j2, C0663c.V(i3 | 1), C0663c.V(i10));
                }
            };
        }
    }

    /* JADX WARN: Type inference failed for: r15v3, types: [androidx.compose.material3.ChipKt$ChipContent$1, kotlin.jvm.internal.Lambda] */
    public static final void c(final Function2 function2, final androidx.compose.ui.text.B b10, final long j, final Function2 function3, final Function2 function4, final Function2 function5, final long j2, final long j3, final float f10, final androidx.compose.foundation.layout.U u3, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        Function2 function6;
        Function2 function7;
        Function2 function8;
        long j9;
        long j10;
        float f11;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-782878228);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.h(function2) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.f(b10) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.e(j) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            function6 = function3;
            i10 |= c0691n.h(function6) ? 2048 : 1024;
        } else {
            function6 = function3;
        }
        if ((i3 & 24576) == 0) {
            function7 = function4;
            i10 |= c0691n.h(function7) ? 16384 : 8192;
        } else {
            function7 = function4;
        }
        if ((196608 & i3) == 0) {
            function8 = function5;
            i10 |= c0691n.h(function8) ? 131072 : DataUtil.SIZE_64K;
        } else {
            function8 = function5;
        }
        if ((1572864 & i3) == 0) {
            j9 = j2;
            i10 |= c0691n.e(j9) ? 1048576 : 524288;
        } else {
            j9 = j2;
        }
        if ((12582912 & i3) == 0) {
            j10 = j3;
            i10 |= c0691n.e(j10) ? 8388608 : 4194304;
        } else {
            j10 = j3;
        }
        if ((100663296 & i3) == 0) {
            f11 = f10;
            i10 |= c0691n.c(f11) ? 67108864 : 33554432;
        } else {
            f11 = f10;
        }
        if ((805306368 & i3) == 0) {
            i10 |= c0691n.f(u3) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
        }
        if ((i10 & 306783379) == 306783378 && c0691n.z()) {
            c0691n.N();
        } else {
            final Function2 function9 = function6;
            final Function2 function10 = function7;
            final Function2 function11 = function8;
            final long j11 = j9;
            final long j12 = j10;
            final float f12 = f11;
            C0663c.b(new C0698q0[]{androidx.compose.foundation.text.o.f(j, AbstractC0640v0.f10525a), z3.f10598a.b(b10)}, androidx.compose.runtime.internal.b.b(c0691n, 1748799148, new Function2() { // from class: androidx.compose.material3.ChipKt$ChipContent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Code duplicated, block: B:25:0x00a9  */
                /* JADX WARN: Code duplicated, block: B:27:0x00d0  */
                /* JADX WARN: Code duplicated, block: B:28:0x00d4  */
                /* JADX WARN: Code duplicated, block: B:31:0x00e1  */
                /* JADX WARN: Code duplicated, block: B:35:0x00f4  */
                /* JADX WARN: Code duplicated, block: B:38:0x00fd  */
                /* JADX WARN: Code duplicated, block: B:40:0x010c  */
                /* JADX WARN: Code duplicated, block: B:42:0x010f  */
                /* JADX WARN: Code duplicated, block: B:43:0x0124  */
                /* JADX WARN: Code duplicated, block: B:47:0x0166  */
                /* JADX WARN: Code duplicated, block: B:48:0x016a  */
                /* JADX WARN: Code duplicated, block: B:55:0x018a  */
                /* JADX WARN: Code duplicated, block: B:58:0x01a6  */
                /* JADX WARN: Code duplicated, block: B:60:0x01cf  */
                /* JADX WARN: Code duplicated, block: B:61:0x01d3  */
                /* JADX WARN: Code duplicated, block: B:68:0x01f3  */
                /* JADX WARN: Code duplicated, block: B:70:0x020f  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r13v14 */
                /* JADX WARN: Type inference failed for: r13v18 */
                /* JADX WARN: Type inference failed for: r13v8, types: [boolean, int] */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) {
                    Function2 function12;
                    int i12;
                    boolean z10;
                    ?? r13;
                    int i13;
                    boolean z11;
                    boolean z12;
                    int i14;
                    androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
                    if ((i11 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    float f13 = f12;
                    androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
                    androidx.compose.ui.p pVarM = AbstractC0451b.m(androidx.compose.foundation.layout.j0.b(mVar, CropImageView.DEFAULT_ASPECT_RATIO, f13, 1), u3);
                    C0547c0 c0547c0 = C0547c0.f10119b;
                    Function2 function13 = function10;
                    Function2 function14 = function9;
                    Function2 function15 = function11;
                    long j13 = j11;
                    Function2 function16 = function2;
                    long j14 = j12;
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(-1323940314);
                    int i15 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarM);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar);
                    } else {
                        c0691n3.g0();
                    }
                    Function2 function17 = C0775g.f11722f;
                    C0663c.R(c0691n3, c0547c0, function17);
                    Function2 function18 = C0775g.f11721e;
                    C0663c.R(c0691n3, interfaceC0688l0M, function18);
                    Function2 function19 = C0775g.f11723g;
                    if (!c0691n3.f10797O) {
                        function12 = function16;
                        if (!kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i15))) {
                        }
                        androidx.appcompat.widget.d1.y(c0691n3, aVarL, c0691n3, 0, 2058660585);
                        c0691n3.U(651014582);
                        if (function13 == null || function14 != null) {
                            androidx.compose.ui.p pVarK = AbstractC0760q.k(mVar, "leadingIcon");
                            c0691n3.U(733328855);
                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n3);
                            c0691n3.U(-1323940314);
                            i12 = c0691n3.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M2 = c0691n3.m();
                            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarK);
                            c0691n3.X();
                            if (c0691n3.f10797O) {
                                c0691n3.l(aVar);
                            } else {
                                c0691n3.g0();
                            }
                            C0663c.R(c0691n3, hC, function17);
                            C0663c.R(c0691n3, interfaceC0688l0M2, function18);
                            if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i12))) {
                                androidx.appcompat.widget.d1.v(i12, c0691n3, i12, function19);
                            }
                            androidx.appcompat.widget.d1.y(c0691n3, aVarL2, c0691n3, 0, 2058660585);
                            if (function13 != null) {
                                c0691n3.U(1725997334);
                                function13.invoke(c0691n3, 0);
                                z10 = false;
                                c0691n3.q(false);
                            } else {
                                z10 = false;
                                z10 = false;
                                if (function14 != null) {
                                    c0691n3.U(1725997437);
                                    C0663c.a(androidx.compose.foundation.text.o.f(j13, AbstractC0640v0.f10525a), function14, c0691n3, 8);
                                    c0691n3.q(false);
                                } else {
                                    c0691n3.U(1725997699);
                                    c0691n3.q(false);
                                }
                            }
                            androidx.appcompat.widget.d1.A(c0691n3, z10, true, z10, z10);
                            r13 = z10;
                        } else {
                            r13 = 0;
                        }
                        c0691n3.q(r13);
                        androidx.compose.ui.p pVarO = AbstractC0451b.o(AbstractC0760q.k(mVar, AnnotatedPrivateKey.LABEL), AbstractC0552d0.f10128a, (float) r13);
                        C0456g c0456g = AbstractC0460k.f8723a;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        c0691n3.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n3);
                        c0691n3.U(-1323940314);
                        i13 = c0691n3.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M3 = c0691n3.m();
                        androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(pVarO);
                        c0691n3.X();
                        if (c0691n3.f10797O) {
                            c0691n3.l(aVar);
                        } else {
                            c0691n3.g0();
                        }
                        C0663c.R(c0691n3, hA, function17);
                        C0663c.R(c0691n3, interfaceC0688l0M3, function18);
                        if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i13))) {
                            androidx.appcompat.widget.d1.v(i13, c0691n3, i13, function19);
                        }
                        androidx.appcompat.widget.d1.y(c0691n3, aVarL3, c0691n3, 0, 2058660585);
                        z11 = false;
                        androidx.appcompat.widget.d1.D(function12, c0691n3, 0, false, true);
                        c0691n3.q(false);
                        c0691n3.q(false);
                        c0691n3.U(-313041276);
                        if (function15 != null) {
                            androidx.compose.ui.p pVarK2 = AbstractC0760q.k(mVar, "trailingIcon");
                            c0691n3.U(733328855);
                            androidx.compose.ui.layout.H hC2 = AbstractC0463n.c(iVar, false, c0691n3);
                            c0691n3.U(-1323940314);
                            i14 = c0691n3.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M4 = c0691n3.m();
                            androidx.compose.runtime.internal.a aVarL4 = AbstractC0760q.l(pVarK2);
                            c0691n3.X();
                            if (c0691n3.f10797O) {
                                c0691n3.l(aVar);
                            } else {
                                c0691n3.g0();
                            }
                            C0663c.R(c0691n3, hC2, function17);
                            C0663c.R(c0691n3, interfaceC0688l0M4, function18);
                            if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i14))) {
                                androidx.appcompat.widget.d1.v(i14, c0691n3, i14, function19);
                            }
                            androidx.appcompat.widget.d1.y(c0691n3, aVarL4, c0691n3, 0, 2058660585);
                            C0663c.a(androidx.compose.foundation.text.o.f(j14, AbstractC0640v0.f10525a), function15, c0691n3, 8);
                            z12 = true;
                            z11 = false;
                            androidx.appcompat.widget.d1.A(c0691n3, false, true, false, false);
                        } else {
                            z12 = true;
                        }
                        androidx.appcompat.widget.d1.A(c0691n3, z11, z11, z12, z11);
                    }
                    function12 = function16;
                    androidx.appcompat.widget.d1.v(i15, c0691n3, i15, function19);
                    androidx.appcompat.widget.d1.y(c0691n3, aVarL, c0691n3, 0, 2058660585);
                    c0691n3.U(651014582);
                    if (function13 == null) {
                        androidx.compose.ui.p pVarK3 = AbstractC0760q.k(mVar, "leadingIcon");
                        c0691n3.U(733328855);
                        androidx.compose.ui.layout.H hC3 = AbstractC0463n.c(iVar, false, c0691n3);
                        c0691n3.U(-1323940314);
                        i12 = c0691n3.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M5 = c0691n3.m();
                        androidx.compose.runtime.internal.a aVarL5 = AbstractC0760q.l(pVarK3);
                        c0691n3.X();
                        if (c0691n3.f10797O) {
                            c0691n3.l(aVar);
                        } else {
                            c0691n3.g0();
                        }
                        C0663c.R(c0691n3, hC3, function17);
                        C0663c.R(c0691n3, interfaceC0688l0M5, function18);
                        if (c0691n3.f10797O) {
                            androidx.appcompat.widget.d1.v(i12, c0691n3, i12, function19);
                        } else {
                            androidx.appcompat.widget.d1.v(i12, c0691n3, i12, function19);
                        }
                        androidx.appcompat.widget.d1.y(c0691n3, aVarL5, c0691n3, 0, 2058660585);
                        if (function13 != null) {
                            c0691n3.U(1725997334);
                            function13.invoke(c0691n3, 0);
                            z10 = false;
                            c0691n3.q(false);
                        } else {
                            z10 = false;
                            z10 = false;
                            if (function14 != null) {
                                c0691n3.U(1725997437);
                                C0663c.a(androidx.compose.foundation.text.o.f(j13, AbstractC0640v0.f10525a), function14, c0691n3, 8);
                                c0691n3.q(false);
                            } else {
                                c0691n3.U(1725997699);
                                c0691n3.q(false);
                            }
                        }
                        androidx.appcompat.widget.d1.A(c0691n3, z10, true, z10, z10);
                        r13 = z10;
                    } else {
                        androidx.compose.ui.p pVarK4 = AbstractC0760q.k(mVar, "leadingIcon");
                        c0691n3.U(733328855);
                        androidx.compose.ui.layout.H hC4 = AbstractC0463n.c(iVar, false, c0691n3);
                        c0691n3.U(-1323940314);
                        i12 = c0691n3.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M6 = c0691n3.m();
                        androidx.compose.runtime.internal.a aVarL6 = AbstractC0760q.l(pVarK4);
                        c0691n3.X();
                        if (c0691n3.f10797O) {
                            c0691n3.l(aVar);
                        } else {
                            c0691n3.g0();
                        }
                        C0663c.R(c0691n3, hC4, function17);
                        C0663c.R(c0691n3, interfaceC0688l0M6, function18);
                        if (c0691n3.f10797O) {
                            androidx.appcompat.widget.d1.v(i12, c0691n3, i12, function19);
                        } else {
                            androidx.appcompat.widget.d1.v(i12, c0691n3, i12, function19);
                        }
                        androidx.appcompat.widget.d1.y(c0691n3, aVarL6, c0691n3, 0, 2058660585);
                        if (function13 != null) {
                            c0691n3.U(1725997334);
                            function13.invoke(c0691n3, 0);
                            z10 = false;
                            c0691n3.q(false);
                        } else {
                            z10 = false;
                            z10 = false;
                            if (function14 != null) {
                                c0691n3.U(1725997437);
                                C0663c.a(androidx.compose.foundation.text.o.f(j13, AbstractC0640v0.f10525a), function14, c0691n3, 8);
                                c0691n3.q(false);
                            } else {
                                c0691n3.U(1725997699);
                                c0691n3.q(false);
                            }
                        }
                        androidx.appcompat.widget.d1.A(c0691n3, z10, true, z10, z10);
                        r13 = z10;
                    }
                    c0691n3.q(r13);
                    androidx.compose.ui.p pVarO2 = AbstractC0451b.o(AbstractC0760q.k(mVar, AnnotatedPrivateKey.LABEL), AbstractC0552d0.f10128a, (float) r13);
                    C0456g c0456g2 = AbstractC0460k.f8723a;
                    androidx.compose.ui.h hVar2 = androidx.compose.ui.b.j;
                    c0691n3.U(693286680);
                    androidx.compose.ui.layout.H hA2 = androidx.compose.foundation.layout.d0.a(c0456g2, hVar2, c0691n3);
                    c0691n3.U(-1323940314);
                    i13 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M7 = c0691n3.m();
                    androidx.compose.runtime.internal.a aVarL7 = AbstractC0760q.l(pVarO2);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar);
                    } else {
                        c0691n3.g0();
                    }
                    C0663c.R(c0691n3, hA2, function17);
                    C0663c.R(c0691n3, interfaceC0688l0M7, function18);
                    if (c0691n3.f10797O) {
                        androidx.appcompat.widget.d1.v(i13, c0691n3, i13, function19);
                    } else {
                        androidx.appcompat.widget.d1.v(i13, c0691n3, i13, function19);
                    }
                    androidx.appcompat.widget.d1.y(c0691n3, aVarL7, c0691n3, 0, 2058660585);
                    z11 = false;
                    androidx.appcompat.widget.d1.D(function12, c0691n3, 0, false, true);
                    c0691n3.q(false);
                    c0691n3.q(false);
                    c0691n3.U(-313041276);
                    if (function15 != null) {
                        androidx.compose.ui.p pVarK5 = AbstractC0760q.k(mVar, "trailingIcon");
                        c0691n3.U(733328855);
                        androidx.compose.ui.layout.H hC5 = AbstractC0463n.c(iVar, false, c0691n3);
                        c0691n3.U(-1323940314);
                        i14 = c0691n3.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M8 = c0691n3.m();
                        androidx.compose.runtime.internal.a aVarL8 = AbstractC0760q.l(pVarK5);
                        c0691n3.X();
                        if (c0691n3.f10797O) {
                            c0691n3.l(aVar);
                        } else {
                            c0691n3.g0();
                        }
                        C0663c.R(c0691n3, hC5, function17);
                        C0663c.R(c0691n3, interfaceC0688l0M8, function18);
                        if (c0691n3.f10797O) {
                            androidx.appcompat.widget.d1.v(i14, c0691n3, i14, function19);
                        } else {
                            androidx.appcompat.widget.d1.v(i14, c0691n3, i14, function19);
                        }
                        androidx.appcompat.widget.d1.y(c0691n3, aVarL8, c0691n3, 0, 2058660585);
                        C0663c.a(androidx.compose.foundation.text.o.f(j14, AbstractC0640v0.f10525a), function15, c0691n3, 8);
                        z12 = true;
                        z11 = false;
                        androidx.appcompat.widget.d1.A(c0691n3, false, true, false, false);
                    } else {
                        z12 = true;
                    }
                    androidx.appcompat.widget.d1.A(c0691n3, z11, z11, z12, z11);
                }
            }), c0691n, 48);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ChipKt$ChipContent$2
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
                    AbstractC0552d0.c(function2, b10, j, function3, function4, function5, j2, j3, f10, u3, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }
}
