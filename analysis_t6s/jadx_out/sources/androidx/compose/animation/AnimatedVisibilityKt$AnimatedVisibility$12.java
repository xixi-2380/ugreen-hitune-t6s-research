package androidx.compose.animation;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.foundation.layout.InterfaceC0469u;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class AnimatedVisibilityKt$AnimatedVisibility$12 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ A $enter;
    final /* synthetic */ C $exit;
    final /* synthetic */ String $label;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ InterfaceC0469u $this_AnimatedVisibility;
    final /* synthetic */ androidx.compose.animation.core.I $visibleState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedVisibilityKt$AnimatedVisibility$12(InterfaceC0469u interfaceC0469u, androidx.compose.animation.core.I i3, androidx.compose.ui.p pVar, A a2, C c, String str, p051dc.o oVar, int i10, int i11) {
        super(2);
        this.$this_AnimatedVisibility = interfaceC0469u;
        this.$visibleState = i3;
        this.$modifier = pVar;
        this.$enter = a2;
        this.$exit = c;
        this.$label = str;
        this.$content = oVar;
        this.$$changed = i10;
        this.$$default = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00db  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:78:0x0100  */
    /* JADX WARN: Code duplicated, block: B:82:0x012a  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        int i12;
        p051dc.o oVar;
        int i13;
        String str;
        androidx.compose.ui.p pVar;
        A a2;
        C c;
        C0699r0 c0699r0S;
        InterfaceC0469u interfaceC0469u = this.$this_AnimatedVisibility;
        androidx.compose.animation.core.I i14 = this.$visibleState;
        androidx.compose.ui.p pVar2 = this.$modifier;
        A a10 = this.$enter;
        C cA = this.$exit;
        String str2 = this.$label;
        p051dc.o oVar2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i15 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-850656618);
        if ((i15 & 1) != 0) {
            i10 = iV | 48;
        } else if ((iV & 112) == 0) {
            i10 = (c0691n.f(i14) ? 32 : 16) | iV;
        } else {
            i10 = iV;
        }
        int i16 = i15 & 2;
        if (i16 != 0) {
            i10 |= 384;
        } else if ((iV & 896) == 0) {
            i10 |= c0691n.f(pVar2) ? 256 : 128;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i10 |= 3072;
        } else if ((iV & 7168) == 0) {
            i10 |= c0691n.f(a10) ? 2048 : 1024;
        }
        int i18 = i15 & 8;
        if (i18 != 0) {
            i10 |= 24576;
        } else if ((iV & 57344) == 0) {
            i10 |= c0691n.f(cA) ? 16384 : 8192;
        }
        int i19 = i15 & 16;
        if (i19 == 0) {
            if ((iV & 458752) == 0) {
                i11 = c0691n.f(str2) ? 131072 : DataUtil.SIZE_64K;
            }
            if ((i15 & 32) != 0) {
                if ((iV & 3670016) == 0) {
                    if (c0691n.h(oVar2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                }
                if ((i10 & 2995921) == 599184 || !c0691n.z()) {
                    if (i16 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i17 != 0) {
                        a10 = x.e(null, 15).a(x.f(null, 3));
                    }
                    if (i18 != 0) {
                        cA = x.l(null, 15).a(x.g(null, 3));
                    }
                    C c10 = cA;
                    if (i19 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    oVar = oVar2;
                    int i20 = (i10 & 896) | 48 | (i10 & 7168) | (i10 & 57344) | ((i10 >> 3) & 458752);
                    androidx.compose.ui.p pVar3 = pVar2;
                    i13 = i15;
                    A a11 = a10;
                    AbstractC0398d.h(AbstractC0374b.z(i14, str2, c0691n), new Function1() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                        public final Boolean invoke(boolean z10) {
                            return Boolean.valueOf(z10);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return invoke(((Boolean) obj).booleanValue());
                        }
                    }, pVar3, a11, c10, oVar, c0691n, i20);
                    str = str2;
                    pVar = pVar3;
                    a2 = a11;
                    c = c10;
                } else {
                    c0691n.N();
                    i13 = i15;
                    oVar = oVar2;
                    str = str2;
                    c = cA;
                    a2 = a10;
                    pVar = pVar2;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new AnimatedVisibilityKt$AnimatedVisibility$12(interfaceC0469u, i14, pVar, a2, c, str, oVar, iV, i13);
                }
            }
            i12 = 1572864;
            i10 |= i12;
            if ((i10 & 2995921) == 599184) {
                if (i16 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i17 != 0) {
                    a10 = x.e(null, 15).a(x.f(null, 3));
                }
                if (i18 != 0) {
                    cA = x.l(null, 15).a(x.g(null, 3));
                }
                C c11 = cA;
                if (i19 != 0) {
                    str2 = "AnimatedVisibility";
                }
                oVar = oVar2;
                int i21 = (i10 & 896) | 48 | (i10 & 7168) | (i10 & 57344) | ((i10 >> 3) & 458752);
                androidx.compose.ui.p pVar4 = pVar2;
                i13 = i15;
                A a12 = a10;
                AbstractC0398d.h(AbstractC0374b.z(i14, str2, c0691n), new Function1() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                    public final Boolean invoke(boolean z10) {
                        return Boolean.valueOf(z10);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Boolean) obj).booleanValue());
                    }
                }, pVar4, a12, c11, oVar, c0691n, i21);
                str = str2;
                pVar = pVar4;
                a2 = a12;
                c = c11;
            } else {
                if (i16 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i17 != 0) {
                    a10 = x.e(null, 15).a(x.f(null, 3));
                }
                if (i18 != 0) {
                    cA = x.l(null, 15).a(x.g(null, 3));
                }
                C c12 = cA;
                if (i19 != 0) {
                    str2 = "AnimatedVisibility";
                }
                oVar = oVar2;
                int i22 = (i10 & 896) | 48 | (i10 & 7168) | (i10 & 57344) | ((i10 >> 3) & 458752);
                androidx.compose.ui.p pVar5 = pVar2;
                i13 = i15;
                A a13 = a10;
                AbstractC0398d.h(AbstractC0374b.z(i14, str2, c0691n), new Function1() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                    public final Boolean invoke(boolean z10) {
                        return Boolean.valueOf(z10);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Boolean) obj).booleanValue());
                    }
                }, pVar5, a13, c12, oVar, c0691n, i22);
                str = str2;
                pVar = pVar5;
                a2 = a13;
                c = c12;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new AnimatedVisibilityKt$AnimatedVisibility$12(interfaceC0469u, i14, pVar, a2, c, str, oVar, iV, i13);
            }
        }
        i11 = 196608;
        i10 |= i11;
        if ((i15 & 32) != 0) {
            if ((iV & 3670016) == 0) {
                if (c0691n.h(oVar2)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
            }
            if ((i10 & 2995921) == 599184) {
                if (i16 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i17 != 0) {
                    a10 = x.e(null, 15).a(x.f(null, 3));
                }
                if (i18 != 0) {
                    cA = x.l(null, 15).a(x.g(null, 3));
                }
                C c13 = cA;
                if (i19 != 0) {
                    str2 = "AnimatedVisibility";
                }
                oVar = oVar2;
                int i23 = (i10 & 896) | 48 | (i10 & 7168) | (i10 & 57344) | ((i10 >> 3) & 458752);
                androidx.compose.ui.p pVar6 = pVar2;
                i13 = i15;
                A a14 = a10;
                AbstractC0398d.h(AbstractC0374b.z(i14, str2, c0691n), new Function1() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                    public final Boolean invoke(boolean z10) {
                        return Boolean.valueOf(z10);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Boolean) obj).booleanValue());
                    }
                }, pVar6, a14, c13, oVar, c0691n, i23);
                str = str2;
                pVar = pVar6;
                a2 = a14;
                c = c13;
            } else {
                if (i16 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i17 != 0) {
                    a10 = x.e(null, 15).a(x.f(null, 3));
                }
                if (i18 != 0) {
                    cA = x.l(null, 15).a(x.g(null, 3));
                }
                C c14 = cA;
                if (i19 != 0) {
                    str2 = "AnimatedVisibility";
                }
                oVar = oVar2;
                int i24 = (i10 & 896) | 48 | (i10 & 7168) | (i10 & 57344) | ((i10 >> 3) & 458752);
                androidx.compose.ui.p pVar7 = pVar2;
                i13 = i15;
                A a15 = a10;
                AbstractC0398d.h(AbstractC0374b.z(i14, str2, c0691n), new Function1() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                    public final Boolean invoke(boolean z10) {
                        return Boolean.valueOf(z10);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Boolean) obj).booleanValue());
                    }
                }, pVar7, a15, c14, oVar, c0691n, i24);
                str = str2;
                pVar = pVar7;
                a2 = a15;
                c = c14;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new AnimatedVisibilityKt$AnimatedVisibility$12(interfaceC0469u, i14, pVar, a2, c, str, oVar, iV, i13);
            }
        }
        i12 = 1572864;
        i10 |= i12;
        if ((i10 & 2995921) == 599184) {
            if (i16 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            if (i17 != 0) {
                a10 = x.e(null, 15).a(x.f(null, 3));
            }
            if (i18 != 0) {
                cA = x.l(null, 15).a(x.g(null, 3));
            }
            C c15 = cA;
            if (i19 != 0) {
                str2 = "AnimatedVisibility";
            }
            oVar = oVar2;
            int i25 = (i10 & 896) | 48 | (i10 & 7168) | (i10 & 57344) | ((i10 >> 3) & 458752);
            androidx.compose.ui.p pVar8 = pVar2;
            i13 = i15;
            A a16 = a10;
            AbstractC0398d.h(AbstractC0374b.z(i14, str2, c0691n), new Function1() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                public final Boolean invoke(boolean z10) {
                    return Boolean.valueOf(z10);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Boolean) obj).booleanValue());
                }
            }, pVar8, a16, c15, oVar, c0691n, i25);
            str = str2;
            pVar = pVar8;
            a2 = a16;
            c = c15;
        } else {
            if (i16 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            if (i17 != 0) {
                a10 = x.e(null, 15).a(x.f(null, 3));
            }
            if (i18 != 0) {
                cA = x.l(null, 15).a(x.g(null, 3));
            }
            C c16 = cA;
            if (i19 != 0) {
                str2 = "AnimatedVisibility";
            }
            oVar = oVar2;
            int i26 = (i10 & 896) | 48 | (i10 & 7168) | (i10 & 57344) | ((i10 >> 3) & 458752);
            androidx.compose.ui.p pVar9 = pVar2;
            i13 = i15;
            A a17 = a10;
            AbstractC0398d.h(AbstractC0374b.z(i14, str2, c0691n), new Function1() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                public final Boolean invoke(boolean z10) {
                    return Boolean.valueOf(z10);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Boolean) obj).booleanValue());
                }
            }, pVar9, a17, c16, oVar, c0691n, i26);
            str = str2;
            pVar = pVar9;
            a2 = a17;
            c = c16;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new AnimatedVisibilityKt$AnimatedVisibility$12(interfaceC0469u, i14, pVar, a2, c, str, oVar, iV, i13);
        }
    }
}
