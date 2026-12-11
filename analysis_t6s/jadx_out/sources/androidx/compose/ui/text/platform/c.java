package androidx.compose.ui.text.platform;

import C4.u;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.LeadingMarginSpan;
import androidx.compose.runtime.Q0;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.V;
import androidx.compose.ui.text.B;
import androidx.compose.ui.text.C0849e;
import androidx.compose.ui.text.font.C;
import androidx.compose.ui.text.font.D;
import androidx.compose.ui.text.font.j;
import androidx.compose.ui.text.font.k;
import androidx.compose.ui.text.font.l;
import androidx.compose.ui.text.font.q;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.m;
import androidx.compose.ui.text.n;
import androidx.compose.ui.text.p;
import androidx.compose.ui.text.r;
import androidx.compose.ui.text.style.o;
import androidx.compose.ui.text.v;
import com.jieli.lib.gif.GifError;
import com.yalantis.ucrop.view.CropImageView;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f12376b;
    public final List c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f12377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f12378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final T.b f12379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f12380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CharSequence f12381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.ui.text.android.i f12382i;
    public com.ugreen.unisdk.h6magic.jl.operate.c j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f12383l;

    /* JADX WARN: Code duplicated, block: B:109:0x0242  */
    /* JADX WARN: Code duplicated, block: B:11:0x005f  */
    /* JADX WARN: Code duplicated, block: B:121:0x025f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0261  */
    /* JADX WARN: Code duplicated, block: B:123:0x0264  */
    /* JADX WARN: Code duplicated, block: B:125:0x026a  */
    /* JADX WARN: Code duplicated, block: B:126:0x026d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0271  */
    /* JADX WARN: Code duplicated, block: B:129:0x0274  */
    /* JADX WARN: Code duplicated, block: B:132:0x0298  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:136:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:139:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:14:0x0064  */
    /* JADX WARN: Code duplicated, block: B:150:0x0301  */
    /* JADX WARN: Code duplicated, block: B:160:0x0326  */
    /* JADX WARN: Code duplicated, block: B:162:0x032a  */
    /* JADX WARN: Code duplicated, block: B:163:0x032d  */
    /* JADX WARN: Code duplicated, block: B:166:0x0343  */
    /* JADX WARN: Code duplicated, block: B:169:0x0351  */
    /* JADX WARN: Code duplicated, block: B:172:0x0358  */
    /* JADX WARN: Code duplicated, block: B:174:0x035b  */
    /* JADX WARN: Code duplicated, block: B:179:0x0378  */
    /* JADX WARN: Code duplicated, block: B:180:0x037a  */
    /* JADX WARN: Code duplicated, block: B:182:0x037e  */
    /* JADX WARN: Code duplicated, block: B:185:0x038c  */
    /* JADX WARN: Code duplicated, block: B:188:0x0393  */
    /* JADX WARN: Code duplicated, block: B:190:0x039b  */
    /* JADX WARN: Code duplicated, block: B:195:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:196:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:199:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:200:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:204:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:206:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:210:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:217:0x0412  */
    /* JADX WARN: Code duplicated, block: B:218:0x041e  */
    /* JADX WARN: Code duplicated, block: B:220:0x042b  */
    /* JADX WARN: Code duplicated, block: B:221:0x0432  */
    /* JADX WARN: Code duplicated, block: B:224:0x0442  */
    /* JADX WARN: Code duplicated, block: B:225:0x0447  */
    /* JADX WARN: Code duplicated, block: B:227:0x0452  */
    /* JADX WARN: Code duplicated, block: B:228:0x0459  */
    /* JADX WARN: Code duplicated, block: B:232:0x0480  */
    /* JADX WARN: Code duplicated, block: B:234:0x048a  */
    /* JADX WARN: Code duplicated, block: B:236:0x0498 A[LOOP:1: B:235:0x0496->B:236:0x0498, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:239:0x04a5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [androidx.compose.ui.text.style.a] */
    /* JADX WARN: Type inference failed for: r31v2 */
    public c(String str, B b10, List list, List list2, j jVar, T.b bVar) throws Throwable {
        Locale locale;
        int i3;
        Throwable th;
        boolean z10;
        boolean z11;
        boolean z12;
        long j;
        long j2;
        ?? r31;
        Object vVar;
        ?? arrayList;
        String str2;
        float textSize;
        B b11;
        List list3;
        T.b bVar2;
        boolean z13;
        CharSequence charSequence;
        Spannable spannableString;
        v vVar2;
        n nVar;
        r rVar;
        boolean z14;
        androidx.compose.ui.text.style.g gVar;
        float fA;
        int length;
        int i10;
        boolean z15;
        boolean z16;
        int i11;
        o oVar;
        C0849e c0849e;
        Object[] spans;
        int length2;
        int i12;
        long j3;
        int i13;
        long j9;
        long jB;
        float fC;
        long jB2;
        float fC2;
        p pVar;
        CharSequence charSequence2;
        int length3;
        int size;
        int i14;
        C0849e c0849e2;
        this.f12375a = str;
        this.f12376b = b10;
        this.c = list;
        this.f12377d = list2;
        this.f12378e = jVar;
        this.f12379f = bVar;
        d dVar = new d(bVar.b());
        this.f12380g = dVar;
        r rVar2 = b10.c;
        v vVar3 = b10.f12170a;
        n nVar2 = b10.f12171b;
        Ac.e eVar = g.f12391a;
        Ac.e eVar2 = g.f12391a;
        Q0 q0B = (Q0) eVar2.f161b;
        if (q0B == null) {
            if (p268w0.i.c()) {
                q0B = eVar2.B();
                eVar2.f161b = q0B;
            } else {
                q0B = h.f12392a;
            }
        }
        this.k = ((Boolean) q0B.getValue()).booleanValue();
        int i15 = nVar2.f12363b;
        S.b bVar3 = vVar3.k;
        if (i15 == 4) {
            i3 = 2;
        } else if (i15 == 5) {
            i3 = 3;
        } else if (i15 == 1) {
            i3 = 0;
        } else if (i15 == 2) {
            i3 = 1;
        } else {
            if (i15 != 3 && i15 != Integer.MIN_VALUE) {
                throw new IllegalStateException("Invalid TextDirection.");
            }
            int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((bVar3 == null || (locale = (Locale) bVar3.a().f4607a.f234b) == null) ? Locale.getDefault() : locale);
            if (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) {
                i3 = 2;
            } else {
                i3 = 3;
            }
        }
        this.f12383l = i3;
        p051dc.p pVar2 = new p051dc.p() { // from class: androidx.compose.ui.text.platform.AndroidParagraphIntrinsics$resolveTypeface$1
            {
                super(4);
            }

            @Override // p051dc.p
            public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return m360invokeDPcqOEQ((k) obj, (s) obj2, ((androidx.compose.ui.text.font.p) obj3).f12263a, ((q) obj4).f12264a);
            }

            /* JADX INFO: renamed from: invoke-DPcqOEQ, reason: not valid java name */
            public final Typeface m360invokeDPcqOEQ(k kVar, s sVar, int i16, int i17) {
                D dB = ((l) this.this$0.f12378e).b(kVar, sVar, i16, i17);
                if (dB instanceof C) {
                    Object obj = ((C) dB).f12246a;
                    kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type android.graphics.Typeface");
                    return (Typeface) obj;
                }
                com.ugreen.unisdk.h6magic.jl.operate.c cVar = new com.ugreen.unisdk.h6magic.jl.operate.c(dB, this.this$0.j);
                this.this$0.j = cVar;
                Object obj2 = cVar.f29911d;
                kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type android.graphics.Typeface");
                return (Typeface) obj2;
            }
        };
        androidx.compose.ui.text.style.p pVar3 = nVar2.f12369i;
        pVar3 = pVar3 == null ? androidx.compose.ui.text.style.p.c : pVar3;
        dVar.setFlags(pVar3.f12425b ? dVar.getFlags() | 128 : dVar.getFlags() & GifError.ERR_UNKNOWN_CHIP);
        int i16 = pVar3.f12424a;
        if (i16 == 1) {
            dVar.setFlags(dVar.getFlags() | 64);
            dVar.setHinting(0);
        } else if (i16 == 2) {
            dVar.getFlags();
            dVar.setHinting(1);
        } else if (i16 == 3) {
            dVar.getFlags();
            dVar.setHinting(0);
        } else {
            dVar.getFlags();
        }
        boolean zIsEmpty = list.isEmpty();
        long j10 = vVar3.f12444b;
        s sVar = vVar3.c;
        androidx.compose.ui.text.font.p pVar4 = vVar3.f12445d;
        String str3 = vVar3.f12448g;
        S.b bVar4 = vVar3.k;
        androidx.compose.ui.text.style.m mVar = vVar3.f12443a;
        androidx.compose.ui.text.style.n nVar3 = vVar3.j;
        long j11 = vVar3.f12449h;
        long jB3 = T.m.b(j10);
        long j12 = j11;
        if (T.n.a(jB3, 4294967296L)) {
            dVar.setTextSize(bVar.O(j10));
        } else if (T.n.a(jB3, 8589934592L)) {
            dVar.setTextSize(T.m.c(j10) * dVar.getTextSize());
        }
        k kVar = vVar3.f12447f;
        if (kVar != null || pVar4 != null || sVar != null) {
            sVar = sVar == null ? s.c : sVar;
            androidx.compose.ui.text.font.p pVar5 = new androidx.compose.ui.text.font.p(pVar4 != null ? pVar4.f12263a : 0);
            q qVar = vVar3.f12446e;
            dVar.setTypeface((Typeface) pVar2.invoke(kVar, sVar, pVar5, new q(qVar != null ? qVar.f12264a : 1)));
        }
        if (bVar4 != null && !bVar4.equals(S.c.f4610a.r())) {
            androidx.compose.ui.text.platform.extensions.a.f12389a.b(dVar, bVar4);
        }
        if (str3 != null && !str3.equals("")) {
            dVar.setFontFeatureSettings(str3);
        }
        if (nVar3 != null && !nVar3.equals(androidx.compose.ui.text.style.n.c)) {
            dVar.setTextScaleX(dVar.getTextScaleX() * nVar3.f12419a);
            dVar.setTextSkewX(dVar.getTextSkewX() + nVar3.f12420b);
        }
        long jB4 = mVar.b();
        long j13 = C0737u.f11263f;
        if (jB4 != j13) {
            u uVar = dVar.f12384a;
            uVar.p(jB4);
            uVar.t(null);
        }
        dVar.a(mVar.d(), F.f.c, mVar.a());
        dVar.c(vVar3.f12453n);
        dVar.d(vVar3.f12452m);
        dVar.b(vVar3.f12455p);
        boolean zA = T.n.a(T.m.b(j12), 4294967296L);
        float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (zA && T.m.c(j12) != CropImageView.DEFAULT_ASPECT_RATIO) {
            float textScaleX = dVar.getTextScaleX() * dVar.getTextSize();
            j12 = j12;
            float fO = bVar.O(j12);
            if (textScaleX != CropImageView.DEFAULT_ASPECT_RATIO) {
                dVar.setLetterSpacing(fO / textScaleX);
            }
            f10 = 0.0f;
        } else if (T.n.a(T.m.b(j12), 8589934592L)) {
            dVar.setLetterSpacing(T.m.c(j12));
        }
        long j14 = vVar3.f12451l;
        androidx.compose.ui.text.style.a aVar = vVar3.f12450i;
        if (!zIsEmpty) {
            th = null;
            if (T.n.a(T.m.b(j12), 4294967296L) && T.m.c(j12) != f10) {
                z10 = true;
            }
            if (!C0737u.c(j14, j13) || C0737u.c(j14, C0737u.f11262e)) {
                z11 = false;
            } else {
                z11 = true;
            }
            z12 = aVar == null && Float.compare(aVar.f12402a, f10) != 0;
            if (!z10 || z11 || z12) {
                if (z10) {
                    j = j12;
                } else {
                    j = T.m.c;
                }
                if (z11) {
                    j2 = j14;
                } else {
                    j2 = j13;
                }
                if (z12) {
                    r31 = aVar;
                } else {
                    r31 = th;
                }
                vVar = new v(0L, 0L, (s) null, (androidx.compose.ui.text.font.p) null, (q) null, (k) null, (String) null, j, (androidx.compose.ui.text.style.a) r31, (androidx.compose.ui.text.style.n) null, (S.b) null, j2, (androidx.compose.ui.text.style.i) null, (V) null, 63103);
            } else {
                vVar = th;
            }
            if (vVar != null) {
                size = list.size() + 1;
                arrayList = new ArrayList(size);
                for (i14 = 0; i14 < size; i14++) {
                    if (i14 == 0) {
                        c0849e2 = new C0849e(vVar, 0, this.f12375a.length());
                    } else {
                        c0849e2 = (C0849e) this.c.get(i14 - 1);
                    }
                    arrayList.add(c0849e2);
                }
            } else {
                arrayList = list;
            }
            str2 = this.f12375a;
            textSize = this.f12380g.getTextSize();
            b11 = this.f12376b;
            list3 = this.f12377d;
            bVar2 = this.f12379f;
            z13 = this.k;
            a aVar2 = b.f12374a;
            if (z13 || !p268w0.i.c()) {
                charSequence = str2;
            } else {
                p268w0.i iVarA = p268w0.i.a();
                if (str2 == null) {
                    length3 = 0;
                } else {
                    iVarA.getClass();
                    length3 = str2.length();
                }
                CharSequence charSequenceF = iVarA.f(0, length3, str2);
                kotlin.jvm.internal.h.d(charSequenceF);
                charSequence = charSequenceF;
            }
            if (arrayList.isEmpty() || !list3.isEmpty() || !kotlin.jvm.internal.h.b(b11.f12171b.f12364d, o.c) || !G2.a.B(b11.f12171b.c)) {
                charSequence2 = charSequence;
                if (charSequence instanceof Spannable) {
                    spannableString = (Spannable) charSequence;
                } else {
                    spannableString = new SpannableString(charSequence);
                }
                vVar2 = b11.f12170a;
                nVar = b11.f12171b;
                if (kotlin.jvm.internal.h.b(vVar2.f12452m, androidx.compose.ui.text.style.i.c)) {
                    spannableString.setSpan(b.f12374a, 0, str2.length(), 33);
                }
                rVar = b11.c;
                if (rVar != null || (pVar = rVar.f12400b) == null) {
                    z14 = false;
                } else {
                    z14 = pVar.f12373a;
                }
                if (z14 || nVar.f12366f != null) {
                    gVar = nVar.f12366f;
                    gVar = gVar == null ? androidx.compose.ui.text.style.g.c : gVar;
                    fA = androidx.compose.ui.text.platform.extensions.b.a(nVar.c, textSize, bVar2);
                    if (Float.isNaN(fA)) {
                        if (spannableString.length() == 0 && kotlin.text.q.O0(spannableString) != '\n') {
                            length = spannableString.length();
                        } else {
                            length = spannableString.length() + 1;
                        }
                        int i17 = length;
                        i10 = gVar.f12412b;
                        if ((i10 & 1) > 0) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if ((i10 & 16) > 0) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        i11 = 0;
                        spannableString.setSpan(new Q.h(fA, i17, z15, z16, gVar.f12411a), 0, spannableString.length(), 33);
                    }
                    oVar = nVar.f12364d;
                    if (oVar != null) {
                        j3 = oVar.f12422b;
                        i13 = i11;
                        j9 = oVar.f12421a;
                        if ((!T.m.a(j9, G2.a.w(i13)) && T.m.a(j3, G2.a.w(i13))) || G2.a.B(j9) || G2.a.B(j3)) {
                            i11 = 0;
                        } else {
                            jB = T.m.b(j9);
                            if (T.n.a(jB, 4294967296L)) {
                                fC = bVar2.O(j9);
                            } else if (T.n.a(jB, 8589934592L)) {
                                fC = T.m.c(j9) * textSize;
                            } else {
                                fC = CropImageView.DEFAULT_ASPECT_RATIO;
                            }
                            jB2 = T.m.b(j3);
                            if (T.n.a(jB2, 4294967296L)) {
                                fC2 = bVar2.O(j3);
                            } else if (T.n.a(jB2, 8589934592L)) {
                                fC2 = T.m.c(j3) * textSize;
                            } else {
                                fC2 = CropImageView.DEFAULT_ASPECT_RATIO;
                            }
                            i11 = 0;
                            spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                        }
                    }
                    androidx.compose.ui.text.platform.extensions.b.d(spannableString, b11, arrayList, bVar2, pVar2);
                    charSequence2 = spannableString;
                    if (list3.size() > 0) {
                        c0849e = (C0849e) list3.get(i11);
                        if (c0849e.f12234a == null) {
                            throw new ClassCastException();
                        }
                        spans = spannableString.getSpans(c0849e.f12235b, c0849e.c, p268w0.u.class);
                        length2 = spans.length;
                        for (i12 = i11; i12 < length2; i12++) {
                            spannableString.removeSpan((p268w0.u) spans[i12]);
                        }
                        throw th;
                    }
                } else {
                    float fA2 = androidx.compose.ui.text.platform.extensions.b.a(nVar.c, textSize, bVar2);
                    if (!Float.isNaN(fA2)) {
                        spannableString.setSpan(new Q.g(fA2), 0, spannableString.length(), 33);
                    }
                }
                i11 = 0;
                oVar = nVar.f12364d;
                if (oVar != null) {
                    j3 = oVar.f12422b;
                    i13 = i11;
                    j9 = oVar.f12421a;
                    if (!T.m.a(j9, G2.a.w(i13))) {
                        jB = T.m.b(j9);
                        if (T.n.a(jB, 4294967296L)) {
                            fC = bVar2.O(j9);
                        } else if (T.n.a(jB, 8589934592L)) {
                            fC = T.m.c(j9) * textSize;
                        } else {
                            fC = CropImageView.DEFAULT_ASPECT_RATIO;
                        }
                        jB2 = T.m.b(j3);
                        if (T.n.a(jB2, 4294967296L)) {
                            fC2 = bVar2.O(j3);
                        } else if (T.n.a(jB2, 8589934592L)) {
                            fC2 = T.m.c(j3) * textSize;
                        } else {
                            fC2 = CropImageView.DEFAULT_ASPECT_RATIO;
                        }
                        i11 = 0;
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                    } else {
                        jB = T.m.b(j9);
                        if (T.n.a(jB, 4294967296L)) {
                            fC = bVar2.O(j9);
                        } else if (T.n.a(jB, 8589934592L)) {
                            fC = T.m.c(j9) * textSize;
                        } else {
                            fC = CropImageView.DEFAULT_ASPECT_RATIO;
                        }
                        jB2 = T.m.b(j3);
                        if (T.n.a(jB2, 4294967296L)) {
                            fC2 = bVar2.O(j3);
                        } else if (T.n.a(jB2, 8589934592L)) {
                            fC2 = T.m.c(j3) * textSize;
                        } else {
                            fC2 = CropImageView.DEFAULT_ASPECT_RATIO;
                        }
                        i11 = 0;
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                    }
                }
                androidx.compose.ui.text.platform.extensions.b.d(spannableString, b11, arrayList, bVar2, pVar2);
                charSequence2 = spannableString;
                if (list3.size() > 0) {
                    c0849e = (C0849e) list3.get(i11);
                    if (c0849e.f12234a == null) {
                        throw new ClassCastException();
                    }
                    spans = spannableString.getSpans(c0849e.f12235b, c0849e.c, p268w0.u.class);
                    length2 = spans.length;
                    while (i12 < length2) {
                        spannableString.removeSpan((p268w0.u) spans[i12]);
                    }
                    throw th;
                }
            }
            charSequence2 = charSequence;
            this.f12381h = charSequence2;
            this.f12382i = new androidx.compose.ui.text.android.i(charSequence2, this.f12380g, this.f12383l);
        }
        th = null;
        z10 = false;
        if (C0737u.c(j14, j13)) {
            z11 = false;
        } else {
            z11 = false;
        }
        if (aVar == null) {
        }
        if (z10) {
            if (z10) {
                j = j12;
            } else {
                j = T.m.c;
            }
            if (z11) {
                j2 = j14;
            } else {
                j2 = j13;
            }
            if (z12) {
                r31 = aVar;
            } else {
                r31 = th;
            }
            vVar = new v(0L, 0L, (s) null, (androidx.compose.ui.text.font.p) null, (q) null, (k) null, (String) null, j, (androidx.compose.ui.text.style.a) r31, (androidx.compose.ui.text.style.n) null, (S.b) null, j2, (androidx.compose.ui.text.style.i) null, (V) null, 63103);
        } else {
            if (z10) {
                j = j12;
            } else {
                j = T.m.c;
            }
            if (z11) {
                j2 = j14;
            } else {
                j2 = j13;
            }
            if (z12) {
                r31 = aVar;
            } else {
                r31 = th;
            }
            vVar = new v(0L, 0L, (s) null, (androidx.compose.ui.text.font.p) null, (q) null, (k) null, (String) null, j, (androidx.compose.ui.text.style.a) r31, (androidx.compose.ui.text.style.n) null, (S.b) null, j2, (androidx.compose.ui.text.style.i) null, (V) null, 63103);
        }
        if (vVar != null) {
            size = list.size() + 1;
            arrayList = new ArrayList(size);
            while (i14 < size) {
                if (i14 == 0) {
                    c0849e2 = new C0849e(vVar, 0, this.f12375a.length());
                } else {
                    c0849e2 = (C0849e) this.c.get(i14 - 1);
                }
                arrayList.add(c0849e2);
            }
        } else {
            arrayList = list;
        }
        str2 = this.f12375a;
        textSize = this.f12380g.getTextSize();
        b11 = this.f12376b;
        list3 = this.f12377d;
        bVar2 = this.f12379f;
        z13 = this.k;
        a aVar3 = b.f12374a;
        if (z13) {
            charSequence = str2;
        } else {
            charSequence = str2;
        }
        if (arrayList.isEmpty()) {
            charSequence2 = charSequence;
            if (charSequence instanceof Spannable) {
                spannableString = (Spannable) charSequence;
            } else {
                spannableString = new SpannableString(charSequence);
            }
            vVar2 = b11.f12170a;
            nVar = b11.f12171b;
            if (kotlin.jvm.internal.h.b(vVar2.f12452m, androidx.compose.ui.text.style.i.c)) {
                spannableString.setSpan(b.f12374a, 0, str2.length(), 33);
            }
            rVar = b11.c;
            if (rVar != null) {
                z14 = false;
            } else {
                z14 = false;
            }
            if (z14) {
                gVar = nVar.f12366f;
                if (gVar == null) {
                }
                fA = androidx.compose.ui.text.platform.extensions.b.a(nVar.c, textSize, bVar2);
                if (Float.isNaN(fA)) {
                    i11 = 0;
                } else {
                    if (spannableString.length() == 0) {
                        length = spannableString.length() + 1;
                    } else {
                        length = spannableString.length();
                    }
                    int i18 = length;
                    i10 = gVar.f12412b;
                    if ((i10 & 1) > 0) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if ((i10 & 16) > 0) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    i11 = 0;
                    spannableString.setSpan(new Q.h(fA, i18, z15, z16, gVar.f12411a), 0, spannableString.length(), 33);
                }
            } else {
                gVar = nVar.f12366f;
                if (gVar == null) {
                }
                fA = androidx.compose.ui.text.platform.extensions.b.a(nVar.c, textSize, bVar2);
                if (Float.isNaN(fA)) {
                    if (spannableString.length() == 0) {
                        length = spannableString.length() + 1;
                    } else {
                        length = spannableString.length();
                    }
                    int i19 = length;
                    i10 = gVar.f12412b;
                    if ((i10 & 1) > 0) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if ((i10 & 16) > 0) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    i11 = 0;
                    spannableString.setSpan(new Q.h(fA, i19, z15, z16, gVar.f12411a), 0, spannableString.length(), 33);
                } else {
                    i11 = 0;
                }
            }
            oVar = nVar.f12364d;
            if (oVar != null) {
                j3 = oVar.f12422b;
                i13 = i11;
                j9 = oVar.f12421a;
                if (!T.m.a(j9, G2.a.w(i13))) {
                    jB = T.m.b(j9);
                    if (T.n.a(jB, 4294967296L)) {
                        fC = bVar2.O(j9);
                    } else if (T.n.a(jB, 8589934592L)) {
                        fC = T.m.c(j9) * textSize;
                    } else {
                        fC = CropImageView.DEFAULT_ASPECT_RATIO;
                    }
                    jB2 = T.m.b(j3);
                    if (T.n.a(jB2, 4294967296L)) {
                        fC2 = bVar2.O(j3);
                    } else if (T.n.a(jB2, 8589934592L)) {
                        fC2 = T.m.c(j3) * textSize;
                    } else {
                        fC2 = CropImageView.DEFAULT_ASPECT_RATIO;
                    }
                    i11 = 0;
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                } else {
                    jB = T.m.b(j9);
                    if (T.n.a(jB, 4294967296L)) {
                        fC = bVar2.O(j9);
                    } else if (T.n.a(jB, 8589934592L)) {
                        fC = T.m.c(j9) * textSize;
                    } else {
                        fC = CropImageView.DEFAULT_ASPECT_RATIO;
                    }
                    jB2 = T.m.b(j3);
                    if (T.n.a(jB2, 4294967296L)) {
                        fC2 = bVar2.O(j3);
                    } else if (T.n.a(jB2, 8589934592L)) {
                        fC2 = T.m.c(j3) * textSize;
                    } else {
                        fC2 = CropImageView.DEFAULT_ASPECT_RATIO;
                    }
                    i11 = 0;
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                }
            }
            androidx.compose.ui.text.platform.extensions.b.d(spannableString, b11, arrayList, bVar2, pVar2);
            charSequence2 = spannableString;
            if (list3.size() > 0) {
                c0849e = (C0849e) list3.get(i11);
                if (c0849e.f12234a == null) {
                    throw new ClassCastException();
                }
                spans = spannableString.getSpans(c0849e.f12235b, c0849e.c, p268w0.u.class);
                length2 = spans.length;
                while (i12 < length2) {
                    spannableString.removeSpan((p268w0.u) spans[i12]);
                }
                throw th;
            }
        } else {
            charSequence2 = charSequence;
            if (charSequence instanceof Spannable) {
                spannableString = (Spannable) charSequence;
            } else {
                spannableString = new SpannableString(charSequence);
            }
            vVar2 = b11.f12170a;
            nVar = b11.f12171b;
            if (kotlin.jvm.internal.h.b(vVar2.f12452m, androidx.compose.ui.text.style.i.c)) {
                spannableString.setSpan(b.f12374a, 0, str2.length(), 33);
            }
            rVar = b11.c;
            if (rVar != null) {
                z14 = false;
            } else {
                z14 = false;
            }
            if (z14) {
                gVar = nVar.f12366f;
                if (gVar == null) {
                }
                fA = androidx.compose.ui.text.platform.extensions.b.a(nVar.c, textSize, bVar2);
                if (Float.isNaN(fA)) {
                    if (spannableString.length() == 0) {
                        length = spannableString.length() + 1;
                    } else {
                        length = spannableString.length();
                    }
                    int i110 = length;
                    i10 = gVar.f12412b;
                    if ((i10 & 1) > 0) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if ((i10 & 16) > 0) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    i11 = 0;
                    spannableString.setSpan(new Q.h(fA, i110, z15, z16, gVar.f12411a), 0, spannableString.length(), 33);
                } else {
                    i11 = 0;
                }
            } else {
                gVar = nVar.f12366f;
                if (gVar == null) {
                }
                fA = androidx.compose.ui.text.platform.extensions.b.a(nVar.c, textSize, bVar2);
                if (Float.isNaN(fA)) {
                    if (spannableString.length() == 0) {
                        length = spannableString.length() + 1;
                    } else {
                        length = spannableString.length();
                    }
                    int i111 = length;
                    i10 = gVar.f12412b;
                    if ((i10 & 1) > 0) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if ((i10 & 16) > 0) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    i11 = 0;
                    spannableString.setSpan(new Q.h(fA, i111, z15, z16, gVar.f12411a), 0, spannableString.length(), 33);
                } else {
                    i11 = 0;
                }
            }
            oVar = nVar.f12364d;
            if (oVar != null) {
                j3 = oVar.f12422b;
                i13 = i11;
                j9 = oVar.f12421a;
                if (!T.m.a(j9, G2.a.w(i13))) {
                    jB = T.m.b(j9);
                    if (T.n.a(jB, 4294967296L)) {
                        fC = bVar2.O(j9);
                    } else if (T.n.a(jB, 8589934592L)) {
                        fC = T.m.c(j9) * textSize;
                    } else {
                        fC = CropImageView.DEFAULT_ASPECT_RATIO;
                    }
                    jB2 = T.m.b(j3);
                    if (T.n.a(jB2, 4294967296L)) {
                        fC2 = bVar2.O(j3);
                    } else if (T.n.a(jB2, 8589934592L)) {
                        fC2 = T.m.c(j3) * textSize;
                    } else {
                        fC2 = CropImageView.DEFAULT_ASPECT_RATIO;
                    }
                    i11 = 0;
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                } else {
                    jB = T.m.b(j9);
                    if (T.n.a(jB, 4294967296L)) {
                        fC = bVar2.O(j9);
                    } else if (T.n.a(jB, 8589934592L)) {
                        fC = T.m.c(j9) * textSize;
                    } else {
                        fC = CropImageView.DEFAULT_ASPECT_RATIO;
                    }
                    jB2 = T.m.b(j3);
                    if (T.n.a(jB2, 4294967296L)) {
                        fC2 = bVar2.O(j3);
                    } else if (T.n.a(jB2, 8589934592L)) {
                        fC2 = T.m.c(j3) * textSize;
                    } else {
                        fC2 = CropImageView.DEFAULT_ASPECT_RATIO;
                    }
                    i11 = 0;
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                }
            }
            androidx.compose.ui.text.platform.extensions.b.d(spannableString, b11, arrayList, bVar2, pVar2);
            charSequence2 = spannableString;
            if (list3.size() > 0) {
                c0849e = (C0849e) list3.get(i11);
                if (c0849e.f12234a == null) {
                    throw new ClassCastException();
                }
                spans = spannableString.getSpans(c0849e.f12235b, c0849e.c, p268w0.u.class);
                length2 = spans.length;
                while (i12 < length2) {
                    spannableString.removeSpan((p268w0.u) spans[i12]);
                }
                throw th;
            }
        }
        charSequence2 = charSequence;
        this.f12381h = charSequence2;
        this.f12382i = new androidx.compose.ui.text.android.i(charSequence2, this.f12380g, this.f12383l);
    }

    @Override // androidx.compose.ui.text.m
    public final boolean a() {
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = this.j;
        if (cVar != null ? cVar.s() : false) {
            return true;
        }
        if (!this.k) {
            r rVar = this.f12376b.c;
            Ac.e eVar = g.f12391a;
            Ac.e eVar2 = g.f12391a;
            Q0 q0B = (Q0) eVar2.f161b;
            if (q0B == null) {
                if (p268w0.i.c()) {
                    q0B = eVar2.B();
                    eVar2.f161b = q0B;
                } else {
                    q0B = h.f12392a;
                }
            }
            if (((Boolean) q0B.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.text.m
    public final float b() {
        return this.f12382i.b();
    }

    @Override // androidx.compose.ui.text.m
    public final float c() {
        androidx.compose.ui.text.android.i iVar = this.f12382i;
        if (!Float.isNaN(iVar.f12190e)) {
            return iVar.f12190e;
        }
        CharSequence charSequence = iVar.f12187a;
        TextPaint textPaint = iVar.f12188b;
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        lineInstance.setText(new androidx.compose.ui.text.android.d(charSequence, charSequence.length()));
        PriorityQueue<Pair> priorityQueue = new PriorityQueue(10, new A4.f(7));
        int i3 = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new Pair(Integer.valueOf(i3), Integer.valueOf(next)));
            } else {
                Pair pair = (Pair) priorityQueue.peek();
                if (pair != null && ((Number) pair.getSecond()).intValue() - ((Number) pair.getFirst()).intValue() < next - i3) {
                    priorityQueue.poll();
                    priorityQueue.add(new Pair(Integer.valueOf(i3), Integer.valueOf(next)));
                }
            }
            i3 = next;
        }
        float fMax = CropImageView.DEFAULT_ASPECT_RATIO;
        for (Pair pair2 : priorityQueue) {
            fMax = Math.max(fMax, Layout.getDesiredWidth(charSequence, ((Number) pair2.component1()).intValue(), ((Number) pair2.component2()).intValue(), textPaint));
        }
        iVar.f12190e = fMax;
        return fMax;
    }
}
