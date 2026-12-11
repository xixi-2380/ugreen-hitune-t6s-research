package p269w4;

import C4.G;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.util.Pair;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import p182o4.a;
import p243t4.c;
import p243t4.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f38102b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f38103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f38104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f38105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f38106g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f38107h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f38108i;
    public final e j;
    public final HashMap k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f38109l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f38110m;

    public e(String str, String str2, long j, long j2, g gVar, String[] strArr, String str3, String str4, e eVar) {
        this.f38101a = str;
        this.f38102b = str2;
        this.f38108i = str4;
        this.f38105f = gVar;
        this.f38106g = strArr;
        this.c = str2 != null;
        this.f38103d = j;
        this.f38104e = j2;
        str3.getClass();
        this.f38107h = str3;
        this.j = eVar;
        this.k = new HashMap();
        this.f38109l = new HashMap();
    }

    public static e a(String str) {
        return new e(null, str.replaceAll("\r\n", ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE).replaceAll(" *\n *", ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE).replaceAll(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public static SpannableStringBuilder e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            a aVar = new a();
            aVar.f36234a = new SpannableStringBuilder();
            treeMap.put(str, aVar);
        }
        CharSequence charSequence = ((a) treeMap.get(str)).f36234a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final e b(int i3) {
        ArrayList arrayList = this.f38110m;
        if (arrayList != null) {
            return (e) arrayList.get(i3);
        }
        throw new IndexOutOfBoundsException();
    }

    public final int c() {
        ArrayList arrayList = this.f38110m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void d(TreeSet treeSet, boolean z10) {
        String str = this.f38101a;
        boolean zEquals = "p".equals(str);
        boolean zEquals2 = "div".equals(str);
        if (z10 || zEquals || (zEquals2 && this.f38108i != null)) {
            long j = this.f38103d;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.f38104e;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.f38110m == null) {
            return;
        }
        for (int i3 = 0; i3 < this.f38110m.size(); i3++) {
            ((e) this.f38110m.get(i3)).d(treeSet, z10 || zEquals);
        }
    }

    public final boolean f(long j) {
        long j2 = this.f38103d;
        long j3 = this.f38104e;
        if (j2 == -9223372036854775807L && j3 == -9223372036854775807L) {
            return true;
        }
        if (j2 <= j && j3 == -9223372036854775807L) {
            return true;
        }
        if (j2 != -9223372036854775807L || j >= j3) {
            return j2 <= j && j < j3;
        }
        return true;
    }

    public final void g(long j, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.f38107h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (f(j) && "div".equals(this.f38101a) && (str2 = this.f38108i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i3 = 0; i3 < c(); i3++) {
            b(i3).g(j, str, arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb  */
    public final void h(long j, Map map, HashMap map2, String str, TreeMap treeMap) {
        int i3;
        e eVar;
        g gVarA;
        int i10;
        int i11;
        int i12;
        int i13;
        Map map3 = map;
        if (f(j)) {
            String str2 = this.f38107h;
            String str3 = "".equals(str2) ? str : str2;
            for (Map.Entry entry : this.f38109l.entrySet()) {
                String str4 = (String) entry.getKey();
                HashMap map4 = this.k;
                int iIntValue = map4.containsKey(str4) ? ((Integer) map4.get(str4)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    a aVar = (a) treeMap.get(str4);
                    aVar.getClass();
                    f fVar = (f) map2.get(str3);
                    fVar.getClass();
                    int i14 = fVar.j;
                    g gVarA2 = p195p6.a.A(this.f38105f, this.f38106g, map3);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) aVar.f36234a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        aVar.f36234a = spannableStringBuilder;
                    }
                    if (gVarA2 != null) {
                        int i15 = gVarA2.f38125h;
                        int i16 = 1;
                        if (((i15 == -1 && gVarA2.f38126i == -1) ? -1 : (i15 == 1 ? (char) 1 : (char) 0) | (gVarA2.f38126i == 1 ? (char) 2 : (char) 0)) != -1) {
                            int i17 = gVarA2.f38125h;
                            if (i17 != -1) {
                                if (i17 == i16) {
                                    i11 = i16;
                                } else {
                                    i11 = 0;
                                }
                                if (gVarA2.f38126i == i16) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                i13 = i11 | i12;
                            } else if (gVarA2.f38126i == -1) {
                                i13 = -1;
                                i16 = 1;
                            } else {
                                i16 = 1;
                                if (i17 == i16) {
                                    i11 = i16;
                                } else {
                                    i11 = 0;
                                }
                                if (gVarA2.f38126i == i16) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                i13 = i11 | i12;
                            }
                            StyleSpan styleSpan = new StyleSpan(i13);
                            i3 = 33;
                            spannableStringBuilder.setSpan(styleSpan, iIntValue, iIntValue2, 33);
                        } else {
                            i3 = 33;
                        }
                        if (gVarA2.f38123f == i16) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, i3);
                        }
                        if (gVarA2.f38124g == i16) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, i3);
                        }
                        if (gVarA2.c) {
                            if (!gVarA2.c) {
                                throw new IllegalStateException("Font color has not been defined.");
                            }
                            p058e3.a.e(spannableStringBuilder, new ForegroundColorSpan(gVarA2.f38120b), iIntValue, iIntValue2);
                        }
                        if (gVarA2.f38122e) {
                            if (!gVarA2.f38122e) {
                                throw new IllegalStateException("Background color has not been defined.");
                            }
                            p058e3.a.e(spannableStringBuilder, new BackgroundColorSpan(gVarA2.f38121d), iIntValue, iIntValue2);
                        }
                        if (gVarA2.f38119a != null) {
                            p058e3.a.e(spannableStringBuilder, new TypefaceSpan(gVarA2.f38119a), iIntValue, iIntValue2);
                        }
                        b bVar = gVarA2.f38133r;
                        if (bVar != null) {
                            int i18 = bVar.f38087a;
                            if (i18 == -1) {
                                i18 = (i14 == 2 || i14 == 1) ? 3 : 1;
                                i10 = 1;
                            } else {
                                i10 = bVar.f38088b;
                            }
                            int i19 = bVar.c;
                            if (i19 == -2) {
                                i19 = 1;
                            }
                            p058e3.a.e(spannableStringBuilder, new d(i18, i10, i19), iIntValue, iIntValue2);
                        }
                        int i20 = gVarA2.f38128m;
                        if (i20 == 2) {
                            e eVar2 = this.j;
                            while (true) {
                                if (eVar2 == null) {
                                    eVar2 = null;
                                    break;
                                }
                                g gVarA3 = p195p6.a.A(eVar2.f38105f, eVar2.f38106g, map3);
                                if (gVarA3 != null && gVarA3.f38128m == 1) {
                                    break;
                                } else {
                                    eVar2 = eVar2.j;
                                }
                            }
                            if (eVar2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(eVar2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        eVar = null;
                                        break;
                                    }
                                    e eVar3 = (e) arrayDeque.pop();
                                    g gVarA4 = p195p6.a.A(eVar3.f38105f, eVar3.f38106g, map3);
                                    if (gVarA4 != null && gVarA4.f38128m == 3) {
                                        eVar = eVar3;
                                        break;
                                    }
                                    for (int iC = eVar3.c() - 1; iC >= 0; iC--) {
                                        arrayDeque.push(eVar3.b(iC));
                                    }
                                }
                                if (eVar != null) {
                                    if (eVar.c() != 1 || eVar.b(0).f38102b == null) {
                                        Log.i("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                    } else {
                                        String str5 = eVar.b(0).f38102b;
                                        int i21 = G.f575a;
                                        g gVarA5 = p195p6.a.A(eVar.f38105f, eVar.f38106g, map3);
                                        int i22 = gVarA5 != null ? gVarA5.f38129n : -1;
                                        if (i22 == -1 && (gVarA = p195p6.a.A(eVar2.f38105f, eVar2.f38106g, map3)) != null) {
                                            i22 = gVarA.f38129n;
                                        }
                                        spannableStringBuilder.setSpan(new c(str5, i22), iIntValue, iIntValue2, 33);
                                    }
                                }
                            }
                        } else if (i20 == 3 || i20 == 4) {
                            spannableStringBuilder.setSpan(new a(), iIntValue, iIntValue2, 33);
                        }
                        if (gVarA2.f38132q == 1) {
                            p058e3.a.e(spannableStringBuilder, new p243t4.a(), iIntValue, iIntValue2);
                        }
                        int i23 = gVarA2.j;
                        if (i23 == 1) {
                            p058e3.a.e(spannableStringBuilder, new AbsoluteSizeSpan((int) gVarA2.k, true), iIntValue, iIntValue2);
                        } else if (i23 == 2) {
                            p058e3.a.e(spannableStringBuilder, new RelativeSizeSpan(gVarA2.k), iIntValue, iIntValue2);
                        } else if (i23 == 3) {
                            p058e3.a.e(spannableStringBuilder, new RelativeSizeSpan(gVarA2.k / 100.0f), iIntValue, iIntValue2);
                        }
                        if ("p".equals(this.f38101a)) {
                            float f10 = gVarA2.f38134s;
                            if (f10 != Float.MAX_VALUE) {
                                aVar.f36247q = (f10 * (-90.0f)) / 100.0f;
                            }
                            Layout.Alignment alignment = gVarA2.f38130o;
                            if (alignment != null) {
                                aVar.c = alignment;
                            }
                            Layout.Alignment alignment2 = gVarA2.f38131p;
                            if (alignment2 != null) {
                                aVar.f36236d = alignment2;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            int i24 = 0;
            while (i24 < c()) {
                b(i24).h(j, map3, map2, str3, treeMap);
                i24++;
                map3 = map;
            }
        }
    }

    public final void i(long j, boolean z10, String str, TreeMap treeMap) {
        HashMap map = this.k;
        map.clear();
        HashMap map2 = this.f38109l;
        map2.clear();
        String str2 = this.f38101a;
        if ("metadata".equals(str2)) {
            return;
        }
        String str3 = this.f38107h;
        String str4 = "".equals(str3) ? str : str3;
        if (this.c && z10) {
            SpannableStringBuilder spannableStringBuilderE = e(str4, treeMap);
            String str5 = this.f38102b;
            str5.getClass();
            spannableStringBuilderE.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str2) && z10) {
            e(str4, treeMap).append('\n');
            return;
        }
        if (f(j)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((a) entry.getValue()).f36234a;
                charSequence.getClass();
                map.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean zEquals = "p".equals(str2);
            for (int i3 = 0; i3 < c(); i3++) {
                b(i3).i(j, z10 || zEquals, str4, treeMap);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderE2 = e(str4, treeMap);
                int length = spannableStringBuilderE2.length() - 1;
                while (length >= 0 && spannableStringBuilderE2.charAt(length) == ' ') {
                    length--;
                }
                if (length >= 0 && spannableStringBuilderE2.charAt(length) != '\n') {
                    spannableStringBuilderE2.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((a) entry2.getValue()).f36234a;
                charSequence2.getClass();
                map2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}
