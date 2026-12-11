package androidx.compose.material3;

import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.material3.o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0610o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0610o3 f10385a = new C0610o3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f10386b = 52;

    public static long c(InterfaceC0683j interfaceC0683j) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-2069154037);
        long jD = AbstractC0572h0.d(p285y.N.f38636d, c0691n);
        c0691n.q(false);
        return jD;
    }

    public static long d(InterfaceC0683j interfaceC0683j) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(1410362619);
        long jD = AbstractC0572h0.d(p285y.N.f38638f, c0691n);
        c0691n.q(false);
        return jD;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    public final void a(float f10, float f11, final int i3, final int i10, long j, InterfaceC0683j interfaceC0683j, androidx.compose.ui.p pVar, androidx.compose.ui.graphics.W w) {
        final androidx.compose.ui.p pVar2;
        int i11;
        long jD;
        androidx.compose.ui.graphics.W w3;
        androidx.compose.ui.p pVar3;
        float f12;
        final float f13;
        final float f14;
        final long j2;
        final androidx.compose.ui.graphics.W w10;
        C0699r0 c0699r0S;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1895596205);
        int i12 = i10 & 1;
        if (i12 != 0) {
            i11 = i3 | 6;
            pVar2 = pVar;
        } else if ((i3 & 6) == 0) {
            pVar2 = pVar;
            i11 = (c0691n.f(pVar2) ? 4 : 2) | i3;
        } else {
            pVar2 = pVar;
            i11 = i3;
        }
        int i13 = i10 & 2;
        if (i13 != 0) {
            i11 |= 48;
        } else if ((i3 & 48) == 0) {
            i11 |= c0691n.c(f10) ? 32 : 16;
        }
        int i14 = i10 & 4;
        if (i14 != 0) {
            i11 |= 384;
        } else if ((i3 & 384) == 0) {
            i11 |= c0691n.c(f11) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            jD = j;
            i11 |= ((i10 & 8) == 0 && c0691n.e(jD)) ? 2048 : 1024;
        } else {
            jD = j;
        }
        int i15 = i10 & 16;
        if (i15 == 0) {
            if ((i3 & 24576) == 0) {
                w3 = w;
                i11 |= c0691n.f(w3) ? 16384 : 8192;
            }
            if ((i11 & 9363) == 9362 || !c0691n.z()) {
                c0691n.P();
                if ((i3 & 1) != 0 || c0691n.y()) {
                    if (i12 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i13 != 0) {
                        f10 = 24;
                    }
                    if (i14 != 0) {
                        f12 = p285y.N.f38635b;
                    } else {
                        f12 = f11;
                    }
                    if ((i10 & 8) != 0) {
                        jD = AbstractC0572h0.d(p285y.N.f38634a, c0691n);
                    }
                    if (i15 != 0) {
                        w3 = p285y.N.c;
                    }
                } else {
                    c0691n.N();
                    f12 = f11;
                    pVar3 = pVar2;
                }
                c0691n.r();
                AbstractC0451b.d(c0691n, AbstractC0446i.c(androidx.compose.foundation.layout.j0.k(androidx.compose.foundation.layout.j0.f(pVar3, f12), f10), jD, w3));
                pVar2 = pVar3;
                f13 = f12;
            } else {
                c0691n.N();
                f13 = f11;
            }
            f14 = f10;
            j2 = jD;
            w10 = w3;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TabRowDefaults$PrimaryIndicator$1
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
                        C0610o3 c0610o3 = this.$tmp0_rcvr;
                        androidx.compose.ui.p pVar4 = pVar2;
                        c0610o3.a(f14, f13, C0663c.V(i3 | 1), i10, j2, interfaceC0683j2, pVar4, w10);
                    }
                };
            }
        }
        i11 |= 24576;
        w3 = w;
        if ((i11 & 9363) == 9362) {
            c0691n.P();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i13 != 0) {
                    f10 = 24;
                }
                if (i14 != 0) {
                    f12 = p285y.N.f38635b;
                } else {
                    f12 = f11;
                }
                if ((i10 & 8) != 0) {
                    jD = AbstractC0572h0.d(p285y.N.f38634a, c0691n);
                }
                if (i15 != 0) {
                    w3 = p285y.N.c;
                }
            } else {
                if (i12 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i13 != 0) {
                    f10 = 24;
                }
                if (i14 != 0) {
                    f12 = p285y.N.f38635b;
                } else {
                    f12 = f11;
                }
                if ((i10 & 8) != 0) {
                    jD = AbstractC0572h0.d(p285y.N.f38634a, c0691n);
                }
                if (i15 != 0) {
                    w3 = p285y.N.c;
                }
            }
            c0691n.r();
            AbstractC0451b.d(c0691n, AbstractC0446i.c(androidx.compose.foundation.layout.j0.k(androidx.compose.foundation.layout.j0.f(pVar3, f12), f10), jD, w3));
            pVar2 = pVar3;
            f13 = f12;
        } else {
            c0691n.P();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i13 != 0) {
                    f10 = 24;
                }
                if (i14 != 0) {
                    f12 = p285y.N.f38635b;
                } else {
                    f12 = f11;
                }
                if ((i10 & 8) != 0) {
                    jD = AbstractC0572h0.d(p285y.N.f38634a, c0691n);
                }
                if (i15 != 0) {
                    w3 = p285y.N.c;
                }
            } else {
                if (i12 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i13 != 0) {
                    f10 = 24;
                }
                if (i14 != 0) {
                    f12 = p285y.N.f38635b;
                } else {
                    f12 = f11;
                }
                if ((i10 & 8) != 0) {
                    jD = AbstractC0572h0.d(p285y.N.f38634a, c0691n);
                }
                if (i15 != 0) {
                    w3 = p285y.N.c;
                }
            }
            c0691n.r();
            AbstractC0451b.d(c0691n, AbstractC0446i.c(androidx.compose.foundation.layout.j0.k(androidx.compose.foundation.layout.j0.f(pVar3, f12), f10), jD, w3));
            pVar2 = pVar3;
            f13 = f12;
        }
        f14 = f10;
        j2 = jD;
        w10 = w3;
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TabRowDefaults$PrimaryIndicator$1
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
                    C0610o3 c0610o3 = this.$tmp0_rcvr;
                    androidx.compose.ui.p pVar4 = pVar2;
                    c0610o3.a(f14, f13, C0663c.V(i3 | 1), i10, j2, interfaceC0683j2, pVar4, w10);
                }
            };
        }
    }

    public final void b(androidx.compose.ui.p pVar, float f10, long j, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1498258020);
        int i12 = i10 & 1;
        if (i12 != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i11 = (c0691n.f(pVar) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        int i13 = i10 & 2;
        if (i13 != 0) {
            i11 |= 48;
        } else if ((i3 & 48) == 0) {
            i11 |= c0691n.c(f10) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i11 |= ((i10 & 4) == 0 && c0691n.e(j)) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && c0691n.z()) {
            c0691n.N();
        } else {
            c0691n.P();
            if ((i3 & 1) == 0 || c0691n.y()) {
                if (i12 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i13 != 0) {
                    f10 = p285y.N.f38635b;
                }
                if ((i10 & 4) != 0) {
                    j = AbstractC0572h0.d(p285y.N.f38634a, c0691n);
                }
            } else {
                c0691n.N();
            }
            c0691n.r();
            AbstractC0463n.a(AbstractC0446i.c(androidx.compose.foundation.layout.j0.c(pVar.f0(androidx.compose.foundation.layout.j0.f8717a), f10), j, androidx.compose.ui.graphics.C.f11108a), c0691n, 0);
        }
        final androidx.compose.ui.p pVar2 = pVar;
        final float f11 = f10;
        final long j2 = j;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TabRowDefaults$SecondaryIndicator$1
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
                    this.$tmp0_rcvr.b(pVar2, f11, j2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }
}
