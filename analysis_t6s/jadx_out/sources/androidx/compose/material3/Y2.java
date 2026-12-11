package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.foundation.layout.AbstractC0468t;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0698q0;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Y2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f10073d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f10076g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f10071a = 600;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f10072b = 30;
    public static final float c = 16;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f10074e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f10075f = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f10077h = 12;

    static {
        float f10 = 8;
        f10073d = f10;
        f10076g = f10;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0114  */
    /* JADX WARN: Code duplicated, block: B:111:0x0153  */
    /* JADX WARN: Code duplicated, block: B:115:0x015e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0163  */
    /* JADX WARN: Code duplicated, block: B:120:0x0175  */
    /* JADX WARN: Code duplicated, block: B:123:0x0187  */
    /* JADX WARN: Code duplicated, block: B:126:0x0199  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:132:0x01be  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00db  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:88:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:96:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:99:0x0107  */
    public static final void a(final V2 v3, androidx.compose.ui.p pVar, boolean z10, final androidx.compose.ui.graphics.W w, long j, long j2, long j3, long j9, long j10, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        androidx.compose.ui.p pVar2;
        boolean z11;
        int i12;
        long j11;
        long j12;
        long j13;
        long j14;
        int i13;
        long j15;
        int i14;
        int i15;
        int i16;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(274621471);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i11 = (c0691n.f(v3) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        if ((i10 & 2) == 0) {
            if ((i3 & 48) == 0) {
                pVar2 = pVar;
                i11 |= c0691n.f(pVar2) ? 32 : 16;
            }
            if ((i10 & 4) != 0) {
                if ((i3 & 384) == 0) {
                    z11 = z10;
                    if (c0691n.g(z11)) {
                        i12 = 256;
                    } else {
                        i12 = 128;
                    }
                    i11 |= i12;
                }
                if ((i3 & 3072) != 0) {
                    i11 |= ((i10 & 8) == 0 || !c0691n.f(w)) ? 1024 : 2048;
                }
                if ((i3 & 24576) == 0) {
                    if ((i10 & 16) == 0) {
                        j11 = j;
                        int i17 = c0691n.e(j11) ? 16384 : 8192;
                        i11 |= i17;
                    } else {
                        j11 = j;
                    }
                    i11 |= i17;
                } else {
                    j11 = j;
                }
                if ((196608 & i3) == 0) {
                    if ((i10 & 32) == 0) {
                        j12 = j2;
                        if (c0691n.e(j12)) {
                            i16 = 131072;
                        }
                        i11 |= i16;
                    } else {
                        j12 = j2;
                    }
                    i16 = DataUtil.SIZE_64K;
                    i11 |= i16;
                } else {
                    j12 = j2;
                }
                if ((1572864 & i3) == 0) {
                    if ((i10 & 64) == 0) {
                        j13 = j3;
                        int i18 = c0691n.e(j13) ? 1048576 : 524288;
                        i11 |= i18;
                    } else {
                        j13 = j3;
                    }
                    i11 |= i18;
                } else {
                    j13 = j3;
                }
                if ((12582912 & i3) == 0) {
                    j14 = j9;
                    if ((i10 & 128) == 0 || !c0691n.e(j14)) {
                        i15 = 4194304;
                    } else {
                        i15 = 8388608;
                    }
                    i11 |= i15;
                } else {
                    j14 = j9;
                }
                if ((100663296 & i3) == 0) {
                    if ((i10 & 256) == 0) {
                        i14 = i11;
                        j15 = j10;
                        int i19 = c0691n.e(j15) ? 67108864 : 33554432;
                        i13 = i14 | i19;
                    } else {
                        i14 = i11;
                        j15 = j10;
                    }
                    i13 = i14 | i19;
                } else {
                    i13 = i11;
                    j15 = j10;
                }
                if ((i13 & 38347923) != 38347922 && c0691n.z()) {
                    c0691n.N();
                    C0699r0 c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        final androidx.compose.ui.p pVar3 = pVar2;
                        final long j16 = j15;
                        final boolean z12 = z11;
                        final long j17 = j13;
                        final long j18 = j12;
                        final long j19 = j14;
                        final long j20 = j11;
                        c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                                Y2.a(v3, pVar3, z12, w, j20, j18, j17, j19, j16, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                            }
                        };
                        return;
                    }
                    return;
                }
                c0691n.P();
                if ((i3 & 1) != 0 || c0691n.y()) {
                    if ((i10 & 8) != 0) {
                        c0691n.U(-551629101);
                        J2.a(p285y.Y.f38689e, c0691n);
                        c0691n.q(false);
                    }
                    if ((i10 & 16) != 0) {
                        c0691n.U(987938253);
                        AbstractC0572h0.d(p285y.Y.c, c0691n);
                        c0691n.q(false);
                    }
                    if ((i10 & 32) != 0) {
                        c0691n.U(1021310823);
                        AbstractC0572h0.d(p285y.Y.f38691g, c0691n);
                        c0691n.q(false);
                    }
                    if ((i10 & 64) != 0) {
                        c0691n.U(743425465);
                        AbstractC0572h0.d(p285y.Y.f38686a, c0691n);
                        c0691n.q(false);
                    }
                    if ((i10 & 128) != 0) {
                        c0691n.U(-1313141593);
                        AbstractC0572h0.d(p285y.Y.f38686a, c0691n);
                        c0691n.q(false);
                    }
                    if ((i10 & 256) != 0) {
                        c0691n.U(-528602817);
                        AbstractC0572h0.d(p285y.Y.f38690f, c0691n);
                        c0691n.q(false);
                    }
                } else {
                    c0691n.N();
                }
                c0691n.r();
                v3.getClass();
                throw null;
            }
            i11 |= 384;
            z11 = z10;
            if ((i3 & 3072) != 0) {
                i11 |= ((i10 & 8) == 0 || !c0691n.f(w)) ? 1024 : 2048;
            }
            if ((i3 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    j11 = j;
                    if (c0691n.e(j11)) {
                    }
                    i11 |= i17;
                } else {
                    j11 = j;
                }
                i11 |= i17;
            } else {
                j11 = j;
            }
            if ((196608 & i3) == 0) {
                if ((i10 & 32) == 0) {
                    j12 = j2;
                    if (c0691n.e(j12)) {
                        i16 = 131072;
                    }
                    i11 |= i16;
                } else {
                    j12 = j2;
                }
                i16 = DataUtil.SIZE_64K;
                i11 |= i16;
            } else {
                j12 = j2;
            }
            if ((1572864 & i3) == 0) {
                if ((i10 & 64) == 0) {
                    j13 = j3;
                    if (c0691n.e(j13)) {
                    }
                    i11 |= i18;
                } else {
                    j13 = j3;
                }
                i11 |= i18;
            } else {
                j13 = j3;
            }
            if ((12582912 & i3) == 0) {
                j14 = j9;
                if ((i10 & 128) == 0) {
                    i15 = 4194304;
                } else {
                    i15 = 4194304;
                }
                i11 |= i15;
            } else {
                j14 = j9;
            }
            if ((100663296 & i3) == 0) {
                if ((i10 & 256) == 0) {
                    i14 = i11;
                    j15 = j10;
                    if (c0691n.e(j15)) {
                    }
                    i13 = i14 | i19;
                } else {
                    i14 = i11;
                    j15 = j10;
                }
                i13 = i14 | i19;
            } else {
                i13 = i11;
                j15 = j10;
            }
            if ((i13 & 38347923) != 38347922) {
            }
            c0691n.P();
            if ((i3 & 1) != 0) {
                if ((i10 & 8) != 0) {
                    c0691n.U(-551629101);
                    J2.a(p285y.Y.f38689e, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 16) != 0) {
                    c0691n.U(987938253);
                    AbstractC0572h0.d(p285y.Y.c, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 32) != 0) {
                    c0691n.U(1021310823);
                    AbstractC0572h0.d(p285y.Y.f38691g, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 64) != 0) {
                    c0691n.U(743425465);
                    AbstractC0572h0.d(p285y.Y.f38686a, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 128) != 0) {
                    c0691n.U(-1313141593);
                    AbstractC0572h0.d(p285y.Y.f38686a, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 256) != 0) {
                    c0691n.U(-528602817);
                    AbstractC0572h0.d(p285y.Y.f38690f, c0691n);
                    c0691n.q(false);
                }
            } else {
                if ((i10 & 8) != 0) {
                    c0691n.U(-551629101);
                    J2.a(p285y.Y.f38689e, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 16) != 0) {
                    c0691n.U(987938253);
                    AbstractC0572h0.d(p285y.Y.c, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 32) != 0) {
                    c0691n.U(1021310823);
                    AbstractC0572h0.d(p285y.Y.f38691g, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 64) != 0) {
                    c0691n.U(743425465);
                    AbstractC0572h0.d(p285y.Y.f38686a, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 128) != 0) {
                    c0691n.U(-1313141593);
                    AbstractC0572h0.d(p285y.Y.f38686a, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 256) != 0) {
                    c0691n.U(-528602817);
                    AbstractC0572h0.d(p285y.Y.f38690f, c0691n);
                    c0691n.q(false);
                }
            }
            c0691n.r();
            v3.getClass();
            throw null;
        }
        i11 |= 48;
        pVar2 = pVar;
        if ((i10 & 4) != 0) {
            if ((i3 & 384) == 0) {
                z11 = z10;
                if (c0691n.g(z11)) {
                    i12 = 256;
                } else {
                    i12 = 128;
                }
                i11 |= i12;
            }
            if ((i3 & 3072) != 0) {
                i11 |= ((i10 & 8) == 0 || !c0691n.f(w)) ? 1024 : 2048;
            }
            if ((i3 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    j11 = j;
                    if (c0691n.e(j11)) {
                    }
                    i11 |= i17;
                } else {
                    j11 = j;
                }
                i11 |= i17;
            } else {
                j11 = j;
            }
            if ((196608 & i3) == 0) {
                if ((i10 & 32) == 0) {
                    j12 = j2;
                    if (c0691n.e(j12)) {
                        i16 = 131072;
                    }
                    i11 |= i16;
                } else {
                    j12 = j2;
                }
                i16 = DataUtil.SIZE_64K;
                i11 |= i16;
            } else {
                j12 = j2;
            }
            if ((1572864 & i3) == 0) {
                if ((i10 & 64) == 0) {
                    j13 = j3;
                    if (c0691n.e(j13)) {
                    }
                    i11 |= i18;
                } else {
                    j13 = j3;
                }
                i11 |= i18;
            } else {
                j13 = j3;
            }
            if ((12582912 & i3) == 0) {
                j14 = j9;
                if ((i10 & 128) == 0) {
                    i15 = 4194304;
                } else {
                    i15 = 4194304;
                }
                i11 |= i15;
            } else {
                j14 = j9;
            }
            if ((100663296 & i3) == 0) {
                if ((i10 & 256) == 0) {
                    i14 = i11;
                    j15 = j10;
                    if (c0691n.e(j15)) {
                    }
                    i13 = i14 | i19;
                } else {
                    i14 = i11;
                    j15 = j10;
                }
                i13 = i14 | i19;
            } else {
                i13 = i11;
                j15 = j10;
            }
            if ((i13 & 38347923) != 38347922) {
            }
            c0691n.P();
            if ((i3 & 1) != 0) {
                if ((i10 & 8) != 0) {
                    c0691n.U(-551629101);
                    J2.a(p285y.Y.f38689e, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 16) != 0) {
                    c0691n.U(987938253);
                    AbstractC0572h0.d(p285y.Y.c, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 32) != 0) {
                    c0691n.U(1021310823);
                    AbstractC0572h0.d(p285y.Y.f38691g, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 64) != 0) {
                    c0691n.U(743425465);
                    AbstractC0572h0.d(p285y.Y.f38686a, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 128) != 0) {
                    c0691n.U(-1313141593);
                    AbstractC0572h0.d(p285y.Y.f38686a, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 256) != 0) {
                    c0691n.U(-528602817);
                    AbstractC0572h0.d(p285y.Y.f38690f, c0691n);
                    c0691n.q(false);
                }
            } else {
                if ((i10 & 8) != 0) {
                    c0691n.U(-551629101);
                    J2.a(p285y.Y.f38689e, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 16) != 0) {
                    c0691n.U(987938253);
                    AbstractC0572h0.d(p285y.Y.c, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 32) != 0) {
                    c0691n.U(1021310823);
                    AbstractC0572h0.d(p285y.Y.f38691g, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 64) != 0) {
                    c0691n.U(743425465);
                    AbstractC0572h0.d(p285y.Y.f38686a, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 128) != 0) {
                    c0691n.U(-1313141593);
                    AbstractC0572h0.d(p285y.Y.f38686a, c0691n);
                    c0691n.q(false);
                }
                if ((i10 & 256) != 0) {
                    c0691n.U(-528602817);
                    AbstractC0572h0.d(p285y.Y.f38690f, c0691n);
                    c0691n.q(false);
                }
            }
            c0691n.r();
            v3.getClass();
            throw null;
        }
        i11 |= 384;
        z11 = z10;
        if ((i3 & 3072) != 0) {
            i11 |= ((i10 & 8) == 0 || !c0691n.f(w)) ? 1024 : 2048;
        }
        if ((i3 & 24576) == 0) {
            if ((i10 & 16) == 0) {
                j11 = j;
                if (c0691n.e(j11)) {
                }
                i11 |= i17;
            } else {
                j11 = j;
            }
            i11 |= i17;
        } else {
            j11 = j;
        }
        if ((196608 & i3) == 0) {
            if ((i10 & 32) == 0) {
                j12 = j2;
                if (c0691n.e(j12)) {
                    i16 = 131072;
                }
                i11 |= i16;
            } else {
                j12 = j2;
            }
            i16 = DataUtil.SIZE_64K;
            i11 |= i16;
        } else {
            j12 = j2;
        }
        if ((1572864 & i3) == 0) {
            if ((i10 & 64) == 0) {
                j13 = j3;
                if (c0691n.e(j13)) {
                }
                i11 |= i18;
            } else {
                j13 = j3;
            }
            i11 |= i18;
        } else {
            j13 = j3;
        }
        if ((12582912 & i3) == 0) {
            j14 = j9;
            if ((i10 & 128) == 0) {
                i15 = 4194304;
            } else {
                i15 = 4194304;
            }
            i11 |= i15;
        } else {
            j14 = j9;
        }
        if ((100663296 & i3) == 0) {
            if ((i10 & 256) == 0) {
                i14 = i11;
                j15 = j10;
                if (c0691n.e(j15)) {
                }
                i13 = i14 | i19;
            } else {
                i14 = i11;
                j15 = j10;
            }
            i13 = i14 | i19;
        } else {
            i13 = i11;
            j15 = j10;
        }
        if ((i13 & 38347923) != 38347922) {
        }
        c0691n.P();
        if ((i3 & 1) != 0) {
            if ((i10 & 8) != 0) {
                c0691n.U(-551629101);
                J2.a(p285y.Y.f38689e, c0691n);
                c0691n.q(false);
            }
            if ((i10 & 16) != 0) {
                c0691n.U(987938253);
                AbstractC0572h0.d(p285y.Y.c, c0691n);
                c0691n.q(false);
            }
            if ((i10 & 32) != 0) {
                c0691n.U(1021310823);
                AbstractC0572h0.d(p285y.Y.f38691g, c0691n);
                c0691n.q(false);
            }
            if ((i10 & 64) != 0) {
                c0691n.U(743425465);
                AbstractC0572h0.d(p285y.Y.f38686a, c0691n);
                c0691n.q(false);
            }
            if ((i10 & 128) != 0) {
                c0691n.U(-1313141593);
                AbstractC0572h0.d(p285y.Y.f38686a, c0691n);
                c0691n.q(false);
            }
            if ((i10 & 256) != 0) {
                c0691n.U(-528602817);
                AbstractC0572h0.d(p285y.Y.f38690f, c0691n);
                c0691n.q(false);
            }
        } else {
            if ((i10 & 8) != 0) {
                c0691n.U(-551629101);
                J2.a(p285y.Y.f38689e, c0691n);
                c0691n.q(false);
            }
            if ((i10 & 16) != 0) {
                c0691n.U(987938253);
                AbstractC0572h0.d(p285y.Y.c, c0691n);
                c0691n.q(false);
            }
            if ((i10 & 32) != 0) {
                c0691n.U(1021310823);
                AbstractC0572h0.d(p285y.Y.f38691g, c0691n);
                c0691n.q(false);
            }
            if ((i10 & 64) != 0) {
                c0691n.U(743425465);
                AbstractC0572h0.d(p285y.Y.f38686a, c0691n);
                c0691n.q(false);
            }
            if ((i10 & 128) != 0) {
                c0691n.U(-1313141593);
                AbstractC0572h0.d(p285y.Y.f38686a, c0691n);
                c0691n.q(false);
            }
            if ((i10 & 256) != 0) {
                c0691n.U(-528602817);
                AbstractC0572h0.d(p285y.Y.f38690f, c0691n);
                c0691n.q(false);
            }
        }
        c0691n.r();
        v3.getClass();
        throw null;
    }

    public static final void b(final Function2 function2, Function2 function3, Function2 function4, final androidx.compose.ui.text.B b10, final long j, long j2, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        Function2 function5;
        Function2 function6;
        long j3;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1332496681);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.h(function2) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.h(function3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.h(function4) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i10 |= c0691n.f(b10) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i10 |= c0691n.e(j) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i10 |= c0691n.e(j2) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((74899 & i10) == 74898 && c0691n.z()) {
            c0691n.N();
            function6 = function4;
            function5 = function3;
            j3 = j2;
        } else {
            float f10 = f10071a;
            androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
            androidx.compose.ui.p pVarQ = AbstractC0451b.q(androidx.compose.foundation.layout.j0.p(mVar, CropImageView.DEFAULT_ASPECT_RATIO, f10, 1).f0(androidx.compose.foundation.layout.j0.f8717a), c, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f10074e, 6);
            c0691n.U(-483455358);
            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n);
            c0691n.U(-1323940314);
            int i11 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            int i12 = i10;
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarQ);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            Function2 function7 = C0775g.f11722f;
            C0663c.R(c0691n, hA, function7);
            Function2 function8 = C0775g.f11721e;
            C0663c.R(c0691n, interfaceC0688l0M, function8);
            Function2 function9 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i11))) {
                androidx.appcompat.widget.d1.v(i11, c0691n, i11, function9);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
            androidx.compose.ui.p pVarR = AbstractC0451b.r(f10072b, f10077h);
            float f11 = f10073d;
            androidx.compose.ui.p pVarQ2 = AbstractC0451b.q(pVarR, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f11, CropImageView.DEFAULT_ASPECT_RATIO, 11);
            c0691n.U(733328855);
            androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
            androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n);
            c0691n.U(-1323940314);
            int i13 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M2 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ2);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC, function7);
            C0663c.R(c0691n, interfaceC0688l0M2, function8);
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i13))) {
                androidx.appcompat.widget.d1.v(i13, c0691n, i13, function9);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL2, c0691n, 0, 2058660585);
            androidx.appcompat.widget.d1.x(i12 & 14, function2, c0691n, false, true);
            c0691n.q(false);
            c0691n.q(false);
            androidx.compose.ui.p pVarQ3 = AbstractC0451b.q(new HorizontalAlignElement(androidx.compose.ui.b.f11027n), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, function4 == null ? f11 : 0, CropImageView.DEFAULT_ASPECT_RATIO, 11);
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC2 = AbstractC0463n.c(iVar, false, c0691n);
            c0691n.U(-1323940314);
            int i14 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M3 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(pVarQ3);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC2, function7);
            C0663c.R(c0691n, interfaceC0688l0M3, function8);
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i14))) {
                androidx.appcompat.widget.d1.v(i14, c0691n, i14, function9);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL3, c0691n, 0, 2058660585);
            c0691n.U(693286680);
            androidx.compose.ui.layout.H hA2 = androidx.compose.foundation.layout.d0.a(AbstractC0460k.f8723a, androidx.compose.ui.b.f11024i, c0691n);
            c0691n.U(-1323940314);
            int i15 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M4 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL4 = AbstractC0760q.l(mVar);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hA2, function7);
            C0663c.R(c0691n, interfaceC0688l0M4, function8);
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i15))) {
                androidx.appcompat.widget.d1.v(i15, c0691n, i15, function9);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL4, c0691n, 0, 2058660585);
            androidx.compose.runtime.H h10 = AbstractC0640v0.f10525a;
            function5 = function3;
            C0663c.b(new C0698q0[]{androidx.compose.foundation.text.o.f(j, h10), z3.f10598a.b(b10)}, function5, c0691n, i12 & 112);
            c0691n.U(302367084);
            if (function4 != null) {
                j3 = j2;
                function6 = function4;
                C0663c.a(androidx.compose.foundation.text.o.f(j3, h10), function6, c0691n, ((i12 >> 3) & 112) | 8);
            } else {
                function6 = function4;
                j3 = j2;
            }
            androidx.appcompat.widget.d1.A(c0691n, false, false, true, false);
            androidx.appcompat.widget.d1.A(c0691n, false, false, true, false);
            androidx.appcompat.widget.d1.A(c0691n, false, false, true, false);
            c0691n.q(false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            final long j9 = j3;
            final Function2 function10 = function5;
            final Function2 function11 = function6;
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SnackbarKt$NewLineButtonSnackbar$2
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
                    Y2.b(function2, function10, function11, b10, j, j9, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final void c(final Function2 function2, Function2 function3, Function2 function4, androidx.compose.ui.text.B b10, final long j, long j2, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        Function2 function5;
        Function2 function6;
        long j3;
        boolean z10;
        final androidx.compose.ui.text.B b11 = b10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-903235475);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.h(function2) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.h(function3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.h(function4) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i10 |= c0691n.f(b11) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i10 |= c0691n.e(j) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i10 |= c0691n.e(j2) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((74899 & i10) == 74898 && c0691n.z()) {
            c0691n.N();
            function6 = function4;
            function5 = function3;
            j3 = j2;
        } else {
            float f10 = function4 == null ? f10073d : 0;
            androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
            androidx.compose.ui.p pVarQ = AbstractC0451b.q(mVar, c, CropImageView.DEFAULT_ASPECT_RATIO, f10, CropImageView.DEFAULT_ASPECT_RATIO, 10);
            c0691n.U(44739392);
            Object objJ = c0691n.J();
            if (objJ == C0681i.f10754a) {
                objJ = new C0547c0(1);
                c0691n.d0(objJ);
            }
            androidx.compose.ui.layout.H h10 = (androidx.compose.ui.layout.H) objJ;
            c0691n.q(false);
            c0691n.U(-1323940314);
            int i11 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            int i12 = i10;
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarQ);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            Function2 function7 = C0775g.f11722f;
            C0663c.R(c0691n, h10, function7);
            Function2 function8 = C0775g.f11721e;
            C0663c.R(c0691n, interfaceC0688l0M, function8);
            Function2 function9 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i11))) {
                androidx.appcompat.widget.d1.v(i11, c0691n, i11, function9);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
            androidx.compose.ui.p pVarP = AbstractC0451b.p(AbstractC0760q.k(mVar, "text"), CropImageView.DEFAULT_ASPECT_RATIO, f10075f, 1);
            c0691n.U(733328855);
            androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
            androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n);
            c0691n.U(-1323940314);
            int i13 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M2 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarP);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC, function7);
            C0663c.R(c0691n, interfaceC0688l0M2, function8);
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i13))) {
                androidx.appcompat.widget.d1.v(i13, c0691n, i13, function9);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL2, c0691n, 0, 2058660585);
            boolean z11 = false;
            androidx.appcompat.widget.d1.x(i12 & 14, function2, c0691n, false, true);
            c0691n.q(false);
            c0691n.q(false);
            c0691n.U(-167734260);
            if (function3 != null) {
                androidx.compose.ui.p pVarK = AbstractC0760q.k(mVar, "action");
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC2 = AbstractC0463n.c(iVar, false, c0691n);
                c0691n.U(-1323940314);
                int i14 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M3 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(pVarK);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC2, function7);
                C0663c.R(c0691n, interfaceC0688l0M3, function8);
                if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i14))) {
                    androidx.appcompat.widget.d1.v(i14, c0691n, i14, function9);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL3, c0691n, 0, 2058660585);
                b11 = b10;
                function5 = function3;
                C0663c.b(new C0698q0[]{androidx.compose.foundation.text.o.f(j, AbstractC0640v0.f10525a), z3.f10598a.b(b11)}, function5, c0691n, i12 & 112);
                z11 = false;
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            } else {
                function5 = function3;
                b11 = b10;
            }
            c0691n.q(z11);
            c0691n.U(44738899);
            if (function4 != null) {
                androidx.compose.ui.p pVarK2 = AbstractC0760q.k(mVar, "dismissAction");
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC3 = AbstractC0463n.c(iVar, z11, c0691n);
                c0691n.U(-1323940314);
                int i15 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M4 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL4 = AbstractC0760q.l(pVarK2);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC3, function7);
                C0663c.R(c0691n, interfaceC0688l0M4, function8);
                if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i15))) {
                    androidx.appcompat.widget.d1.v(i15, c0691n, i15, function9);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL4, c0691n, 0, 2058660585);
                j3 = j2;
                function6 = function4;
                C0663c.a(androidx.compose.foundation.text.o.f(j3, AbstractC0640v0.f10525a), function6, c0691n, ((i12 >> 3) & 112) | 8);
                z10 = true;
                z11 = false;
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            } else {
                function6 = function4;
                j3 = j2;
                z10 = true;
            }
            androidx.appcompat.widget.d1.A(c0691n, z11, z11, z10, z11);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            final long j9 = j3;
            final Function2 function10 = function5;
            final Function2 function11 = function6;
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SnackbarKt$OneRowSnackbar$3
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
                    Y2.c(function2, function10, function11, b11, j, j9, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }
}
