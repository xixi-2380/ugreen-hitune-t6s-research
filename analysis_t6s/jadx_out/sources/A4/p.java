package A4;

import C4.AbstractC0166a;
import C4.G;
import android.content.Context;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Base64;
import android.util.SparseArray;
import android.widget.FrameLayout;
import androidx.appcompat.widget.d1;
import com.facebook.react.uimanager.ViewProps;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.common.collect.ImmutableMap;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class p extends FrameLayout implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f113b;
    public List c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f116f;

    public p(Context context) {
        super(context, null);
        this.c = Collections.EMPTY_LIST;
        this.f114d = d.f62g;
        this.f115e = 0.0533f;
        this.f116f = 0.08f;
        c cVar = new c(context, 0);
        this.f112a = cVar;
        n nVar = new n(context, null);
        this.f113b = nVar;
        nVar.setBackgroundColor(0);
        addView(cVar);
        addView(nVar);
    }

    @Override // A4.k
    public final void a(List list, d dVar, float f10, float f11) {
        this.f114d = dVar;
        this.f115e = f10;
        this.f116f = f11;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            p182o4.b bVar = (p182o4.b) list.get(i3);
            if (bVar.f36251d != null) {
                arrayList.add(bVar);
            } else {
                arrayList2.add(bVar);
            }
        }
        if (!this.c.isEmpty() || !arrayList2.isEmpty()) {
            this.c = arrayList2;
            c();
        }
        this.f112a.a(arrayList, dVar, f10, f11);
        invalidate();
    }

    public final String b(float f10, int i3) {
        float fU = J.c.U(i3, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom(), f10);
        if (fU == -3.4028235E38f) {
            return "unset";
        }
        Object[] objArr = {Float.valueOf(fU / getContext().getResources().getDisplayMetrics().density)};
        int i10 = G.f575a;
        return String.format(Locale.US, "%.2fpx", objArr);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x022e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0248  */
    /* JADX WARN: Code duplicated, block: B:106:0x0251  */
    /* JADX WARN: Code duplicated, block: B:107:0x0262  */
    /* JADX WARN: Code duplicated, block: B:109:0x027e A[LOOP:2: B:108:0x027c->B:109:0x027e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x02a1 A[LOOP:3: B:111:0x029b->B:113:0x02a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:118:0x0303  */
    /* JADX WARN: Code duplicated, block: B:121:0x0313  */
    /* JADX WARN: Code duplicated, block: B:123:0x0319  */
    /* JADX WARN: Code duplicated, block: B:124:0x0331  */
    /* JADX WARN: Code duplicated, block: B:126:0x0337  */
    /* JADX WARN: Code duplicated, block: B:127:0x034d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0353  */
    /* JADX WARN: Code duplicated, block: B:130:0x0356  */
    /* JADX WARN: Code duplicated, block: B:132:0x035a  */
    /* JADX WARN: Code duplicated, block: B:134:0x0363  */
    /* JADX WARN: Code duplicated, block: B:135:0x0369  */
    /* JADX WARN: Code duplicated, block: B:137:0x0383  */
    /* JADX WARN: Code duplicated, block: B:139:0x0387  */
    /* JADX WARN: Code duplicated, block: B:140:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:142:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:144:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:145:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:146:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:148:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:150:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:152:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:155:0x03da  */
    /* JADX WARN: Code duplicated, block: B:156:0x03de  */
    /* JADX WARN: Code duplicated, block: B:157:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:158:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:160:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:162:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:164:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:167:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:168:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:169:0x0401  */
    /* JADX WARN: Code duplicated, block: B:170:0x0405  */
    /* JADX WARN: Code duplicated, block: B:172:0x0409  */
    /* JADX WARN: Code duplicated, block: B:173:0x040d  */
    /* JADX WARN: Code duplicated, block: B:175:0x0411  */
    /* JADX WARN: Code duplicated, block: B:177:0x0422  */
    /* JADX WARN: Code duplicated, block: B:180:0x0426  */
    /* JADX WARN: Code duplicated, block: B:181:0x042c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0434  */
    /* JADX WARN: Code duplicated, block: B:185:0x0437 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:186:0x0439  */
    /* JADX WARN: Code duplicated, block: B:188:0x043c  */
    /* JADX WARN: Code duplicated, block: B:189:0x0440  */
    /* JADX WARN: Code duplicated, block: B:190:0x0446  */
    /* JADX WARN: Code duplicated, block: B:191:0x044c  */
    /* JADX WARN: Code duplicated, block: B:192:0x0452  */
    /* JADX WARN: Code duplicated, block: B:195:0x0460  */
    /* JADX WARN: Code duplicated, block: B:196:0x0463  */
    /* JADX WARN: Code duplicated, block: B:199:0x0476  */
    /* JADX WARN: Code duplicated, block: B:211:0x048e  */
    /* JADX WARN: Code duplicated, block: B:241:0x0503  */
    /* JADX WARN: Code duplicated, block: B:243:0x0513  */
    /* JADX WARN: Code duplicated, block: B:246:0x0528  */
    /* JADX WARN: Code duplicated, block: B:252:0x0559  */
    /* JADX WARN: Code duplicated, block: B:255:0x0585 A[LOOP:6: B:253:0x057f->B:255:0x0585, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:259:0x05a0 A[LOOP:7: B:257:0x059a->B:259:0x05a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:265:0x05de  */
    /* JADX WARN: Code duplicated, block: B:267:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:271:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:275:0x061a  */
    /* JADX WARN: Code duplicated, block: B:277:0x061d  */
    /* JADX WARN: Code duplicated, block: B:281:0x0624  */
    /* JADX WARN: Code duplicated, block: B:284:0x063f  */
    /* JADX WARN: Code duplicated, block: B:287:0x065a  */
    /* JADX WARN: Code duplicated, block: B:289:0x0665  */
    /* JADX WARN: Code duplicated, block: B:291:0x0668  */
    /* JADX WARN: Code duplicated, block: B:292:0x066b  */
    /* JADX WARN: Code duplicated, block: B:293:0x066e  */
    /* JADX WARN: Code duplicated, block: B:295:0x068c  */
    /* JADX WARN: Code duplicated, block: B:313:0x0535 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0176  */
    /* JADX WARN: Code duplicated, block: B:57:0x0189  */
    /* JADX WARN: Code duplicated, block: B:60:0x0196  */
    /* JADX WARN: Code duplicated, block: B:61:0x019b  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:68:0x01af  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:73:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:74:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0209  */
    /* JADX WARN: Instruction removed from duplicated block: B:113:0x02a1, please report this as an issue */
    public final void c() {
        String strConcat;
        String str;
        String str2;
        int i3;
        float f10;
        String str3;
        Layout.Alignment alignment;
        String str4;
        int i10;
        int i11;
        Object obj;
        int i12;
        String str5;
        int i13;
        String str6;
        String str7;
        String str8;
        Object obj2;
        String str9;
        CharSequence charSequence;
        float f11;
        String str10;
        int i14;
        String str11;
        Spanned spanned;
        HashSet hashSet;
        BackgroundColorSpan[] backgroundColorSpanArr;
        int length;
        int i15;
        HashMap map;
        Iterator it;
        SparseArray sparseArray;
        Object[] spans;
        int length2;
        int i16;
        String str12;
        String str13;
        StringBuilder sb2;
        int i17;
        int i18;
        A3.a aVar;
        Iterator it2;
        Iterator it3;
        Object obj3;
        boolean z10;
        boolean z11;
        int i19;
        p243t4.d dVar;
        int i20;
        int i21;
        StringBuilder sb3;
        int i22;
        String str14;
        String strC;
        int i23;
        int style;
        String family;
        AbsoluteSizeSpan absoluteSizeSpan;
        float size;
        String str15;
        int spanStart;
        int spanEnd;
        h hVar;
        h hVar2;
        String str16;
        float f12;
        String str17;
        Layout.Alignment alignment2;
        int i24;
        String str18;
        String str19;
        String str20;
        boolean z12;
        p pVar = this;
        StringBuilder sb4 = new StringBuilder();
        String strS = G2.a.S(pVar.f114d.f63a);
        int i25 = 0;
        String strB = pVar.b(pVar.f115e, 0);
        float f13 = 1.2f;
        Float fValueOf = Float.valueOf(1.2f);
        d dVar2 = pVar.f114d;
        int i26 = dVar2.f65d;
        int i27 = dVar2.f66e;
        int i28 = 2;
        int i29 = 1;
        if (i26 == 1) {
            Object[] objArr = {G2.a.S(i27)};
            int i30 = G.f575a;
            strConcat = String.format(Locale.US, "1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", objArr);
        } else if (i26 == 2) {
            String strS2 = G2.a.S(i27);
            int i31 = G.f575a;
            Locale locale = Locale.US;
            strConcat = "0.1em 0.12em 0.15em ".concat(strS2);
        } else if (i26 == 3) {
            String strS3 = G2.a.S(i27);
            int i32 = G.f575a;
            Locale locale2 = Locale.US;
            strConcat = "0.06em 0.08em 0.15em ".concat(strS3);
        } else if (i26 != 4) {
            strConcat = "unset";
        } else {
            String strS4 = G2.a.S(i27);
            int i33 = G.f575a;
            Locale locale3 = Locale.US;
            strConcat = "-0.05em -0.05em 0.15em ".concat(strS4);
        }
        Object[] objArr2 = {strS, strB, fValueOf, strConcat};
        int i34 = G.f575a;
        sb4.append(String.format(Locale.US, "<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", objArr2));
        HashMap map2 = new HashMap();
        String strK = G2.a.k("default_bg");
        String strS5 = G2.a.S(pVar.f114d.f64b);
        String str21 = "background-color:";
        StringBuilder sb5 = new StringBuilder("background-color:");
        sb5.append(strS5);
        String str22 = ";";
        sb5.append(";");
        map2.put(strK, sb5.toString());
        int i35 = 0;
        while (i35 < pVar.c.size()) {
            p182o4.b bVar = (p182o4.b) pVar.c.get(i35);
            float f14 = bVar.f36255h;
            int i36 = bVar.f36254g;
            int i37 = bVar.f36261p;
            float f15 = f14 != -3.4028235E38f ? f14 * 100.0f : 50.0f;
            float f16 = f13;
            int i38 = bVar.f36256i;
            int i39 = -100;
            int i40 = i38 != i29 ? i38 != i28 ? i25 : -100 : -50;
            float f17 = bVar.f36252e;
            if (f17 != -3.4028235E38f) {
                if (bVar.f36253f != i29) {
                    str = String.format(Locale.US, "%.2f%%", Float.valueOf(f17 * 100.0f));
                    if (i37 == i29) {
                        i39 = -(i36 != i29 ? i36 != 2 ? 0 : -100 : -50);
                    } else {
                        i39 = i36 != i29 ? i36 != 2 ? 0 : -100 : -50;
                    }
                } else {
                    if (f17 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                        str2 = String.format(Locale.US, "%.2fem", Float.valueOf(f17 * f16));
                        i3 = 0;
                    } else {
                        str2 = String.format(Locale.US, "%.2fem", Float.valueOf(((-f17) - 1.0f) * f16));
                        i3 = i29;
                    }
                    i39 = 0;
                }
                f10 = bVar.j;
                if (f10 != -3.4028235E38f) {
                    str3 = String.format(Locale.US, "%.2f%%", Float.valueOf(f10 * 100.0f));
                } else {
                    str3 = "fit-content";
                }
                String str23 = str3;
                alignment = bVar.f36250b;
                str4 = ViewProps.END;
                if (alignment == null) {
                    i12 = i29;
                    obj = "center";
                    i11 = 2;
                } else {
                    i10 = o.f111a[alignment.ordinal()];
                    if (i10 != i29) {
                        i11 = 2;
                        if (i10 != 2) {
                            obj = "center";
                        } else {
                            obj = ViewProps.END;
                        }
                    } else {
                        i11 = 2;
                        obj = "start";
                    }
                    i12 = 1;
                }
                if (i37 != i12) {
                    str5 = "vertical-rl";
                } else if (i37 != i11) {
                    str5 = "horizontal-tb";
                } else {
                    str5 = "vertical-lr";
                }
                String str24 = str5;
                String strB2 = pVar.b(bVar.f36260o, bVar.f36259n);
                if (bVar.f36257l) {
                    i13 = bVar.f36258m;
                } else {
                    i13 = pVar.f114d.c;
                }
                String strS6 = G2.a.S(i13);
                str6 = ViewProps.RIGHT;
                str7 = ViewProps.TOP;
                int i41 = i35;
                if (i37 != 1) {
                    if (i3 != 0) {
                        str6 = ViewProps.LEFT;
                    }
                    str8 = str6;
                    obj2 = ViewProps.TOP;
                } else if (i37 != 2) {
                    if (i3 != 0) {
                        str7 = ViewProps.BOTTOM;
                    }
                    str8 = str7;
                    obj2 = ViewProps.LEFT;
                } else {
                    if (i3 == 0) {
                        str6 = ViewProps.LEFT;
                    }
                    str8 = str6;
                    obj2 = ViewProps.TOP;
                }
                if (i37 != 2 || i37 == 1) {
                    str9 = "height";
                    int i42 = i39;
                    i39 = i40;
                    i40 = i42;
                } else {
                    str9 = "width";
                }
                String str25 = str9;
                charSequence = bVar.f36249a;
                f11 = pVar.getContext().getResources().getDisplayMetrics().density;
                Pattern pattern = i.f77a;
                str10 = "";
                if (charSequence == null) {
                    i14 = i40;
                    str11 = "start";
                    aVar = new A3.a(1, "", ImmutableMap.of());
                } else {
                    i14 = i40;
                    str11 = "start";
                    if (charSequence instanceof Spanned) {
                        str10 = "";
                        spanned = (Spanned) charSequence;
                        hashSet = new HashSet();
                        backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                        length = backgroundColorSpanArr.length;
                        i15 = 0;
                        while (i15 < length) {
                            hashSet.add(Integer.valueOf(backgroundColorSpanArr[i15].getBackgroundColor()));
                            i15++;
                            backgroundColorSpanArr = backgroundColorSpanArr;
                        }
                        map = new HashMap();
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Integer) it.next()).intValue();
                            Iterator it4 = it;
                            StringBuilder sb6 = new StringBuilder(14);
                            sb6.append("bg_");
                            sb6.append(iIntValue);
                            String strK2 = G2.a.k(sb6.toString());
                            String strS7 = G2.a.S(iIntValue);
                            int i43 = G.f575a;
                            Locale locale4 = Locale.US;
                            map.put(strK2, str21 + strS7 + str22);
                            it = it4;
                        }
                        sparseArray = new SparseArray();
                        spans = spanned.getSpans(0, spanned.length(), Object.class);
                        length2 = spans.length;
                        i16 = 0;
                        while (i16 < length2) {
                            int i44 = length2;
                            obj3 = spans[i16];
                            String str26 = str21;
                            z10 = obj3 instanceof StrikethroughSpan;
                            String string = null;
                            if (z10) {
                                z11 = z10;
                                strC = "<span style='text-decoration:line-through;'>";
                            } else {
                                z11 = z10;
                                if (obj3 instanceof ForegroundColorSpan) {
                                    String strS8 = G2.a.S(((ForegroundColorSpan) obj3).getForegroundColor());
                                    int i45 = G.f575a;
                                    Locale locale5 = Locale.US;
                                    strC = androidx.compose.foundation.text.o.C("<span style='color:", strS8, ";'>");
                                } else {
                                    spans = spans;
                                    if (obj3 instanceof BackgroundColorSpan) {
                                        int backgroundColor = ((BackgroundColorSpan) obj3).getBackgroundColor();
                                        int i46 = G.f575a;
                                        Locale locale6 = Locale.US;
                                        i19 = i16;
                                        strC = d1.m(backgroundColor, "<span class='bg_", "'>");
                                    } else {
                                        i19 = i16;
                                        if (obj3 instanceof p243t4.a) {
                                            strC = "<span style='text-combine-upright:all;'>";
                                        } else if (obj3 instanceof AbsoluteSizeSpan) {
                                            absoluteSizeSpan = (AbsoluteSizeSpan) obj3;
                                            if (absoluteSizeSpan.getDip()) {
                                                size = absoluteSizeSpan.getSize();
                                            } else {
                                                size = absoluteSizeSpan.getSize() / f11;
                                            }
                                            Object[] objArr3 = {Float.valueOf(size)};
                                            int i47 = G.f575a;
                                            strC = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr3);
                                        } else if (obj3 instanceof RelativeSizeSpan) {
                                            Object[] objArr4 = {Float.valueOf(((RelativeSizeSpan) obj3).getSizeChange() * 100.0f)};
                                            int i48 = G.f575a;
                                            strC = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr4);
                                        } else if (obj3 instanceof TypefaceSpan) {
                                            family = ((TypefaceSpan) obj3).getFamily();
                                            if (family != null) {
                                                int i49 = G.f575a;
                                                Locale locale7 = Locale.US;
                                                strC = androidx.compose.foundation.text.o.C("<span style='font-family:\"", family, "\";'>");
                                            } else {
                                                strC = null;
                                            }
                                        } else if (obj3 instanceof StyleSpan) {
                                            style = ((StyleSpan) obj3).getStyle();
                                            if (style != 1) {
                                                strC = "<b>";
                                            } else if (style != 2) {
                                                strC = "<i>";
                                            } else if (style != 3) {
                                                strC = null;
                                            } else {
                                                strC = "<b><i>";
                                            }
                                        } else if (obj3 instanceof p243t4.c) {
                                            i23 = ((p243t4.c) obj3).f37728b;
                                            if (i23 != -1) {
                                                strC = "<ruby style='ruby-position:unset;'>";
                                            } else if (i23 != 1) {
                                                strC = "<ruby style='ruby-position:over;'>";
                                            } else if (i23 != 2) {
                                                strC = null;
                                            } else {
                                                strC = "<ruby style='ruby-position:under;'>";
                                            }
                                        } else if (obj3 instanceof UnderlineSpan) {
                                            strC = "<u>";
                                        } else if (obj3 instanceof p243t4.d) {
                                            dVar = (p243t4.d) obj3;
                                            i20 = dVar.f37729a;
                                            i21 = dVar.f37730b;
                                            sb3 = new StringBuilder();
                                            if (i21 != 1) {
                                                i22 = 2;
                                                if (i21 == 2) {
                                                    sb3.append("open ");
                                                }
                                            } else {
                                                i22 = 2;
                                                sb3.append("filled ");
                                            }
                                            if (i20 != 0) {
                                                sb3.append("none");
                                            } else if (i20 != 1) {
                                                sb3.append("circle");
                                            } else if (i20 != i22) {
                                                sb3.append("dot");
                                            } else if (i20 != 3) {
                                                sb3.append("unset");
                                            } else {
                                                sb3.append("sesame");
                                            }
                                            String string2 = sb3.toString();
                                            if (dVar.c != 2) {
                                                str14 = "over right";
                                            } else {
                                                str14 = "under left";
                                            }
                                            Object[] objArr5 = {string2, str14};
                                            int i50 = G.f575a;
                                            strC = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr5);
                                        } else {
                                            strC = null;
                                        }
                                    }
                                }
                                if (z11 && !(obj3 instanceof ForegroundColorSpan) && !(obj3 instanceof BackgroundColorSpan) && !(obj3 instanceof p243t4.a) && !(obj3 instanceof AbsoluteSizeSpan) && !(obj3 instanceof RelativeSizeSpan) && !(obj3 instanceof p243t4.d)) {
                                    if (obj3 instanceof TypefaceSpan) {
                                        str15 = ((TypefaceSpan) obj3).getFamily() != null ? "</span>" : null;
                                    } else {
                                        if (obj3 instanceof StyleSpan) {
                                            int style2 = ((StyleSpan) obj3).getStyle();
                                            if (style2 == 1) {
                                                string = "</b>";
                                            } else if (style2 == 2) {
                                                string = "</i>";
                                            } else if (style2 == 3) {
                                                string = "</i></b>";
                                            }
                                        } else if (obj3 instanceof p243t4.c) {
                                            String strA = i.a(((p243t4.c) obj3).f37727a);
                                            StringBuilder sb7 = new StringBuilder(AbstractC1141j.b(16, strA));
                                            sb7.append("<rt>");
                                            sb7.append(strA);
                                            sb7.append("</rt></ruby>");
                                            string = sb7.toString();
                                        } else if (obj3 instanceof UnderlineSpan) {
                                            string = "</u>";
                                        }
                                        str15 = string;
                                    }
                                }
                                spanStart = spanned.getSpanStart(obj3);
                                spanEnd = spanned.getSpanEnd(obj3);
                                if (strC != null) {
                                    str15.getClass();
                                    g gVar = new g(spanStart, spanEnd, strC, str15);
                                    hVar = (h) sparseArray.get(spanStart);
                                    if (hVar == null) {
                                        hVar = new h();
                                        sparseArray.put(spanStart, hVar);
                                    }
                                    hVar.f75a.add(gVar);
                                    hVar2 = (h) sparseArray.get(spanEnd);
                                    if (hVar2 == null) {
                                        hVar2 = new h();
                                        sparseArray.put(spanEnd, hVar2);
                                    }
                                    hVar2.f76b.add(gVar);
                                }
                                i16 = i19 + 1;
                                length2 = i44;
                                str21 = str26;
                                spans = spans;
                                str4 = str4;
                            }
                            i19 = i16;
                            str15 = z11 ? "</span>" : "</span>";
                            spanStart = spanned.getSpanStart(obj3);
                            spanEnd = spanned.getSpanEnd(obj3);
                            if (strC != null) {
                                str15.getClass();
                                g gVar2 = new g(spanStart, spanEnd, strC, str15);
                                hVar = (h) sparseArray.get(spanStart);
                                if (hVar == null) {
                                    hVar = new h();
                                    sparseArray.put(spanStart, hVar);
                                }
                                hVar.f75a.add(gVar2);
                                hVar2 = (h) sparseArray.get(spanEnd);
                                if (hVar2 == null) {
                                    hVar2 = new h();
                                    sparseArray.put(spanEnd, hVar2);
                                }
                                hVar2.f76b.add(gVar2);
                            }
                            i16 = i19 + 1;
                            length2 = i44;
                            str21 = str26;
                            spans = spans;
                            str4 = str4;
                        }
                        str12 = str21;
                        str13 = str4;
                        sb2 = new StringBuilder(spanned.length());
                        i17 = 0;
                        i18 = 0;
                        while (i18 < sparseArray.size()) {
                            int iKeyAt = sparseArray.keyAt(i18);
                            sb2.append(i.a(spanned.subSequence(i17, iKeyAt)));
                            h hVar3 = (h) sparseArray.get(iKeyAt);
                            ArrayList arrayList = hVar3.f76b;
                            ArrayList arrayList2 = hVar3.f75a;
                            SparseArray sparseArray2 = sparseArray;
                            Collections.sort(arrayList, g.f71f);
                            it2 = hVar3.f76b.iterator();
                            while (it2.hasNext()) {
                                sb2.append(((g) it2.next()).f74d);
                            }
                            Collections.sort(arrayList2, g.f70e);
                            it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                sb2.append(((g) it3.next()).c);
                            }
                            i18++;
                            i17 = iKeyAt;
                            sparseArray = sparseArray2;
                        }
                        sb2.append(i.a(spanned.subSequence(i17, spanned.length())));
                        aVar = new A3.a(1, sb2.toString(), map);
                    } else {
                        aVar = new A3.a(1, i.a(charSequence), ImmutableMap.of());
                    }
                    str16 = (String) aVar.f49b;
                    for (String str27 : map2.keySet()) {
                        str20 = (String) map2.put(str27, (String) map2.get(str27));
                        if (str20 != null || str20.equals(map2.get(str27))) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        AbstractC0166a.i(z12);
                    }
                    Integer numValueOf = Integer.valueOf(i41);
                    Float fValueOf2 = Float.valueOf(f15);
                    Integer numValueOf2 = Integer.valueOf(i14);
                    Integer numValueOf3 = Integer.valueOf(i39);
                    f12 = bVar.f36262q;
                    if (f12 != CropImageView.DEFAULT_ASPECT_RATIO) {
                        if (i37 != 2 || i37 == 1) {
                            str19 = "skewY";
                        } else {
                            str19 = "skewX";
                        }
                        Object[] objArr6 = {str19, Float.valueOf(f12)};
                        int i51 = G.f575a;
                        str17 = String.format(Locale.US, "%s(%.2fdeg)", objArr6);
                    } else {
                        str17 = str10;
                    }
                    sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf, obj2, fValueOf2, str8, str2, str25, str23, obj, str24, strB2, strS6, numValueOf2, numValueOf3, str17));
                    sb4.append("<span class='default_bg'>");
                    alignment2 = bVar.c;
                    if (alignment2 != null) {
                        i24 = o.f111a[alignment2.ordinal()];
                        if (i24 != 1) {
                            i28 = 2;
                            if (i24 != 2) {
                                str18 = "center";
                            } else {
                                str18 = str13;
                            }
                        } else {
                            i28 = 2;
                            str18 = str11;
                        }
                        sb4.append("<span style='display:inline-block; text-align:" + str18 + ";'>");
                        sb4.append(str16);
                        sb4.append("</span>");
                    } else {
                        i28 = 2;
                        sb4.append(str16);
                    }
                    sb4.append("</span></div>");
                    i35 = i41 + 1;
                    f13 = f16;
                    str22 = str22;
                    str21 = str12;
                    i25 = 0;
                    i29 = 1;
                    pVar = this;
                }
                str12 = str21;
                str13 = ViewProps.END;
                str16 = (String) aVar.f49b;
                while (r3.hasNext()) {
                    str20 = (String) map2.put(str27, (String) map2.get(str27));
                    if (str20 != null) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    AbstractC0166a.i(z12);
                }
                Integer numValueOf4 = Integer.valueOf(i41);
                Float fValueOf3 = Float.valueOf(f15);
                Integer numValueOf5 = Integer.valueOf(i14);
                Integer numValueOf6 = Integer.valueOf(i39);
                f12 = bVar.f36262q;
                if (f12 != CropImageView.DEFAULT_ASPECT_RATIO) {
                    if (i37 != 2) {
                        str19 = "skewY";
                    } else {
                        str19 = "skewY";
                    }
                    Object[] objArr7 = {str19, Float.valueOf(f12)};
                    int i52 = G.f575a;
                    str17 = String.format(Locale.US, "%s(%.2fdeg)", objArr7);
                } else {
                    str17 = str10;
                }
                sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf4, obj2, fValueOf3, str8, str2, str25, str23, obj, str24, strB2, strS6, numValueOf5, numValueOf6, str17));
                sb4.append("<span class='default_bg'>");
                alignment2 = bVar.c;
                if (alignment2 != null) {
                    i24 = o.f111a[alignment2.ordinal()];
                    if (i24 != 1) {
                        i28 = 2;
                        if (i24 != 2) {
                            str18 = "center";
                        } else {
                            str18 = str13;
                        }
                    } else {
                        i28 = 2;
                        str18 = str11;
                    }
                    sb4.append("<span style='display:inline-block; text-align:" + str18 + ";'>");
                    sb4.append(str16);
                    sb4.append("</span>");
                } else {
                    i28 = 2;
                    sb4.append(str16);
                }
                sb4.append("</span></div>");
                i35 = i41 + 1;
                f13 = f16;
                str22 = str22;
                str21 = str12;
                i25 = 0;
                i29 = 1;
                pVar = this;
            } else {
                str = String.format(Locale.US, "%.2f%%", Float.valueOf((1.0f - pVar.f116f) * 100.0f));
            }
            str2 = str;
            i3 = 0;
            f10 = bVar.j;
            if (f10 != -3.4028235E38f) {
                str3 = String.format(Locale.US, "%.2f%%", Float.valueOf(f10 * 100.0f));
            } else {
                str3 = "fit-content";
            }
            String str28 = str3;
            alignment = bVar.f36250b;
            str4 = ViewProps.END;
            if (alignment == null) {
                i12 = i29;
                obj = "center";
                i11 = 2;
            } else {
                i10 = o.f111a[alignment.ordinal()];
                if (i10 != i29) {
                    i11 = 2;
                    if (i10 != 2) {
                        obj = "center";
                    } else {
                        obj = ViewProps.END;
                    }
                } else {
                    i11 = 2;
                    obj = "start";
                }
                i12 = 1;
            }
            if (i37 != i12) {
                str5 = "vertical-rl";
            } else if (i37 != i11) {
                str5 = "horizontal-tb";
            } else {
                str5 = "vertical-lr";
            }
            String str29 = str5;
            String strB3 = pVar.b(bVar.f36260o, bVar.f36259n);
            if (bVar.f36257l) {
                i13 = bVar.f36258m;
            } else {
                i13 = pVar.f114d.c;
            }
            String strS9 = G2.a.S(i13);
            str6 = ViewProps.RIGHT;
            str7 = ViewProps.TOP;
            int i410 = i35;
            if (i37 != 1) {
                if (i3 != 0) {
                    str6 = ViewProps.LEFT;
                }
                str8 = str6;
                obj2 = ViewProps.TOP;
            } else if (i37 != 2) {
                if (i3 != 0) {
                    str7 = ViewProps.BOTTOM;
                }
                str8 = str7;
                obj2 = ViewProps.LEFT;
            } else {
                if (i3 == 0) {
                    str6 = ViewProps.LEFT;
                }
                str8 = str6;
                obj2 = ViewProps.TOP;
            }
            if (i37 != 2) {
                str9 = "height";
                int i411 = i39;
                i39 = i40;
                i40 = i411;
            } else {
                str9 = "height";
                int i412 = i39;
                i39 = i40;
                i40 = i412;
            }
            String str210 = str9;
            charSequence = bVar.f36249a;
            f11 = pVar.getContext().getResources().getDisplayMetrics().density;
            Pattern pattern2 = i.f77a;
            str10 = "";
            if (charSequence == null) {
                i14 = i40;
                str11 = "start";
                aVar = new A3.a(1, "", ImmutableMap.of());
            } else {
                i14 = i40;
                str11 = "start";
                if (charSequence instanceof Spanned) {
                    aVar = new A3.a(1, i.a(charSequence), ImmutableMap.of());
                } else {
                    str10 = "";
                    spanned = (Spanned) charSequence;
                    hashSet = new HashSet();
                    backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                    length = backgroundColorSpanArr.length;
                    i15 = 0;
                    while (i15 < length) {
                        hashSet.add(Integer.valueOf(backgroundColorSpanArr[i15].getBackgroundColor()));
                        i15++;
                        backgroundColorSpanArr = backgroundColorSpanArr;
                    }
                    map = new HashMap();
                    it = hashSet.iterator();
                    while (it.hasNext()) {
                        int iIntValue2 = ((Integer) it.next()).intValue();
                        Iterator it5 = it;
                        StringBuilder sb8 = new StringBuilder(14);
                        sb8.append("bg_");
                        sb8.append(iIntValue2);
                        String strK3 = G2.a.k(sb8.toString());
                        String strS10 = G2.a.S(iIntValue2);
                        int i413 = G.f575a;
                        Locale locale8 = Locale.US;
                        map.put(strK3, str21 + strS10 + str22);
                        it = it5;
                    }
                    sparseArray = new SparseArray();
                    spans = spanned.getSpans(0, spanned.length(), Object.class);
                    length2 = spans.length;
                    i16 = 0;
                    while (i16 < length2) {
                        int i414 = length2;
                        obj3 = spans[i16];
                        String str211 = str21;
                        z10 = obj3 instanceof StrikethroughSpan;
                        String string3 = null;
                        if (z10) {
                            z11 = z10;
                            strC = "<span style='text-decoration:line-through;'>";
                        } else {
                            z11 = z10;
                            if (obj3 instanceof ForegroundColorSpan) {
                                String strS11 = G2.a.S(((ForegroundColorSpan) obj3).getForegroundColor());
                                int i415 = G.f575a;
                                Locale locale9 = Locale.US;
                                strC = androidx.compose.foundation.text.o.C("<span style='color:", strS11, ";'>");
                            } else {
                                spans = spans;
                                if (obj3 instanceof BackgroundColorSpan) {
                                    int backgroundColor2 = ((BackgroundColorSpan) obj3).getBackgroundColor();
                                    int i416 = G.f575a;
                                    Locale locale10 = Locale.US;
                                    i19 = i16;
                                    strC = d1.m(backgroundColor2, "<span class='bg_", "'>");
                                } else {
                                    i19 = i16;
                                    if (obj3 instanceof p243t4.a) {
                                        strC = "<span style='text-combine-upright:all;'>";
                                    } else if (obj3 instanceof AbsoluteSizeSpan) {
                                        absoluteSizeSpan = (AbsoluteSizeSpan) obj3;
                                        if (absoluteSizeSpan.getDip()) {
                                            size = absoluteSizeSpan.getSize();
                                        } else {
                                            size = absoluteSizeSpan.getSize() / f11;
                                        }
                                        Object[] objArr8 = {Float.valueOf(size)};
                                        int i417 = G.f575a;
                                        strC = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr8);
                                    } else if (obj3 instanceof RelativeSizeSpan) {
                                        Object[] objArr9 = {Float.valueOf(((RelativeSizeSpan) obj3).getSizeChange() * 100.0f)};
                                        int i418 = G.f575a;
                                        strC = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr9);
                                    } else if (obj3 instanceof TypefaceSpan) {
                                        family = ((TypefaceSpan) obj3).getFamily();
                                        if (family != null) {
                                            int i419 = G.f575a;
                                            Locale locale11 = Locale.US;
                                            strC = androidx.compose.foundation.text.o.C("<span style='font-family:\"", family, "\";'>");
                                        } else {
                                            strC = null;
                                        }
                                    } else if (obj3 instanceof StyleSpan) {
                                        style = ((StyleSpan) obj3).getStyle();
                                        if (style != 1) {
                                            strC = "<b>";
                                        } else if (style != 2) {
                                            strC = "<i>";
                                        } else if (style != 3) {
                                            strC = null;
                                        } else {
                                            strC = "<b><i>";
                                        }
                                    } else if (obj3 instanceof p243t4.c) {
                                        i23 = ((p243t4.c) obj3).f37728b;
                                        if (i23 != -1) {
                                            strC = "<ruby style='ruby-position:unset;'>";
                                        } else if (i23 != 1) {
                                            strC = "<ruby style='ruby-position:over;'>";
                                        } else if (i23 != 2) {
                                            strC = null;
                                        } else {
                                            strC = "<ruby style='ruby-position:under;'>";
                                        }
                                    } else if (obj3 instanceof UnderlineSpan) {
                                        strC = "<u>";
                                    } else if (obj3 instanceof p243t4.d) {
                                        dVar = (p243t4.d) obj3;
                                        i20 = dVar.f37729a;
                                        i21 = dVar.f37730b;
                                        sb3 = new StringBuilder();
                                        if (i21 != 1) {
                                            i22 = 2;
                                            if (i21 == 2) {
                                                sb3.append("open ");
                                            }
                                        } else {
                                            i22 = 2;
                                            sb3.append("filled ");
                                        }
                                        if (i20 != 0) {
                                            sb3.append("none");
                                        } else if (i20 != 1) {
                                            sb3.append("circle");
                                        } else if (i20 != i22) {
                                            sb3.append("dot");
                                        } else if (i20 != 3) {
                                            sb3.append("unset");
                                        } else {
                                            sb3.append("sesame");
                                        }
                                        String string4 = sb3.toString();
                                        if (dVar.c != 2) {
                                            str14 = "over right";
                                        } else {
                                            str14 = "under left";
                                        }
                                        Object[] objArr10 = {string4, str14};
                                        int i53 = G.f575a;
                                        strC = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr10);
                                    } else {
                                        strC = null;
                                    }
                                }
                            }
                            if (z11) {
                            }
                            spanStart = spanned.getSpanStart(obj3);
                            spanEnd = spanned.getSpanEnd(obj3);
                            if (strC != null) {
                                str15.getClass();
                                g gVar3 = new g(spanStart, spanEnd, strC, str15);
                                hVar = (h) sparseArray.get(spanStart);
                                if (hVar == null) {
                                    hVar = new h();
                                    sparseArray.put(spanStart, hVar);
                                }
                                hVar.f75a.add(gVar3);
                                hVar2 = (h) sparseArray.get(spanEnd);
                                if (hVar2 == null) {
                                    hVar2 = new h();
                                    sparseArray.put(spanEnd, hVar2);
                                }
                                hVar2.f76b.add(gVar3);
                            }
                            i16 = i19 + 1;
                            length2 = i414;
                            str21 = str211;
                            spans = spans;
                            str4 = str4;
                        }
                        i19 = i16;
                        if (z11) {
                        }
                        spanStart = spanned.getSpanStart(obj3);
                        spanEnd = spanned.getSpanEnd(obj3);
                        if (strC != null) {
                            str15.getClass();
                            g gVar4 = new g(spanStart, spanEnd, strC, str15);
                            hVar = (h) sparseArray.get(spanStart);
                            if (hVar == null) {
                                hVar = new h();
                                sparseArray.put(spanStart, hVar);
                            }
                            hVar.f75a.add(gVar4);
                            hVar2 = (h) sparseArray.get(spanEnd);
                            if (hVar2 == null) {
                                hVar2 = new h();
                                sparseArray.put(spanEnd, hVar2);
                            }
                            hVar2.f76b.add(gVar4);
                        }
                        i16 = i19 + 1;
                        length2 = i414;
                        str21 = str211;
                        spans = spans;
                        str4 = str4;
                    }
                    str12 = str21;
                    str13 = str4;
                    sb2 = new StringBuilder(spanned.length());
                    i17 = 0;
                    i18 = 0;
                    while (i18 < sparseArray.size()) {
                        int iKeyAt2 = sparseArray.keyAt(i18);
                        sb2.append(i.a(spanned.subSequence(i17, iKeyAt2)));
                        h hVar4 = (h) sparseArray.get(iKeyAt2);
                        ArrayList arrayList3 = hVar4.f76b;
                        ArrayList arrayList4 = hVar4.f75a;
                        SparseArray sparseArray3 = sparseArray;
                        Collections.sort(arrayList3, g.f71f);
                        it2 = hVar4.f76b.iterator();
                        while (it2.hasNext()) {
                            sb2.append(((g) it2.next()).f74d);
                        }
                        Collections.sort(arrayList4, g.f70e);
                        it3 = arrayList4.iterator();
                        while (it3.hasNext()) {
                            sb2.append(((g) it3.next()).c);
                        }
                        i18++;
                        i17 = iKeyAt2;
                        sparseArray = sparseArray3;
                    }
                    sb2.append(i.a(spanned.subSequence(i17, spanned.length())));
                    aVar = new A3.a(1, sb2.toString(), map);
                }
                str16 = (String) aVar.f49b;
                while (r3.hasNext()) {
                    str20 = (String) map2.put(str27, (String) map2.get(str27));
                    if (str20 != null) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    AbstractC0166a.i(z12);
                }
                Integer numValueOf7 = Integer.valueOf(i410);
                Float fValueOf4 = Float.valueOf(f15);
                Integer numValueOf8 = Integer.valueOf(i14);
                Integer numValueOf9 = Integer.valueOf(i39);
                f12 = bVar.f36262q;
                if (f12 != CropImageView.DEFAULT_ASPECT_RATIO) {
                    if (i37 != 2) {
                        str19 = "skewY";
                    } else {
                        str19 = "skewY";
                    }
                    Object[] objArr11 = {str19, Float.valueOf(f12)};
                    int i54 = G.f575a;
                    str17 = String.format(Locale.US, "%s(%.2fdeg)", objArr11);
                } else {
                    str17 = str10;
                }
                sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf7, obj2, fValueOf4, str8, str2, str210, str28, obj, str29, strB3, strS9, numValueOf8, numValueOf9, str17));
                sb4.append("<span class='default_bg'>");
                alignment2 = bVar.c;
                if (alignment2 != null) {
                    i24 = o.f111a[alignment2.ordinal()];
                    if (i24 != 1) {
                        i28 = 2;
                        if (i24 != 2) {
                            str18 = "center";
                        } else {
                            str18 = str13;
                        }
                    } else {
                        i28 = 2;
                        str18 = str11;
                    }
                    sb4.append("<span style='display:inline-block; text-align:" + str18 + ";'>");
                    sb4.append(str16);
                    sb4.append("</span>");
                } else {
                    i28 = 2;
                    sb4.append(str16);
                }
                sb4.append("</span></div>");
                i35 = i410 + 1;
                f13 = f16;
                str22 = str22;
                str21 = str12;
                i25 = 0;
                i29 = 1;
                pVar = this;
            }
            str12 = str21;
            str13 = ViewProps.END;
            str16 = (String) aVar.f49b;
            while (r3.hasNext()) {
                str20 = (String) map2.put(str27, (String) map2.get(str27));
                if (str20 != null) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                AbstractC0166a.i(z12);
            }
            Integer numValueOf10 = Integer.valueOf(i410);
            Float fValueOf5 = Float.valueOf(f15);
            Integer numValueOf11 = Integer.valueOf(i14);
            Integer numValueOf12 = Integer.valueOf(i39);
            f12 = bVar.f36262q;
            if (f12 != CropImageView.DEFAULT_ASPECT_RATIO) {
                if (i37 != 2) {
                    str19 = "skewY";
                } else {
                    str19 = "skewY";
                }
                Object[] objArr12 = {str19, Float.valueOf(f12)};
                int i55 = G.f575a;
                str17 = String.format(Locale.US, "%s(%.2fdeg)", objArr12);
            } else {
                str17 = str10;
            }
            sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf10, obj2, fValueOf5, str8, str2, str210, str28, obj, str29, strB3, strS9, numValueOf11, numValueOf12, str17));
            sb4.append("<span class='default_bg'>");
            alignment2 = bVar.c;
            if (alignment2 != null) {
                i24 = o.f111a[alignment2.ordinal()];
                if (i24 != 1) {
                    i28 = 2;
                    if (i24 != 2) {
                        str18 = "center";
                    } else {
                        str18 = str13;
                    }
                } else {
                    i28 = 2;
                    str18 = str11;
                }
                sb4.append("<span style='display:inline-block; text-align:" + str18 + ";'>");
                sb4.append(str16);
                sb4.append("</span>");
            } else {
                i28 = 2;
                sb4.append(str16);
            }
            sb4.append("</span></div>");
            i35 = i410 + 1;
            f13 = f16;
            str22 = str22;
            str21 = str12;
            i25 = 0;
            i29 = 1;
            pVar = this;
        }
        sb4.append("</div></body></html>");
        StringBuilder sb9 = new StringBuilder("<html><head><style>");
        for (String str30 : map2.keySet()) {
            sb9.append(str30);
            sb9.append("{");
            sb9.append((String) map2.get(str30));
            sb9.append("}");
        }
        sb9.append("</style></head>");
        sb4.insert(0, sb9.toString());
        this.f113b.loadData(Base64.encodeToString(sb4.toString().getBytes(com.google.common.base.h.c), 1), "text/html", HttpHeaders.Values.BASE64);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        super.onLayout(z10, i3, i10, i11, i12);
        if (!z10 || this.c.isEmpty()) {
            return;
        }
        c();
    }
}
