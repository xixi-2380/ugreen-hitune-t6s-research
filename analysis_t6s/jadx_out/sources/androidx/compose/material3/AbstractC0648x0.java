package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: renamed from: androidx.compose.material3.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0648x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.foundation.layout.W f10543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f10544b = 16;

    static {
        float f10 = 24;
        f10543a = AbstractC0451b.c(f10, 10, f10, CropImageView.DEFAULT_ASPECT_RATIO, 8);
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [androidx.compose.material3.DateInputKt$DateInputContent$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r8v3, types: [androidx.compose.material3.DateInputKt$DateInputContent$3, kotlin.jvm.internal.Lambda] */
    public static final void a(final Long l3, final Function1 function1, final M m2, final p119ic.i iVar, final C0 c10, final D2 d10, final C0656z0 c0656z0, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        D2 d11;
        Object c0652y0;
        boolean z10;
        C0644w0 c0644w0;
        C0691n c0691n;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(643325609);
        if ((i3 & 6) == 0) {
            i10 = (c0691n2.f(l3) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n2.h(function1) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n2.h(m2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i10 |= c0691n2.h(iVar) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i10 |= (i3 & 32768) == 0 ? c0691n2.f(c10) : c0691n2.h(c10) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            d11 = d10;
            i10 |= c0691n2.f(d11) ? 131072 : DataUtil.SIZE_64K;
        } else {
            d11 = d10;
        }
        if ((1572864 & i3) == 0) {
            i10 |= c0691n2.f(c0656z0) ? 1048576 : 524288;
        }
        if ((599187 & i10) == 599186 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
        } else {
            Locale localeF = AbstractC0581j.F(c0691n2);
            c0691n2.U(-356766397);
            boolean zF = c0691n2.f(localeF);
            Object objJ = c0691n2.J();
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (zF || objJ == t3) {
                objJ = m2.c(localeF);
                c0691n2.d0(objJ);
            }
            C0644w0 c0644w1 = (C0644w0) objJ;
            c0691n2.q(false);
            String strL = AbstractC0581j.L(c0691n2, R.string.m3c_date_input_invalid_for_pattern);
            String strL2 = AbstractC0581j.L(c0691n2, R.string.m3c_date_input_invalid_year_range);
            String strL3 = AbstractC0581j.L(c0691n2, R.string.m3c_date_input_invalid_not_allowed);
            int i11 = i10;
            c0691n2.U(-356766049);
            boolean zF2 = c0691n2.f(c0644w1) | ((i11 & 57344) == 16384 || ((i11 & 32768) != 0 && c0691n2.f(c10)));
            Object objJ2 = c0691n2.J();
            if (zF2 || objJ2 == t3) {
                z10 = false;
                c0644w0 = c0644w1;
                c0652y0 = new C0652y0(iVar, d11, c0644w0, c10, strL, strL2, strL3, "");
                c0691n2.d0(c0652y0);
            } else {
                c0652y0 = objJ2;
                c0644w0 = c0644w1;
                z10 = false;
            }
            C0652y0 c0652y1 = (C0652y0) c0652y0;
            c0691n2.q(z10);
            final String upperCase = c0644w0.f10529a.toUpperCase(Locale.ROOT);
            kotlin.jvm.internal.h.f(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            final String strL4 = AbstractC0581j.L(c0691n2, R.string.m3c_date_input_label);
            androidx.compose.ui.p pVarM = AbstractC0451b.m(androidx.compose.foundation.layout.j0.f8717a, f10543a);
            c0652y1.f10563f = l3;
            int i12 = i11 << 3;
            c0691n = c0691n2;
            b(pVarM, l3, function1, m2, androidx.compose.runtime.internal.b.b(c0691n2, -1819015125, new Function2() { // from class: androidx.compose.material3.DateInputKt$DateInputContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i13) {
                    if ((i13 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    String str = strL4;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(-694340528);
                    boolean zF3 = c0691n4.f(strL4) | c0691n4.f(upperCase);
                    final String str2 = strL4;
                    final String str3 = upperCase;
                    Object objJ3 = c0691n4.J();
                    if (zF3 || objJ3 == C0681i.f10754a) {
                        objJ3 = new Function1() { // from class: androidx.compose.material3.DateInputKt$DateInputContent$2$1$1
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
                                androidx.compose.ui.semantics.t.k(vVar, str2 + ", " + str3);
                            }
                        };
                        c0691n4.d0(objJ3);
                    }
                    c0691n4.q(false);
                    z3.b(str, androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, (Function1) objJ3), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n4, 0, 0, 131068);
                }
            }), androidx.compose.runtime.internal.b.b(c0691n2, -564233108, new Function2() { // from class: androidx.compose.material3.DateInputKt$DateInputContent$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i13) {
                    if ((i13 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    z3.b(upperCase, androidx.compose.ui.semantics.n.a(androidx.compose.ui.m.f11532a, new Function1() { // from class: androidx.compose.material3.DateInputKt$DateInputContent$3.1
                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }
                    }), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131068);
                }
            }), 0, c0652y1, c0644w0, localeF, c0656z0, c0691n, (i12 & 112) | 1794054 | (i12 & 896) | (i12 & 7168), (i11 >> 18) & 14);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DateInputKt$DateInputContent$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i13) {
                    AbstractC0648x0.a(l3, function1, m2, iVar, c10, d10, c0656z0, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.material3.DateInputKt$DateInputTextField$3, kotlin.jvm.internal.Lambda] */
    public static final void b(final androidx.compose.ui.p pVar, final Long l3, final Function1 function1, final M m2, final Function2 function2, final Function2 function3, final int i3, final C0652y0 c0652y0, C0644w0 c0644w0, final Locale locale, final C0656z0 c0656z0, InterfaceC0683j interfaceC0683j, final int i10, final int i11) {
        int i12;
        Function1 function4;
        int i13;
        final InterfaceC0662b0 interfaceC0662b0;
        C0691n c0691n;
        final C0644w0 c0644w1 = c0644w0;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-857008589);
        if ((i10 & 6) == 0) {
            i12 = (c0691n2.f(pVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c0691n2.f(l3) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            function4 = function1;
            i12 |= c0691n2.h(function4) ? 256 : 128;
        } else {
            function4 = function1;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c0691n2.h(m2) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c0691n2.h(function2) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i12 |= c0691n2.h(function3) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= c0691n2.d(i3) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= c0691n2.f(c0652y0) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= c0691n2.f(c0644w1) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= c0691n2.h(locale) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (c0691n2.f(c0656z0) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i12 & 306783379) == 306783378 && (i13 & 3) == 2 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
        } else {
            InterfaceC0662b0 interfaceC0662b1 = (InterfaceC0662b0) androidx.compose.runtime.saveable.a.d(new Object[0], null, new p051dc.a() { // from class: androidx.compose.material3.DateInputKt$DateInputTextField$errorText$1
                @Override // p051dc.a
                public final InterfaceC0662b0 invoke() {
                    return C0663c.J("", androidx.compose.runtime.T.f10671f);
                }
            }, c0691n2, 3072, 6);
            Object[] objArr = new Object[0];
            X1.b bVar = androidx.compose.ui.text.input.w.f12343d;
            c0691n2.U(1947288557);
            int i14 = 234881024 & i12;
            boolean zH = ((i12 & 112) == 32) | c0691n2.h(m2) | (i14 == 67108864) | c0691n2.h(locale);
            Object objJ = c0691n2.J();
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (zH || objJ == t3) {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.DateInputKt$DateInputTextField$text$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Code duplicated, block: B:6:0x0016  */
                    @Override // p051dc.a
                    public final InterfaceC0662b0 invoke() {
                        String strA;
                        Long l10 = l3;
                        if (l10 != null) {
                            M m3 = m2;
                            C0644w0 c0644w2 = c0644w1;
                            strA = m3.a(l10.longValue(), c0644w2.c, locale);
                            if (strA == null) {
                                strA = "";
                            }
                        } else {
                            strA = "";
                        }
                        return C0663c.J(new androidx.compose.ui.text.input.w(strA, androidx.compose.ui.text.x.b(0, 0), 4), androidx.compose.runtime.T.f10671f);
                    }
                };
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            final InterfaceC0662b0 interfaceC0662b0C = androidx.compose.runtime.saveable.a.c(objArr, bVar, (p051dc.a) objJ, c0691n2);
            androidx.compose.ui.text.input.w wVar = (androidx.compose.ui.text.input.w) interfaceC0662b0C.getValue();
            c0691n2.U(1947289016);
            boolean zF = (i14 == 67108864) | c0691n2.f(interfaceC0662b0C) | c0691n2.f(interfaceC0662b1) | ((i12 & 896) == 256) | c0691n2.h(m2) | ((29360128 & i12) == 8388608) | ((3670016 & i12) == 1048576) | c0691n2.h(locale);
            Object objJ2 = c0691n2.J();
            if (zF || objJ2 == t3) {
                final Function1 function5 = function4;
                interfaceC0662b0 = interfaceC0662b1;
                Function1 function6 = new Function1() { // from class: androidx.compose.material3.DateInputKt$DateInputTextField$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(androidx.compose.ui.text.input.w wVar2) {
                        String str;
                        androidx.compose.ui.text.f fVar = wVar2.f12344a;
                        if (fVar.f12237a.length() <= c0644w1.c.length()) {
                            String str2 = fVar.f12237a;
                            for (int i15 = 0; i15 < str2.length(); i15++) {
                                if (!Character.isDigit(str2.charAt(i15))) {
                                    return;
                                }
                            }
                            InterfaceC0662b0 interfaceC0662b2 = interfaceC0662b0C;
                            androidx.compose.foundation.layout.W w = AbstractC0648x0.f10543a;
                            interfaceC0662b2.setValue(wVar2);
                            String string = kotlin.text.q.l1(fVar.f12237a).toString();
                            Long lValueOf = null;
                            if (string.length() == 0 || string.length() < c0644w1.c.length()) {
                                interfaceC0662b0.setValue("");
                                function5.invoke(null);
                                return;
                            }
                            L lJ = m2.j(string, c0644w1.c);
                            InterfaceC0662b0 interfaceC0662b3 = interfaceC0662b0;
                            C0652y0 c0652y1 = c0652y0;
                            p119ic.i iVar = c0652y1.f10559a;
                            if (lJ == null) {
                                String str3 = c0652y1.c;
                                String upperCase = c0652y1.f10560b.f10529a.toUpperCase(Locale.ROOT);
                                kotlin.jvm.internal.h.f(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                                str = String.format(str3, Arrays.copyOf(new Object[]{upperCase}, 1));
                            } else {
                                if (iVar.contains(lJ.f9930a)) {
                                    throw null;
                                }
                                str = String.format(c0652y1.f10561d, Arrays.copyOf(new Object[]{AbstractC0536a.a(iVar.f31153a, 7), AbstractC0536a.a(iVar.f31154b, 7)}, 2));
                            }
                            interfaceC0662b3.setValue(str);
                            Function1 function7 = function5;
                            if (((CharSequence) interfaceC0662b0.getValue()).length() == 0 && lJ != null) {
                                lValueOf = Long.valueOf(lJ.f9932d);
                            }
                            function7.invoke(lValueOf);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.text.input.w) obj);
                        return kotlin.m.f33901a;
                    }
                };
                c0644w1 = c0644w1;
                c0691n2.d0(function6);
                objJ2 = function6;
            } else {
                interfaceC0662b0 = interfaceC0662b1;
            }
            Function1 function7 = (Function1) objJ2;
            c0691n2.q(false);
            androidx.compose.ui.p pVarQ = AbstractC0451b.q(pVar, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, !kotlin.text.q.N0((CharSequence) interfaceC0662b0.getValue()) ? 0 : f10544b, 7);
            c0691n2.U(1947290848);
            boolean zF2 = c0691n2.f(interfaceC0662b0);
            Object objJ3 = c0691n2.J();
            if (zF2 || objJ3 == t3) {
                objJ3 = new Function1() { // from class: androidx.compose.material3.DateInputKt$DateInputTextField$2$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        if (kotlin.text.q.N0((CharSequence) interfaceC0662b0.getValue())) {
                            return;
                        }
                        String str = (String) interfaceC0662b0.getValue();
                        kotlin.reflect.y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                        ((androidx.compose.ui.semantics.k) vVar).d(androidx.compose.ui.semantics.r.f12140D, str);
                    }
                };
                c0691n2.d0(objJ3);
            }
            c0691n2.q(false);
            c0691n = c0691n2;
            AbstractC0584j2.a(wVar, function7, androidx.compose.ui.semantics.n.b(pVarQ, false, (Function1) objJ3), false, false, null, function2, function3, null, null, null, null, androidx.compose.runtime.internal.b.b(c0691n2, -591991974, new Function2() { // from class: androidx.compose.material3.DateInputKt$DateInputTextField$3
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i15) {
                    if ((i15 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    if (kotlin.text.q.N0((CharSequence) interfaceC0662b0.getValue())) {
                        return;
                    }
                    z3.b((String) interfaceC0662b0.getValue(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                }
            }), !kotlin.text.q.N0((CharSequence) interfaceC0662b0.getValue()), new p003a4.D(c0644w1), new androidx.compose.foundation.text.w(0, 3, 7, 17, false), null, true, 0, 0, null, null, c0656z0.f10594y, c0691n, (i12 << 6) & 33030144, 12779904, 0, 4001592);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DateInputKt$DateInputTextField$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i15) {
                    AbstractC0648x0.b(pVar, l3, function1, m2, function2, function3, i3, c0652y0, c0644w1, locale, c0656z0, interfaceC0683j2, C0663c.V(i10 | 1), C0663c.V(i11));
                }
            };
        }
    }
}
