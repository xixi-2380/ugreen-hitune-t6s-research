package p290y4;

import C4.AbstractC0166a;
import C4.G;
import C4.w;
import D0.c;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p058e3.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f39347a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f39348b = Pattern.compile("(\\S+?):(\\S+)");
    public static final Map c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f39349d;

    static {
        HashMap map = new HashMap();
        c.u(255, 255, 255, map, "white");
        c.u(0, 255, 0, map, "lime");
        c.u(0, 255, 255, map, "cyan");
        c.u(255, 0, 0, map, "red");
        c.u(255, 255, 0, map, "yellow");
        c.u(255, 0, 255, map, "magenta");
        c.u(0, 0, 255, map, "blue");
        c.u(0, 0, 0, map, "black");
        c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        c.u(255, 255, 255, map2, "bg_white");
        c.u(0, 255, 0, map2, "bg_lime");
        c.u(0, 255, 255, map2, "bg_cyan");
        c.u(255, 0, 0, map2, "bg_red");
        c.u(255, 255, 0, map2, "bg_yellow");
        c.u(255, 0, 255, map2, "bg_magenta");
        c.u(0, 0, 255, map2, "bg_blue");
        c.u(0, 0, 0, map2, "bg_black");
        f39349d = Collections.unmodifiableMap(map2);
    }

    public static void a(String str, e eVar, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i3;
        int i10;
        int i11;
        int i12 = eVar.f39335b;
        int length = spannableStringBuilder.length();
        String str2 = eVar.f39334a;
        str2.getClass();
        int i13 = -1;
        switch (str2) {
            case "":
            case "v":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i12, length, 33);
                break;
            case "c":
                for (String str3 : eVar.f39336d) {
                    Map map = c;
                    if (map.containsKey(str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i12, length, 33);
                    } else {
                        Map map2 = f39349d;
                        if (map2.containsKey(str3)) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i12, length, 33);
                        }
                    }
                }
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i12, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i12, length, 33);
                break;
            case "ruby":
                int iC = c(list2, str, eVar);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                Collections.sort(arrayList, d.c);
                int i14 = eVar.f39335b;
                int i15 = 0;
                int length2 = 0;
                while (i15 < arrayList.size()) {
                    if (LinkFormat.RESOURCE_TYPE.equals(((d) arrayList.get(i15)).f39332a.f39334a)) {
                        d dVar = (d) arrayList.get(i15);
                        int iC2 = c(list2, str, dVar.f39332a);
                        if (iC2 == i13) {
                            iC2 = iC != i13 ? iC : 1;
                        }
                        int i16 = dVar.f39332a.f39335b - length2;
                        int i17 = dVar.f39333b - length2;
                        CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i16, i17);
                        spannableStringBuilder.delete(i16, i17);
                        spannableStringBuilder.setSpan(new p243t4.c(charSequenceSubSequence.toString(), iC2), i14, i16, 33);
                        length2 = charSequenceSubSequence.length() + length2;
                        i14 = i16;
                    }
                    i15++;
                    i13 = -1;
                }
                break;
            default:
                return;
        }
        ArrayList arrayListB = b(list2, str, eVar);
        for (int i18 = 0; i18 < arrayListB.size(); i18++) {
            b bVar = ((f) arrayListB.get(i18)).f39338b;
            int i19 = bVar.f39324l;
            if (i19 == -1 && bVar.f39325m == -1) {
                i3 = -1;
            } else {
                i3 = (bVar.f39325m == 1 ? (char) 2 : (char) 0) | (i19 == 1 ? (char) 1 : (char) 0);
            }
            if (i3 != -1) {
                int i20 = bVar.f39324l;
                if (i20 == -1 && bVar.f39325m == -1) {
                    i11 = -1;
                    i10 = 1;
                } else {
                    i10 = 1;
                    i11 = (i20 == 1 ? 1 : 0) | (bVar.f39325m == 1 ? 2 : 0);
                }
                a.e(spannableStringBuilder, new StyleSpan(i11), i12, length);
            } else {
                i10 = 1;
            }
            if (bVar.j == i10) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i12, length, 33);
            }
            if (bVar.k == i10) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i12, length, 33);
            }
            if (bVar.f39321g) {
                if (!bVar.f39321g) {
                    throw new IllegalStateException("Font color not defined");
                }
                a.e(spannableStringBuilder, new ForegroundColorSpan(bVar.f39320f), i12, length);
            }
            if (bVar.f39323i) {
                if (!bVar.f39323i) {
                    throw new IllegalStateException("Background color not defined.");
                }
                a.e(spannableStringBuilder, new BackgroundColorSpan(bVar.f39322h), i12, length);
            }
            if (bVar.f39319e != null) {
                a.e(spannableStringBuilder, new TypefaceSpan(bVar.f39319e), i12, length);
            }
            int i21 = bVar.f39326n;
            if (i21 == 1) {
                a.e(spannableStringBuilder, new AbsoluteSizeSpan((int) bVar.f39327o, true), i12, length);
            } else if (i21 == 2) {
                a.e(spannableStringBuilder, new RelativeSizeSpan(bVar.f39327o), i12, length);
            } else if (i21 == 3) {
                a.e(spannableStringBuilder, new RelativeSizeSpan(bVar.f39327o / 100.0f), i12, length);
            }
            if (bVar.f39329q) {
                spannableStringBuilder.setSpan(new p243t4.a(), i12, length, 33);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5, types: [int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public static ArrayList b(List list, String str, e eVar) {
        ?? r5;
        int size;
        boolean zIsEmpty;
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            b bVar = (b) list.get(i3);
            String str2 = eVar.f39334a;
            Set set = eVar.f39336d;
            String str3 = eVar.c;
            if (bVar.f39316a.isEmpty() && bVar.f39317b.isEmpty() && bVar.c.isEmpty() && bVar.f39318d.isEmpty()) {
                zIsEmpty = TextUtils.isEmpty(str2);
            } else {
                int iA = b.a(b.a(b.a(0, Pow2.MAX_POW2, bVar.f39316a, str), 2, bVar.f39317b, str2), 4, bVar.f39318d, str3);
                if (iA == -1 || !set.containsAll(bVar.c)) {
                    r5 = 0;
                } else {
                    size = iA + (bVar.c.size() * 4);
                }
            }
            if (r5 > 0) {
                r5 = size;
                r5 = zIsEmpty;
                arrayList.add(new f(r5, bVar));
            } else {
                r5 = size;
                r5 = zIsEmpty;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static int c(List list, String str, e eVar) {
        ArrayList arrayListB = b(list, str, eVar);
        for (int i3 = 0; i3 < arrayListB.size(); i3++) {
            int i10 = ((f) arrayListB.get(i3)).f39338b.f39328p;
            if (i10 != -1) {
                return i10;
            }
        }
        return -1;
    }

    public static c d(String str, Matcher matcher, w wVar, ArrayList arrayList) {
        g gVar = new g();
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            gVar.f39339a = j.b(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            gVar.f39340b = j.b(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            e(strGroup3, gVar);
            StringBuilder sb2 = new StringBuilder();
            String strG = wVar.g();
            while (!TextUtils.isEmpty(strG)) {
                if (sb2.length() > 0) {
                    sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                }
                sb2.append(strG.trim());
                strG = wVar.g();
            }
            gVar.c = f(str, sb2.toString(), arrayList);
            return new c(gVar.a().a(), gVar.f39339a, gVar.f39340b);
        } catch (NumberFormatException unused) {
            String strValueOf = String.valueOf(matcher.group());
            Log.w("WebvttCueParser", strValueOf.length() != 0 ? "Skipping cue with bad header: ".concat(strValueOf) : new String("Skipping cue with bad header: "));
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void e(String str, g gVar) {
        int i3;
        int i10;
        int i11;
        Matcher matcher = f39348b.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            try {
                if ("line".equals(strGroup)) {
                    g(strGroup2, gVar);
                } else {
                    if ("align".equals(strGroup)) {
                        switch (strGroup2) {
                            case "center":
                            case "middle":
                                i3 = 2;
                                break;
                            case "end":
                                i3 = 3;
                                break;
                            case "left":
                                i3 = 4;
                                break;
                            case "right":
                                i3 = 5;
                                break;
                            case "start":
                                i3 = 1;
                                break;
                            default:
                                Log.w("WebvttCueParser", strGroup2.length() != 0 ? "Invalid alignment value: ".concat(strGroup2) : new String("Invalid alignment value: "));
                                i3 = 2;
                                break;
                        }
                        gVar.f39341d = i3;
                    } else if ("position".equals(strGroup)) {
                        int iIndexOf = strGroup2.indexOf(44);
                        if (iIndexOf != -1) {
                            String strSubstring = strGroup2.substring(iIndexOf + 1);
                            strSubstring.getClass();
                            switch (strSubstring) {
                                case "line-left":
                                case "start":
                                    i10 = 0;
                                    break;
                                case "center":
                                case "middle":
                                    i10 = 1;
                                    break;
                                case "line-right":
                                case "end":
                                    i10 = 2;
                                    break;
                                default:
                                    Log.w("WebvttCueParser", strSubstring.length() != 0 ? "Invalid anchor value: ".concat(strSubstring) : new String("Invalid anchor value: "));
                                    i10 = Integer.MIN_VALUE;
                                    break;
                            }
                            gVar.f39346i = i10;
                            strGroup2 = strGroup2.substring(0, iIndexOf);
                        }
                        gVar.f39345h = j.a(strGroup2);
                    } else if (MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE.equals(strGroup)) {
                        gVar.j = j.a(strGroup2);
                    } else if ("vertical".equals(strGroup)) {
                        if (strGroup2.equals("lr")) {
                            i11 = 2;
                        } else if (strGroup2.equals("rl")) {
                            i11 = 1;
                        } else {
                            Log.w("WebvttCueParser", strGroup2.length() != 0 ? "Invalid 'vertical' value: ".concat(strGroup2) : new String("Invalid 'vertical' value: "));
                            i11 = Integer.MIN_VALUE;
                        }
                        gVar.k = i11;
                    } else {
                        StringBuilder sb2 = new StringBuilder(strGroup.length() + 21 + strGroup2.length());
                        sb2.append("Unknown cue setting ");
                        sb2.append(strGroup);
                        sb2.append(":");
                        sb2.append(strGroup2);
                        Log.w("WebvttCueParser", sb2.toString());
                    }
                }
            } catch (NumberFormatException unused) {
                String strValueOf = String.valueOf(matcher.group());
                Log.w("WebvttCueParser", strValueOf.length() != 0 ? "Skipping bad cue setting: ".concat(strValueOf) : new String("Skipping bad cue setting: "));
            }
        }
    }

    public static SpannedString f(String str, String str2, List list) {
        char c10;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (true) {
            String strTrim = "";
            if (i3 >= str2.length()) {
                while (!arrayDeque.isEmpty()) {
                    a(str, (e) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
                }
                a(str, new e("", 0, "", Collections.EMPTY_SET), Collections.EMPTY_LIST, spannableStringBuilder, list);
                return SpannedString.valueOf(spannableStringBuilder);
            }
            char cCharAt = str2.charAt(i3);
            if (cCharAt == '&') {
                i3++;
                int iIndexOf = str2.indexOf(59, i3);
                int iIndexOf2 = str2.indexOf(32, i3);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    String strSubstring = str2.substring(i3, iIndexOf);
                    strSubstring.getClass();
                    switch (strSubstring) {
                        case "gt":
                            spannableStringBuilder.append('>');
                            break;
                        case "lt":
                            spannableStringBuilder.append('<');
                            break;
                        case "amp":
                            spannableStringBuilder.append('&');
                            break;
                        case "nbsp":
                            spannableStringBuilder.append(' ');
                            break;
                        default:
                            StringBuilder sb2 = new StringBuilder(strSubstring.length() + 33);
                            sb2.append("ignoring unsupported entity: '&");
                            sb2.append(strSubstring);
                            sb2.append(";'");
                            Log.w("WebvttCueParser", sb2.toString());
                            break;
                    }
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i3 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i3++;
            } else {
                int length = i3 + 1;
                if (length < str2.length()) {
                    boolean z10 = str2.charAt(length) == '/';
                    int iIndexOf3 = str2.indexOf(62, length);
                    length = iIndexOf3 == -1 ? str2.length() : iIndexOf3 + 1;
                    int i10 = length - 2;
                    boolean z11 = str2.charAt(i10) == '/';
                    int i11 = i3 + (z10 ? 2 : 1);
                    if (!z11) {
                        i10 = length - 1;
                    }
                    String strSubstring2 = str2.substring(i11, i10);
                    if (!strSubstring2.trim().isEmpty()) {
                        String strTrim2 = strSubstring2.trim();
                        AbstractC0166a.e(!strTrim2.isEmpty());
                        int i12 = G.f575a;
                        String str3 = strTrim2.split("[ \\.]", 2)[0];
                        str3.getClass();
                        switch (str3) {
                            case "b":
                            case "c":
                            case "i":
                            case "u":
                            case "v":
                            case "rt":
                            case "lang":
                            case "ruby":
                                if (!z10) {
                                    if (!z11) {
                                        int length2 = spannableStringBuilder.length();
                                        String strTrim3 = strSubstring2.trim();
                                        AbstractC0166a.e(!strTrim3.isEmpty());
                                        int iIndexOf4 = strTrim3.indexOf(" ");
                                        if (iIndexOf4 == -1) {
                                            c10 = 0;
                                        } else {
                                            strTrim = strTrim3.substring(iIndexOf4).trim();
                                            c10 = 0;
                                            strTrim3 = strTrim3.substring(0, iIndexOf4);
                                        }
                                        String[] strArrSplit = strTrim3.split("\\.", -1);
                                        String str4 = strArrSplit[c10];
                                        HashSet hashSet = new HashSet();
                                        for (int i13 = 1; i13 < strArrSplit.length; i13++) {
                                            hashSet.add(strArrSplit[i13]);
                                        }
                                        arrayDeque.push(new e(str4, length2, strTrim, hashSet));
                                    }
                                    break;
                                } else {
                                    while (!arrayDeque.isEmpty()) {
                                        e eVar = (e) arrayDeque.pop();
                                        a(str, eVar, arrayList, spannableStringBuilder, list);
                                        if (arrayDeque.isEmpty()) {
                                            arrayList.clear();
                                        } else {
                                            arrayList.add(new d(eVar, spannableStringBuilder.length()));
                                        }
                                        if (eVar.f39334a.equals(str3)) {
                                            break;
                                        }
                                    }
                                    break;
                                }
                                break;
                        }
                    }
                }
                i3 = length;
            }
        }
    }

    public static void g(String str, g gVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            String strSubstring = str.substring(iIndexOf + 1);
            strSubstring.getClass();
            int i3 = 2;
            switch (strSubstring) {
                case "center":
                case "middle":
                    i3 = 1;
                    break;
                case "end":
                    break;
                case "start":
                    i3 = 0;
                    break;
                default:
                    Log.w("WebvttCueParser", strSubstring.length() != 0 ? "Invalid anchor value: ".concat(strSubstring) : new String("Invalid anchor value: "));
                    i3 = Integer.MIN_VALUE;
                    break;
            }
            gVar.f39344g = i3;
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            gVar.f39342e = j.a(str);
            gVar.f39343f = 0;
        } else {
            gVar.f39342e = Integer.parseInt(str);
            gVar.f39343f = 1;
        }
    }
}
