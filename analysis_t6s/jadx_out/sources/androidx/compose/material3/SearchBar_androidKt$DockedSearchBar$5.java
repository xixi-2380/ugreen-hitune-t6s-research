package androidx.compose.material3;

import android.content.res.Configuration;
import androidx.compose.animation.AbstractC0398d;
import androidx.compose.animation.InterfaceC0408n;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.AbstractC0468t;
import androidx.compose.foundation.layout.C0470v;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.ZIndexElement;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.platform.AbstractC0801d0;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class SearchBar_androidKt$DockedSearchBar$5 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ boolean $active;
    final /* synthetic */ C0638u2 $colors;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ Function2 $leadingIcon;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onActiveChange;
    final /* synthetic */ Function1 $onQueryChange;
    final /* synthetic */ Function1 $onSearch;
    final /* synthetic */ Function2 $placeholder;
    final /* synthetic */ String $query;
    final /* synthetic */ float $shadowElevation;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;
    final /* synthetic */ float $tonalElevation;
    final /* synthetic */ Function2 $trailingIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBar_androidKt$DockedSearchBar$5(String str, Function1 function1, Function1 function2, boolean z10, Function1 function3, androidx.compose.ui.p pVar, boolean z11, Function2 function4, Function2 function5, Function2 function6, androidx.compose.ui.graphics.W w, C0638u2 c0638u2, float f10, float f11, androidx.compose.foundation.interaction.m mVar, p051dc.o oVar, int i3, int i10, int i11) {
        super(2);
        this.$query = str;
        this.$onQueryChange = function1;
        this.$onSearch = function2;
        this.$active = z10;
        this.$onActiveChange = function3;
        this.$modifier = pVar;
        this.$enabled = z11;
        this.$placeholder = function4;
        this.$leadingIcon = function5;
        this.$trailingIcon = function6;
        this.$shape = w;
        this.$colors = c0638u2;
        this.$tonalElevation = f10;
        this.$shadowElevation = f11;
        this.$interactionSource = mVar;
        this.$content = oVar;
        this.$$changed = i3;
        this.$$changed1 = i10;
        this.$$default = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x0267  */
    /* JADX WARN: Code duplicated, block: B:168:0x0272  */
    /* JADX WARN: Code duplicated, block: B:179:0x0298 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x029a  */
    /* JADX WARN: Code duplicated, block: B:181:0x029d  */
    /* JADX WARN: Code duplicated, block: B:183:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:185:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:187:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:189:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:192:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:195:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:197:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:198:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:200:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:202:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:204:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:206:0x0306  */
    /* JADX WARN: Code duplicated, block: B:209:0x038f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:211:0x0394  */
    /* JADX WARN: Code duplicated, block: B:214:0x03b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:217:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:221:0x03de  */
    /* JADX WARN: Code duplicated, block: B:224:0x03e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:225:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:229:0x0413  */
    /* JADX WARN: Code duplicated, block: B:231:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v43, types: [androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$2, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) throws Throwable {
        int i10;
        String str;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        androidx.compose.foundation.interaction.m mVar;
        int i16;
        p051dc.o oVar;
        final p051dc.o oVar2;
        int i17;
        androidx.compose.runtime.T t3;
        androidx.compose.ui.p pVar;
        float f10;
        float f11;
        androidx.compose.ui.p pVar2;
        float f12;
        Object objJ;
        androidx.compose.ui.graphics.W w;
        final C0638u2 c0638u2;
        final androidx.compose.foundation.interaction.m mVar2;
        androidx.compose.ui.focus.g gVar;
        int i18;
        String str2;
        boolean z10;
        boolean zG;
        Object objJ2;
        boolean z11;
        Object objJ3;
        boolean z12;
        androidx.compose.ui.p pVar3;
        p051dc.o oVar3;
        C0638u2 c0638u3;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        float f13;
        float f14;
        androidx.compose.foundation.interaction.m mVar3;
        androidx.compose.ui.graphics.W w3;
        C0699r0 c0699r0S;
        String str3 = this.$query;
        final Function1 function1 = this.$onQueryChange;
        final Function1 function5 = this.$onSearch;
        final boolean z13 = this.$active;
        final Function1 function6 = this.$onActiveChange;
        androidx.compose.ui.p pVar4 = this.$modifier;
        final boolean z14 = this.$enabled;
        final Function2 function7 = this.$placeholder;
        final Function2 function8 = this.$leadingIcon;
        final Function2 function9 = this.$trailingIcon;
        androidx.compose.ui.graphics.W wA = this.$shape;
        C0638u2 c0638u2A = this.$colors;
        float f15 = this.$tonalElevation;
        float f16 = this.$shadowElevation;
        androidx.compose.foundation.interaction.m mVar4 = this.$interactionSource;
        p051dc.o oVar4 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        float f17 = f16;
        int iV2 = C0663c.V(this.$$changed1);
        float f18 = f15;
        int i19 = this.$$default;
        float f19 = AbstractC0646w2.f10531a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1299054533);
        int i20 = 2;
        if ((i19 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.f(str3) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i21 = 16;
        if ((i19 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.h(function1) ? 32 : 16;
        }
        int i22 = 128;
        if ((i19 & 4) != 0) {
            i10 |= 384;
            str = str3;
        } else {
            str = str3;
            if ((iV & 384) == 0) {
                i10 |= c0691n.h(function5) ? 256 : 128;
            }
        }
        if ((i19 & 8) != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.g(z13) ? 2048 : 1024;
        }
        if ((i19 & 16) != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n.h(function6) ? 16384 : 8192;
        }
        int i23 = i19 & 32;
        int i24 = DataUtil.SIZE_64K;
        if (i23 != 0) {
            i10 |= 196608;
        } else if ((iV & 196608) == 0) {
            i10 |= c0691n.f(pVar4) ? 131072 : 65536;
        }
        int i25 = i19 & 64;
        int i26 = 1572864;
        if (i25 != 0) {
            i10 |= i26;
        } else if ((iV & 1572864) == 0) {
            i26 = c0691n.g(z14) ? 1048576 : 524288;
            i10 |= i26;
        }
        int i27 = i19 & 128;
        if (i27 != 0) {
            i10 |= 12582912;
        } else if ((iV & 12582912) == 0) {
            i10 |= c0691n.h(function7) ? 8388608 : 4194304;
        }
        int i28 = i19 & 256;
        int i29 = 100663296;
        if (i28 != 0) {
            i10 |= i29;
        } else if ((iV & 100663296) == 0) {
            i29 = c0691n.h(function8) ? 67108864 : 33554432;
            i10 |= i29;
        }
        int i30 = i19 & 512;
        int i31 = 805306368;
        if (i30 != 0) {
            i10 |= i31;
        } else if ((iV & 805306368) == 0) {
            i31 = c0691n.h(function9) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
            i10 |= i31;
        }
        if ((iV2 & 6) == 0) {
            if ((i19 & 1024) == 0 && c0691n.f(wA)) {
                i20 = 4;
            }
            i11 = iV2 | i20;
        } else {
            i11 = iV2;
        }
        if ((iV2 & 48) == 0) {
            int i32 = i11;
            if ((i19 & 2048) == 0 && c0691n.f(c0638u2A)) {
                i21 = 32;
            }
            i11 = i32 | i21;
        }
        int i33 = i19 & 4096;
        if (i33 != 0) {
            i14 = i11 | 384;
            i12 = i10;
            i13 = iV2;
        } else {
            int i34 = i11;
            i12 = i10;
            if ((i13 & 384) == 0) {
                if (c0691n.c(f18)) {
                    i13 = iV2;
                    i22 = 256;
                }
                i13 = iV2;
                f18 = f18;
                i14 = i34 | i22;
            } else {
                i13 = iV2;
                i14 = i34;
            }
        }
        int i35 = i19 & 8192;
        if (i35 != 0) {
            i15 = i14 | 3072;
        } else {
            int i36 = i14;
            if ((i13 & 3072) == 0) {
                int i37 = c0691n.c(f17) ? 2048 : 1024;
                f17 = f17;
                i15 = i36 | i37;
            } else {
                i15 = i36;
            }
        }
        int i38 = i19 & 16384;
        if (i38 != 0) {
            i16 = i15 | 24576;
            mVar = mVar4;
        } else {
            int i39 = i15;
            if ((i13 & 24576) == 0) {
                mVar = mVar4;
                i16 = i39 | (c0691n.f(mVar) ? 16384 : 8192);
            } else {
                mVar = mVar4;
                i16 = i39;
            }
        }
        if ((i19 & 32768) == 0) {
            if ((i13 & 196608) == 0) {
                oVar = oVar4;
                if (c0691n.h(oVar)) {
                    i24 = 131072;
                }
                i16 |= i24;
            }
            oVar2 = oVar;
            if ((i12 & 306783379) != 306783378 && (i16 & 74899) == 74898 && c0691n.z()) {
                c0691n.N();
                f14 = f17;
                function5 = function5;
                f13 = f18;
                str2 = str;
                mVar3 = mVar;
                oVar3 = oVar2;
                i18 = i19;
                c0638u3 = c0638u2A;
                w3 = wA;
                function2 = function9;
                function3 = function8;
                function4 = function7;
                z12 = z14;
                pVar3 = pVar4;
            } else {
                c0691n.P();
                i17 = iV & 1;
                t3 = C0681i.f10754a;
                if (i17 != 0 || c0691n.y()) {
                    if (i23 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    }
                    if (i25 != 0) {
                        pVar = pVar4;
                        z14 = true;
                    }
                    if (i27 != 0) {
                        function7 = null;
                    }
                    if (i28 != 0) {
                        function8 = null;
                    }
                    if (i30 != 0) {
                        function9 = null;
                    }
                    if ((i19 & 1024) != 0) {
                        float f20 = AbstractC0642v2.f10526a;
                        c0691n.U(1006952150);
                        wA = J2.a(p285y.T.f38662b, c0691n);
                        c0691n.q(false);
                        i16 &= -15;
                    }
                    if ((i19 & 2048) != 0) {
                        c0638u2A = AbstractC0642v2.a(c0691n);
                        i16 &= -113;
                    }
                    if (i33 != 0) {
                        f10 = AbstractC0642v2.f10526a;
                    } else {
                        f10 = f18;
                    }
                    if (i35 != 0) {
                        f17 = AbstractC0642v2.f10527b;
                    }
                    if (i38 != 0) {
                        androidx.compose.ui.p pVar5 = pVar;
                        c0691n.U(-32072212);
                        objJ = c0691n.J();
                        if (objJ == t3) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        androidx.compose.foundation.interaction.m mVar5 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n.q(false);
                        t3 = t3;
                        f11 = f10;
                        pVar2 = pVar5;
                        f12 = f17;
                        str = str;
                        w = wA;
                        c0638u2 = c0638u2A;
                        mVar2 = mVar5;
                    } else {
                        f11 = f10;
                        pVar2 = pVar;
                        f12 = f17;
                    }
                    c0691n.r();
                    androidx.compose.runtime.T t8 = t3;
                    gVar = (androidx.compose.ui.focus.g) c0691n.k(AbstractC0801d0.f11933f);
                    final String str4 = str;
                    long j = c0638u2.f10512a;
                    androidx.compose.ui.p pVar6 = pVar2;
                    i18 = i19;
                    str2 = str4;
                    int i40 = i16 << 6;
                    AbstractC0550c3.a(androidx.compose.foundation.layout.j0.o(pVar2.f0(new ZIndexElement(1.0f)), AbstractC0646w2.c), w, j, AbstractC0572h0.b(j, c0691n), f11, f12, null, androidx.compose.runtime.internal.b.b(c0691n, 1088676554, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r3v7, types: [androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$2$1$1, kotlin.jvm.internal.Lambda] */
                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i41) {
                            if ((i41 & 3) == 2) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            String str5 = str4;
                            Function1 function10 = function1;
                            Function1 function11 = function5;
                            boolean z15 = z13;
                            Function1 function12 = function6;
                            boolean z16 = z14;
                            Function2 function13 = function7;
                            Function2 function14 = function8;
                            Function2 function15 = function9;
                            final C0638u2 c0638u4 = c0638u2;
                            androidx.compose.foundation.interaction.m mVar6 = mVar2;
                            final p051dc.o oVar5 = oVar2;
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            c0691n3.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n3);
                            c0691n3.U(-1323940314);
                            int i42 = c0691n3.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                            c0691n3.X();
                            if (c0691n3.f10797O) {
                                c0691n3.l(aVar);
                            } else {
                                c0691n3.g0();
                            }
                            C0663c.R(c0691n3, hA, C0775g.f11722f);
                            C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function16 = C0775g.f11723g;
                            if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i42))) {
                                androidx.appcompat.widget.d1.v(i42, c0691n3, i42, function16);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                            AbstractC0646w2.a(str5, function10, function11, z15, function12, null, z16, function13, function14, function15, c0638u4.c, mVar6, c0691n3, 0, 0, 32);
                            AbstractC0398d.e(C0470v.f8785a, z15, null, AbstractC0646w2.f10538i, AbstractC0646w2.j, null, androidx.compose.runtime.internal.b.b(c0691n3, 1804538904, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                public final void invoke(InterfaceC0408n interfaceC0408n, InterfaceC0683j interfaceC0683j3, int i43) {
                                    C0691n c0691n4 = (C0691n) interfaceC0683j3;
                                    float f21 = ((Configuration) c0691n4.k(androidx.compose.ui.platform.N.f11851a)).screenHeightDp;
                                    c0691n4.U(747855826);
                                    boolean zC = c0691n4.c(f21);
                                    Object objJ4 = c0691n4.J();
                                    androidx.compose.runtime.T t10 = C0681i.f10754a;
                                    if (zC || objJ4 == t10) {
                                        objJ4 = new T.e(f21 * 0.6666667f);
                                        c0691n4.d0(objJ4);
                                    }
                                    float f22 = ((T.e) objJ4).f4783a;
                                    c0691n4.q(false);
                                    c0691n4.U(747855974);
                                    boolean zC2 = c0691n4.c(f22);
                                    Object objJ5 = c0691n4.J();
                                    if (zC2 || objJ5 == t10) {
                                        T.e eVar = new T.e(AbstractC0646w2.f10532b);
                                        T.e eVar2 = new T.e(f22);
                                        if (eVar.compareTo(eVar2) > 0) {
                                            eVar = eVar2;
                                        }
                                        objJ5 = new T.e(eVar.f4783a);
                                        c0691n4.d0(objJ5);
                                    }
                                    float f23 = ((T.e) objJ5).f4783a;
                                    c0691n4.q(false);
                                    androidx.compose.ui.p pVarD = androidx.compose.foundation.layout.j0.d(androidx.compose.ui.m.f11532a, f23, f22);
                                    C0638u2 c0638u5 = c0638u4;
                                    p051dc.o oVar6 = oVar5;
                                    c0691n4.U(-483455358);
                                    androidx.compose.ui.layout.H hA2 = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                                    c0691n4.U(-1323940314);
                                    int i44 = c0691n4.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar2 = C0775g.f11719b;
                                    androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarD);
                                    c0691n4.X();
                                    if (c0691n4.f10797O) {
                                        c0691n4.l(aVar2);
                                    } else {
                                        c0691n4.g0();
                                    }
                                    C0663c.R(c0691n4, hA2, C0775g.f11722f);
                                    C0663c.R(c0691n4, interfaceC0688l0M2, C0775g.f11721e);
                                    Function2 function17 = C0775g.f11723g;
                                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i44))) {
                                        androidx.appcompat.widget.d1.v(i44, c0691n4, i44, function17);
                                    }
                                    androidx.appcompat.widget.d1.w(0, aVarL2, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                    AbstractC0581j.j(null, CropImageView.DEFAULT_ASPECT_RATIO, c0638u5.f10513b, c0691n4, 0, 3);
                                    oVar6.invoke(C0470v.f8785a, c0691n4, 6);
                                    c0691n4.q(false);
                                    androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                                }

                                @Override // p051dc.o
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    invoke((InterfaceC0408n) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                                    return kotlin.m.f33901a;
                                }
                            }), c0691n3, 1600518, 18);
                            androidx.appcompat.widget.d1.A(c0691n3, false, true, false, false);
                        }
                    }), c0691n, ((i16 << 3) & 112) | 12582912 | (i40 & 57344) | (i40 & 458752), 64);
                    boolean zBooleanValue = ((Boolean) androidx.compose.foundation.interaction.h.a(mVar2, c0691n, (i16 >> 12) & 14).getValue()).booleanValue();
                    if (z13 && zBooleanValue) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z13);
                    c0691n.U(-32070300);
                    zG = c0691n.g(z10) | c0691n.h(gVar);
                    objJ2 = c0691n.J();
                    if (zG || objJ2 == t8) {
                        objJ2 = new SearchBar_androidKt$DockedSearchBar$3$1(z10, gVar, null);
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    int i41 = (i12 >> 9) & 14;
                    C0663c.e(c0691n, boolValueOf, (Function2) objJ2);
                    c0691n.U(-32069972);
                    z11 = (i12 & 57344) == 16384;
                    objJ3 = c0691n.J();
                    if (z11 || objJ3 == t8) {
                        objJ3 = new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$4$1
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m240invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m240invoke() {
                                function6.invoke(Boolean.FALSE);
                            }
                        };
                        c0691n.d0(objJ3);
                    }
                    c0691n.q(false);
                    androidx.activity.compose.e.a(z13, (p051dc.a) objJ3, c0691n, i41, 0);
                    Function2 function10 = function7;
                    z12 = z14;
                    pVar3 = pVar6;
                    oVar3 = oVar2;
                    c0638u3 = c0638u2;
                    function2 = function9;
                    function3 = function8;
                    function4 = function10;
                    function1 = function1;
                    f13 = f11;
                    f14 = f12;
                    mVar3 = mVar2;
                    w3 = w;
                } else {
                    c0691n.N();
                    if ((i19 & 1024) != 0) {
                        i16 &= -15;
                    }
                    if ((i19 & 2048) != 0) {
                        i16 &= -113;
                    }
                    f12 = f17;
                    f11 = f18;
                    pVar2 = pVar4;
                }
                w = wA;
                c0638u2 = c0638u2A;
                mVar2 = mVar;
                c0691n.r();
                androidx.compose.runtime.T t10 = t3;
                gVar = (androidx.compose.ui.focus.g) c0691n.k(AbstractC0801d0.f11933f);
                final String str5 = str;
                long j2 = c0638u2.f10512a;
                androidx.compose.ui.p pVar7 = pVar2;
                i18 = i19;
                str2 = str5;
                int i42 = i16 << 6;
                AbstractC0550c3.a(androidx.compose.foundation.layout.j0.o(pVar2.f0(new ZIndexElement(1.0f)), AbstractC0646w2.c), w, j2, AbstractC0572h0.b(j2, c0691n), f11, f12, null, androidx.compose.runtime.internal.b.b(c0691n, 1088676554, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r3v7, types: [androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$2$1$1, kotlin.jvm.internal.Lambda] */
                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i43) {
                        if ((i43 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        String str6 = str5;
                        Function1 function11 = function1;
                        Function1 function12 = function5;
                        boolean z15 = z13;
                        Function1 function13 = function6;
                        boolean z16 = z14;
                        Function2 function14 = function7;
                        Function2 function15 = function8;
                        Function2 function16 = function9;
                        final C0638u2 c0638u4 = c0638u2;
                        androidx.compose.foundation.interaction.m mVar6 = mVar2;
                        final p051dc.o oVar5 = oVar2;
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        c0691n3.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n3);
                        c0691n3.U(-1323940314);
                        int i44 = c0691n3.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                        c0691n3.X();
                        if (c0691n3.f10797O) {
                            c0691n3.l(aVar);
                        } else {
                            c0691n3.g0();
                        }
                        C0663c.R(c0691n3, hA, C0775g.f11722f);
                        C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function17 = C0775g.f11723g;
                        if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i44))) {
                            androidx.appcompat.widget.d1.v(i44, c0691n3, i44, function17);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                        AbstractC0646w2.a(str6, function11, function12, z15, function13, null, z16, function14, function15, function16, c0638u4.c, mVar6, c0691n3, 0, 0, 32);
                        AbstractC0398d.e(C0470v.f8785a, z15, null, AbstractC0646w2.f10538i, AbstractC0646w2.j, null, androidx.compose.runtime.internal.b.b(c0691n3, 1804538904, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            public final void invoke(InterfaceC0408n interfaceC0408n, InterfaceC0683j interfaceC0683j3, int i45) {
                                C0691n c0691n4 = (C0691n) interfaceC0683j3;
                                float f21 = ((Configuration) c0691n4.k(androidx.compose.ui.platform.N.f11851a)).screenHeightDp;
                                c0691n4.U(747855826);
                                boolean zC = c0691n4.c(f21);
                                Object objJ4 = c0691n4.J();
                                androidx.compose.runtime.T t11 = C0681i.f10754a;
                                if (zC || objJ4 == t11) {
                                    objJ4 = new T.e(f21 * 0.6666667f);
                                    c0691n4.d0(objJ4);
                                }
                                float f22 = ((T.e) objJ4).f4783a;
                                c0691n4.q(false);
                                c0691n4.U(747855974);
                                boolean zC2 = c0691n4.c(f22);
                                Object objJ5 = c0691n4.J();
                                if (zC2 || objJ5 == t11) {
                                    T.e eVar = new T.e(AbstractC0646w2.f10532b);
                                    T.e eVar2 = new T.e(f22);
                                    if (eVar.compareTo(eVar2) > 0) {
                                        eVar = eVar2;
                                    }
                                    objJ5 = new T.e(eVar.f4783a);
                                    c0691n4.d0(objJ5);
                                }
                                float f23 = ((T.e) objJ5).f4783a;
                                c0691n4.q(false);
                                androidx.compose.ui.p pVarD = androidx.compose.foundation.layout.j0.d(androidx.compose.ui.m.f11532a, f23, f22);
                                C0638u2 c0638u5 = c0638u4;
                                p051dc.o oVar6 = oVar5;
                                c0691n4.U(-483455358);
                                androidx.compose.ui.layout.H hA2 = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                                c0691n4.U(-1323940314);
                                int i46 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar2 = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarD);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar2);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hA2, C0775g.f11722f);
                                C0663c.R(c0691n4, interfaceC0688l0M2, C0775g.f11721e);
                                Function2 function18 = C0775g.f11723g;
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i46))) {
                                    androidx.appcompat.widget.d1.v(i46, c0691n4, i46, function18);
                                }
                                androidx.appcompat.widget.d1.w(0, aVarL2, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                AbstractC0581j.j(null, CropImageView.DEFAULT_ASPECT_RATIO, c0638u5.f10513b, c0691n4, 0, 3);
                                oVar6.invoke(C0470v.f8785a, c0691n4, 6);
                                c0691n4.q(false);
                                androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                            }

                            @Override // p051dc.o
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((InterfaceC0408n) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                                return kotlin.m.f33901a;
                            }
                        }), c0691n3, 1600518, 18);
                        androidx.appcompat.widget.d1.A(c0691n3, false, true, false, false);
                    }
                }), c0691n, ((i16 << 3) & 112) | 12582912 | (i42 & 57344) | (i42 & 458752), 64);
                boolean zBooleanValue2 = ((Boolean) androidx.compose.foundation.interaction.h.a(mVar2, c0691n, (i16 >> 12) & 14).getValue()).booleanValue();
                if (z13) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                Boolean boolValueOf2 = Boolean.valueOf(z13);
                c0691n.U(-32070300);
                zG = c0691n.g(z10) | c0691n.h(gVar);
                objJ2 = c0691n.J();
                if (zG) {
                    objJ2 = new SearchBar_androidKt$DockedSearchBar$3$1(z10, gVar, null);
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new SearchBar_androidKt$DockedSearchBar$3$1(z10, gVar, null);
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                int i43 = (i12 >> 9) & 14;
                C0663c.e(c0691n, boolValueOf2, (Function2) objJ2);
                c0691n.U(-32069972);
                if ((i12 & 57344) == 16384) {
                }
                objJ3 = c0691n.J();
                if (z11) {
                    objJ3 = new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$4$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m240invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m240invoke() {
                            function6.invoke(Boolean.FALSE);
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    objJ3 = new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$4$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m240invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m240invoke() {
                            function6.invoke(Boolean.FALSE);
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                androidx.activity.compose.e.a(z13, (p051dc.a) objJ3, c0691n, i43, 0);
                Function2 function11 = function7;
                z12 = z14;
                pVar3 = pVar7;
                oVar3 = oVar2;
                c0638u3 = c0638u2;
                function2 = function9;
                function3 = function8;
                function4 = function11;
                function1 = function1;
                f13 = f11;
                f14 = f12;
                mVar3 = mVar2;
                w3 = w;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new SearchBar_androidKt$DockedSearchBar$5(str2, function1, function5, z13, function6, pVar3, z12, function4, function3, function2, w3, c0638u3, f13, f14, mVar3, oVar3, iV, i13, i18);
            }
        }
        i16 |= 196608;
        oVar = oVar4;
        oVar2 = oVar;
        if ((i12 & 306783379) != 306783378) {
            c0691n.P();
            i17 = iV & 1;
            t3 = C0681i.f10754a;
            if (i17 != 0) {
                if (i23 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i25 != 0) {
                    pVar = pVar4;
                    z14 = true;
                }
                if (i27 != 0) {
                    function7 = null;
                }
                if (i28 != 0) {
                    function8 = null;
                }
                if (i30 != 0) {
                    function9 = null;
                }
                if ((i19 & 1024) != 0) {
                    float f21 = AbstractC0642v2.f10526a;
                    c0691n.U(1006952150);
                    wA = J2.a(p285y.T.f38662b, c0691n);
                    c0691n.q(false);
                    i16 &= -15;
                }
                if ((i19 & 2048) != 0) {
                    c0638u2A = AbstractC0642v2.a(c0691n);
                    i16 &= -113;
                }
                if (i33 != 0) {
                    f10 = AbstractC0642v2.f10526a;
                } else {
                    f10 = f18;
                }
                if (i35 != 0) {
                    f17 = AbstractC0642v2.f10527b;
                }
                if (i38 != 0) {
                    androidx.compose.ui.p pVar8 = pVar;
                    c0691n.U(-32072212);
                    objJ = c0691n.J();
                    if (objJ == t3) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    androidx.compose.foundation.interaction.m mVar6 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n.q(false);
                    t3 = t3;
                    f11 = f10;
                    pVar2 = pVar8;
                    f12 = f17;
                    str = str;
                    w = wA;
                    c0638u2 = c0638u2A;
                    mVar2 = mVar6;
                } else {
                    f11 = f10;
                    pVar2 = pVar;
                    f12 = f17;
                    w = wA;
                    c0638u2 = c0638u2A;
                    mVar2 = mVar;
                }
            } else {
                if (i23 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i25 != 0) {
                    pVar = pVar4;
                    z14 = true;
                }
                if (i27 != 0) {
                    function7 = null;
                }
                if (i28 != 0) {
                    function8 = null;
                }
                if (i30 != 0) {
                    function9 = null;
                }
                if ((i19 & 1024) != 0) {
                    float f22 = AbstractC0642v2.f10526a;
                    c0691n.U(1006952150);
                    wA = J2.a(p285y.T.f38662b, c0691n);
                    c0691n.q(false);
                    i16 &= -15;
                }
                if ((i19 & 2048) != 0) {
                    c0638u2A = AbstractC0642v2.a(c0691n);
                    i16 &= -113;
                }
                if (i33 != 0) {
                    f10 = AbstractC0642v2.f10526a;
                } else {
                    f10 = f18;
                }
                if (i35 != 0) {
                    f17 = AbstractC0642v2.f10527b;
                }
                if (i38 != 0) {
                    androidx.compose.ui.p pVar9 = pVar;
                    c0691n.U(-32072212);
                    objJ = c0691n.J();
                    if (objJ == t3) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    androidx.compose.foundation.interaction.m mVar7 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n.q(false);
                    t3 = t3;
                    f11 = f10;
                    pVar2 = pVar9;
                    f12 = f17;
                    str = str;
                    w = wA;
                    c0638u2 = c0638u2A;
                    mVar2 = mVar7;
                } else {
                    f11 = f10;
                    pVar2 = pVar;
                    f12 = f17;
                    w = wA;
                    c0638u2 = c0638u2A;
                    mVar2 = mVar;
                }
            }
            c0691n.r();
            androidx.compose.runtime.T t11 = t3;
            gVar = (androidx.compose.ui.focus.g) c0691n.k(AbstractC0801d0.f11933f);
            final String str6 = str;
            long j3 = c0638u2.f10512a;
            androidx.compose.ui.p pVar10 = pVar2;
            i18 = i19;
            str2 = str6;
            int i44 = i16 << 6;
            AbstractC0550c3.a(androidx.compose.foundation.layout.j0.o(pVar2.f0(new ZIndexElement(1.0f)), AbstractC0646w2.c), w, j3, AbstractC0572h0.b(j3, c0691n), f11, f12, null, androidx.compose.runtime.internal.b.b(c0691n, 1088676554, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r3v7, types: [androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$2$1$1, kotlin.jvm.internal.Lambda] */
                public final void invoke(InterfaceC0683j interfaceC0683j2, int i45) {
                    if ((i45 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    String str7 = str6;
                    Function1 function12 = function1;
                    Function1 function13 = function5;
                    boolean z15 = z13;
                    Function1 function14 = function6;
                    boolean z16 = z14;
                    Function2 function15 = function7;
                    Function2 function16 = function8;
                    Function2 function17 = function9;
                    final C0638u2 c0638u4 = c0638u2;
                    androidx.compose.foundation.interaction.m mVar8 = mVar2;
                    final p051dc.o oVar5 = oVar2;
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(-483455358);
                    androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n3);
                    c0691n3.U(-1323940314);
                    int i46 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar);
                    } else {
                        c0691n3.g0();
                    }
                    C0663c.R(c0691n3, hA, C0775g.f11722f);
                    C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function18 = C0775g.f11723g;
                    if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i46))) {
                        androidx.appcompat.widget.d1.v(i46, c0691n3, i46, function18);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                    AbstractC0646w2.a(str7, function12, function13, z15, function14, null, z16, function15, function16, function17, c0638u4.c, mVar8, c0691n3, 0, 0, 32);
                    AbstractC0398d.e(C0470v.f8785a, z15, null, AbstractC0646w2.f10538i, AbstractC0646w2.j, null, androidx.compose.runtime.internal.b.b(c0691n3, 1804538904, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        public final void invoke(InterfaceC0408n interfaceC0408n, InterfaceC0683j interfaceC0683j3, int i47) {
                            C0691n c0691n4 = (C0691n) interfaceC0683j3;
                            float f23 = ((Configuration) c0691n4.k(androidx.compose.ui.platform.N.f11851a)).screenHeightDp;
                            c0691n4.U(747855826);
                            boolean zC = c0691n4.c(f23);
                            Object objJ4 = c0691n4.J();
                            androidx.compose.runtime.T t12 = C0681i.f10754a;
                            if (zC || objJ4 == t12) {
                                objJ4 = new T.e(f23 * 0.6666667f);
                                c0691n4.d0(objJ4);
                            }
                            float f24 = ((T.e) objJ4).f4783a;
                            c0691n4.q(false);
                            c0691n4.U(747855974);
                            boolean zC2 = c0691n4.c(f24);
                            Object objJ5 = c0691n4.J();
                            if (zC2 || objJ5 == t12) {
                                T.e eVar = new T.e(AbstractC0646w2.f10532b);
                                T.e eVar2 = new T.e(f24);
                                if (eVar.compareTo(eVar2) > 0) {
                                    eVar = eVar2;
                                }
                                objJ5 = new T.e(eVar.f4783a);
                                c0691n4.d0(objJ5);
                            }
                            float f25 = ((T.e) objJ5).f4783a;
                            c0691n4.q(false);
                            androidx.compose.ui.p pVarD = androidx.compose.foundation.layout.j0.d(androidx.compose.ui.m.f11532a, f25, f24);
                            C0638u2 c0638u5 = c0638u4;
                            p051dc.o oVar6 = oVar5;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA2 = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i48 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar2 = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarD);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar2);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA2, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M2, C0775g.f11721e);
                            Function2 function19 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i48))) {
                                androidx.appcompat.widget.d1.v(i48, c0691n4, i48, function19);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL2, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            AbstractC0581j.j(null, CropImageView.DEFAULT_ASPECT_RATIO, c0638u5.f10513b, c0691n4, 0, 3);
                            oVar6.invoke(C0470v.f8785a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((InterfaceC0408n) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }
                    }), c0691n3, 1600518, 18);
                    androidx.appcompat.widget.d1.A(c0691n3, false, true, false, false);
                }
            }), c0691n, ((i16 << 3) & 112) | 12582912 | (i44 & 57344) | (i44 & 458752), 64);
            boolean zBooleanValue3 = ((Boolean) androidx.compose.foundation.interaction.h.a(mVar2, c0691n, (i16 >> 12) & 14).getValue()).booleanValue();
            if (z13) {
                z10 = false;
            } else {
                z10 = false;
            }
            Boolean boolValueOf3 = Boolean.valueOf(z13);
            c0691n.U(-32070300);
            zG = c0691n.g(z10) | c0691n.h(gVar);
            objJ2 = c0691n.J();
            if (zG) {
                objJ2 = new SearchBar_androidKt$DockedSearchBar$3$1(z10, gVar, null);
                c0691n.d0(objJ2);
            } else {
                objJ2 = new SearchBar_androidKt$DockedSearchBar$3$1(z10, gVar, null);
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            int i45 = (i12 >> 9) & 14;
            C0663c.e(c0691n, boolValueOf3, (Function2) objJ2);
            c0691n.U(-32069972);
            if ((i12 & 57344) == 16384) {
            }
            objJ3 = c0691n.J();
            if (z11) {
                objJ3 = new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$4$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m240invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m240invoke() {
                        function6.invoke(Boolean.FALSE);
                    }
                };
                c0691n.d0(objJ3);
            } else {
                objJ3 = new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$4$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m240invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m240invoke() {
                        function6.invoke(Boolean.FALSE);
                    }
                };
                c0691n.d0(objJ3);
            }
            c0691n.q(false);
            androidx.activity.compose.e.a(z13, (p051dc.a) objJ3, c0691n, i45, 0);
            Function2 function12 = function7;
            z12 = z14;
            pVar3 = pVar10;
            oVar3 = oVar2;
            c0638u3 = c0638u2;
            function2 = function9;
            function3 = function8;
            function4 = function12;
            function1 = function1;
            f13 = f11;
            f14 = f12;
            mVar3 = mVar2;
            w3 = w;
        } else {
            c0691n.P();
            i17 = iV & 1;
            t3 = C0681i.f10754a;
            if (i17 != 0) {
                if (i23 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i25 != 0) {
                    pVar = pVar4;
                    z14 = true;
                }
                if (i27 != 0) {
                    function7 = null;
                }
                if (i28 != 0) {
                    function8 = null;
                }
                if (i30 != 0) {
                    function9 = null;
                }
                if ((i19 & 1024) != 0) {
                    float f23 = AbstractC0642v2.f10526a;
                    c0691n.U(1006952150);
                    wA = J2.a(p285y.T.f38662b, c0691n);
                    c0691n.q(false);
                    i16 &= -15;
                }
                if ((i19 & 2048) != 0) {
                    c0638u2A = AbstractC0642v2.a(c0691n);
                    i16 &= -113;
                }
                if (i33 != 0) {
                    f10 = AbstractC0642v2.f10526a;
                } else {
                    f10 = f18;
                }
                if (i35 != 0) {
                    f17 = AbstractC0642v2.f10527b;
                }
                if (i38 != 0) {
                    androidx.compose.ui.p pVar11 = pVar;
                    c0691n.U(-32072212);
                    objJ = c0691n.J();
                    if (objJ == t3) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    androidx.compose.foundation.interaction.m mVar8 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n.q(false);
                    t3 = t3;
                    f11 = f10;
                    pVar2 = pVar11;
                    f12 = f17;
                    str = str;
                    w = wA;
                    c0638u2 = c0638u2A;
                    mVar2 = mVar8;
                } else {
                    f11 = f10;
                    pVar2 = pVar;
                    f12 = f17;
                    w = wA;
                    c0638u2 = c0638u2A;
                    mVar2 = mVar;
                }
            } else {
                if (i23 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i25 != 0) {
                    pVar = pVar4;
                    z14 = true;
                }
                if (i27 != 0) {
                    function7 = null;
                }
                if (i28 != 0) {
                    function8 = null;
                }
                if (i30 != 0) {
                    function9 = null;
                }
                if ((i19 & 1024) != 0) {
                    float f24 = AbstractC0642v2.f10526a;
                    c0691n.U(1006952150);
                    wA = J2.a(p285y.T.f38662b, c0691n);
                    c0691n.q(false);
                    i16 &= -15;
                }
                if ((i19 & 2048) != 0) {
                    c0638u2A = AbstractC0642v2.a(c0691n);
                    i16 &= -113;
                }
                if (i33 != 0) {
                    f10 = AbstractC0642v2.f10526a;
                } else {
                    f10 = f18;
                }
                if (i35 != 0) {
                    f17 = AbstractC0642v2.f10527b;
                }
                if (i38 != 0) {
                    androidx.compose.ui.p pVar12 = pVar;
                    c0691n.U(-32072212);
                    objJ = c0691n.J();
                    if (objJ == t3) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    androidx.compose.foundation.interaction.m mVar9 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n.q(false);
                    t3 = t3;
                    f11 = f10;
                    pVar2 = pVar12;
                    f12 = f17;
                    str = str;
                    w = wA;
                    c0638u2 = c0638u2A;
                    mVar2 = mVar9;
                } else {
                    f11 = f10;
                    pVar2 = pVar;
                    f12 = f17;
                    w = wA;
                    c0638u2 = c0638u2A;
                    mVar2 = mVar;
                }
            }
            c0691n.r();
            androidx.compose.runtime.T t12 = t3;
            gVar = (androidx.compose.ui.focus.g) c0691n.k(AbstractC0801d0.f11933f);
            final String str7 = str;
            long j9 = c0638u2.f10512a;
            androidx.compose.ui.p pVar13 = pVar2;
            i18 = i19;
            str2 = str7;
            int i46 = i16 << 6;
            AbstractC0550c3.a(androidx.compose.foundation.layout.j0.o(pVar2.f0(new ZIndexElement(1.0f)), AbstractC0646w2.c), w, j9, AbstractC0572h0.b(j9, c0691n), f11, f12, null, androidx.compose.runtime.internal.b.b(c0691n, 1088676554, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r3v7, types: [androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$2$1$1, kotlin.jvm.internal.Lambda] */
                public final void invoke(InterfaceC0683j interfaceC0683j2, int i47) {
                    if ((i47 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    String str8 = str7;
                    Function1 function13 = function1;
                    Function1 function14 = function5;
                    boolean z15 = z13;
                    Function1 function15 = function6;
                    boolean z16 = z14;
                    Function2 function16 = function7;
                    Function2 function17 = function8;
                    Function2 function18 = function9;
                    final C0638u2 c0638u4 = c0638u2;
                    androidx.compose.foundation.interaction.m mVar10 = mVar2;
                    final p051dc.o oVar5 = oVar2;
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(-483455358);
                    androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n3);
                    c0691n3.U(-1323940314);
                    int i48 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar);
                    } else {
                        c0691n3.g0();
                    }
                    C0663c.R(c0691n3, hA, C0775g.f11722f);
                    C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function19 = C0775g.f11723g;
                    if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i48))) {
                        androidx.appcompat.widget.d1.v(i48, c0691n3, i48, function19);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                    AbstractC0646w2.a(str8, function13, function14, z15, function15, null, z16, function16, function17, function18, c0638u4.c, mVar10, c0691n3, 0, 0, 32);
                    AbstractC0398d.e(C0470v.f8785a, z15, null, AbstractC0646w2.f10538i, AbstractC0646w2.j, null, androidx.compose.runtime.internal.b.b(c0691n3, 1804538904, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        public final void invoke(InterfaceC0408n interfaceC0408n, InterfaceC0683j interfaceC0683j3, int i49) {
                            C0691n c0691n4 = (C0691n) interfaceC0683j3;
                            float f25 = ((Configuration) c0691n4.k(androidx.compose.ui.platform.N.f11851a)).screenHeightDp;
                            c0691n4.U(747855826);
                            boolean zC = c0691n4.c(f25);
                            Object objJ4 = c0691n4.J();
                            androidx.compose.runtime.T t13 = C0681i.f10754a;
                            if (zC || objJ4 == t13) {
                                objJ4 = new T.e(f25 * 0.6666667f);
                                c0691n4.d0(objJ4);
                            }
                            float f26 = ((T.e) objJ4).f4783a;
                            c0691n4.q(false);
                            c0691n4.U(747855974);
                            boolean zC2 = c0691n4.c(f26);
                            Object objJ5 = c0691n4.J();
                            if (zC2 || objJ5 == t13) {
                                T.e eVar = new T.e(AbstractC0646w2.f10532b);
                                T.e eVar2 = new T.e(f26);
                                if (eVar.compareTo(eVar2) > 0) {
                                    eVar = eVar2;
                                }
                                objJ5 = new T.e(eVar.f4783a);
                                c0691n4.d0(objJ5);
                            }
                            float f27 = ((T.e) objJ5).f4783a;
                            c0691n4.q(false);
                            androidx.compose.ui.p pVarD = androidx.compose.foundation.layout.j0.d(androidx.compose.ui.m.f11532a, f27, f26);
                            C0638u2 c0638u5 = c0638u4;
                            p051dc.o oVar6 = oVar5;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA2 = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i410 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar2 = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarD);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar2);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA2, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M2, C0775g.f11721e);
                            Function2 function110 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i410))) {
                                androidx.appcompat.widget.d1.v(i410, c0691n4, i410, function110);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL2, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            AbstractC0581j.j(null, CropImageView.DEFAULT_ASPECT_RATIO, c0638u5.f10513b, c0691n4, 0, 3);
                            oVar6.invoke(C0470v.f8785a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((InterfaceC0408n) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }
                    }), c0691n3, 1600518, 18);
                    androidx.appcompat.widget.d1.A(c0691n3, false, true, false, false);
                }
            }), c0691n, ((i16 << 3) & 112) | 12582912 | (i46 & 57344) | (i46 & 458752), 64);
            boolean zBooleanValue4 = ((Boolean) androidx.compose.foundation.interaction.h.a(mVar2, c0691n, (i16 >> 12) & 14).getValue()).booleanValue();
            if (z13) {
                z10 = false;
            } else {
                z10 = false;
            }
            Boolean boolValueOf4 = Boolean.valueOf(z13);
            c0691n.U(-32070300);
            zG = c0691n.g(z10) | c0691n.h(gVar);
            objJ2 = c0691n.J();
            if (zG) {
                objJ2 = new SearchBar_androidKt$DockedSearchBar$3$1(z10, gVar, null);
                c0691n.d0(objJ2);
            } else {
                objJ2 = new SearchBar_androidKt$DockedSearchBar$3$1(z10, gVar, null);
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            int i47 = (i12 >> 9) & 14;
            C0663c.e(c0691n, boolValueOf4, (Function2) objJ2);
            c0691n.U(-32069972);
            if ((i12 & 57344) == 16384) {
            }
            objJ3 = c0691n.J();
            if (z11) {
                objJ3 = new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$4$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m240invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m240invoke() {
                        function6.invoke(Boolean.FALSE);
                    }
                };
                c0691n.d0(objJ3);
            } else {
                objJ3 = new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$4$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m240invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m240invoke() {
                        function6.invoke(Boolean.FALSE);
                    }
                };
                c0691n.d0(objJ3);
            }
            c0691n.q(false);
            androidx.activity.compose.e.a(z13, (p051dc.a) objJ3, c0691n, i47, 0);
            Function2 function13 = function7;
            z12 = z14;
            pVar3 = pVar13;
            oVar3 = oVar2;
            c0638u3 = c0638u2;
            function2 = function9;
            function3 = function8;
            function4 = function13;
            function1 = function1;
            f13 = f11;
            f14 = f12;
            mVar3 = mVar2;
            w3 = w;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new SearchBar_androidKt$DockedSearchBar$5(str2, function1, function5, z13, function6, pVar3, z12, function4, function3, function2, w3, c0638u3, f13, f14, mVar3, oVar3, iV, i13, i18);
        }
    }
}
