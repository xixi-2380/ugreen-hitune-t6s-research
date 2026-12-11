package p194p5;

import Ac.c;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.zxing.f;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class q extends m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f37104f = Pattern.compile("BEGIN:VCARD", 2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f37105g = Pattern.compile("\\d{4}-?\\d{2}-?\\d{2}");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f37106h = Pattern.compile("\r\n[ \t]");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Pattern f37107i = Pattern.compile("\\\\[nN]");
    public static final Pattern j = Pattern.compile("\\\\([,;\\\\])");
    public static final Pattern k = Pattern.compile("=");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f37108l = Pattern.compile(";");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f37109m = Pattern.compile("(?<!\\\\);+");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Pattern f37110n = Pattern.compile(",");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Pattern f37111o = Pattern.compile("[;,]");

    public static List g(String str, boolean z10, String str2, boolean z11) {
        ArrayList arrayListH = h(str, z10, str2, z11);
        if (arrayListH == null || arrayListH.isEmpty()) {
            return null;
        }
        return (List) arrayListH.get(0);
    }

    public static ArrayList h(String str, boolean z10, String str2, boolean z11) {
        int i3;
        int i10;
        ArrayList arrayList;
        String str3;
        String str4;
        char c;
        int iIndexOf;
        int i11;
        String strReplaceAll;
        char cCharAt;
        String str5 = str2;
        int length = str5.length();
        int i12 = 0;
        int i13 = 0;
        ArrayList arrayList2 = null;
        while (i13 < length) {
            int i14 = 2;
            Matcher matcher = Pattern.compile("(?:^|\n)" + ((Object) str) + "(?:;([^:]*))?:", 2).matcher(str5);
            if (i13 > 0) {
                i13--;
            }
            if (!matcher.find(i13)) {
                break;
            }
            int iEnd = matcher.end(i12);
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                String[] strArrSplit = f37108l.split(strGroup);
                int length2 = strArrSplit.length;
                int i15 = i12;
                i10 = i15;
                arrayList = null;
                str3 = null;
                str4 = null;
                while (i15 < length2) {
                    String str6 = strArrSplit[i15];
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    arrayList.add(str6);
                    int i16 = i12;
                    String[] strArrSplit2 = k.split(str6, i14);
                    if (strArrSplit2.length > 1) {
                        String str7 = strArrSplit2[i16];
                        String str8 = strArrSplit2[1];
                        if ("ENCODING".equalsIgnoreCase(str7) && "QUOTED-PRINTABLE".equalsIgnoreCase(str8)) {
                            i10 = 1;
                        } else if ("CHARSET".equalsIgnoreCase(str7)) {
                            str3 = str8;
                        } else if ("VALUE".equalsIgnoreCase(str7)) {
                            str4 = str8;
                        }
                    }
                    i15++;
                    i12 = i16;
                    i14 = 2;
                }
                i3 = i12;
            } else {
                i3 = i12;
                i10 = i3;
                arrayList = null;
                str3 = null;
                str4 = null;
            }
            int i17 = iEnd;
            while (true) {
                c = '\n';
                iIndexOf = str5.indexOf(10, i17);
                if (iIndexOf < 0) {
                    break;
                }
                if (iIndexOf < str5.length() - 1) {
                    int i18 = iIndexOf + 1;
                    if (str5.charAt(i18) == ' ' || str5.charAt(i18) == '\t') {
                        i17 = iIndexOf + 2;
                    }
                }
                if (i10 == 0 || ((iIndexOf < 1 || str5.charAt(iIndexOf - 1) != '=') && (iIndexOf < 2 || str5.charAt(iIndexOf - 2) != '='))) {
                    break;
                }
                i17 = iIndexOf + 1;
            }
            if (iIndexOf < 0) {
                i13 = length;
                i12 = i3;
            } else {
                if (iIndexOf <= iEnd) {
                    i12 = i3;
                } else {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                    }
                    if (iIndexOf >= 1 && str5.charAt(iIndexOf - 1) == '\r') {
                        iIndexOf--;
                    }
                    String strSubstring = str5.substring(iEnd, iIndexOf);
                    if (z10) {
                        strSubstring = strSubstring.trim();
                    }
                    Pattern pattern = f37109m;
                    if (i10 != 0) {
                        int length3 = strSubstring.length();
                        i11 = 1;
                        StringBuilder sb2 = new StringBuilder(length3);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        int i19 = i3;
                        while (i19 < length3) {
                            char cCharAt2 = strSubstring.charAt(i19);
                            if (cCharAt2 != c) {
                                if (cCharAt2 == '\r') {
                                    c = '\n';
                                } else {
                                    if (cCharAt2 != '=') {
                                        j(byteArrayOutputStream, str3, sb2);
                                        sb2.append(cCharAt2);
                                    } else if (i19 < length3 - 2 && (cCharAt = strSubstring.charAt(i19 + 1)) != '\r') {
                                        c = '\n';
                                        if (cCharAt != '\n') {
                                            i19 += 2;
                                            char cCharAt3 = strSubstring.charAt(i19);
                                            int iE = m.e(cCharAt);
                                            int iE2 = m.e(cCharAt3);
                                            if (iE >= 0 && iE2 >= 0) {
                                                byteArrayOutputStream.write((iE << 4) + iE2);
                                            }
                                        }
                                    }
                                    c = '\n';
                                }
                            }
                            i19++;
                        }
                        j(byteArrayOutputStream, str3, sb2);
                        strReplaceAll = sb2.toString();
                        if (z11) {
                            strReplaceAll = pattern.matcher(strReplaceAll).replaceAll(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE).trim();
                        }
                    } else {
                        i11 = 1;
                        if (z11) {
                            strSubstring = pattern.matcher(strSubstring).replaceAll(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE).trim();
                        }
                        strReplaceAll = j.matcher(f37107i.matcher(f37106h.matcher(strSubstring).replaceAll("")).replaceAll(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE)).replaceAll("$1");
                    }
                    if ("uri".equals(str4)) {
                        try {
                            strReplaceAll = URI.create(strReplaceAll).getSchemeSpecificPart();
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                    if (arrayList == null) {
                        ArrayList arrayList3 = new ArrayList(i11);
                        arrayList3.add(strReplaceAll);
                        arrayList2.add(arrayList3);
                        i12 = i3;
                    } else {
                        i12 = i3;
                        arrayList.add(i12, strReplaceAll);
                        arrayList2.add(arrayList);
                    }
                }
                i13 = iIndexOf + 1;
            }
            str5 = str2;
        }
        return arrayList2;
    }

    public static void i(String[] strArr, int i3, StringBuilder sb2) {
        String str = strArr[i3];
        if (str == null || str.isEmpty()) {
            return;
        }
        if (sb2.length() > 0) {
            sb2.append(' ');
        }
        sb2.append(strArr[i3]);
    }

    public static void j(ByteArrayOutputStream byteArrayOutputStream, String str, StringBuilder sb2) {
        String str2;
        if (byteArrayOutputStream.size() > 0) {
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (str == null) {
                str2 = new String(byteArray, StandardCharsets.UTF_8);
            } else {
                try {
                    str2 = new String(byteArray, str);
                } catch (UnsupportedEncodingException unused) {
                    str2 = new String(byteArray, StandardCharsets.UTF_8);
                }
            }
            byteArrayOutputStream.reset();
            sb2.append(str2);
        }
    }

    public static String k(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    public static String[] l(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) ((List) it.next()).get(0);
            if (str != null && !str.isEmpty()) {
                arrayList2.add(str);
            }
        }
        return (String[]) arrayList2.toArray(m.f37096e);
    }

    public static String[] m(ArrayList arrayList) {
        String strSubstring;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            String str = (String) list.get(0);
            if (str != null && !str.isEmpty()) {
                int i3 = 1;
                while (true) {
                    if (i3 >= list.size()) {
                        strSubstring = null;
                        break;
                    }
                    strSubstring = (String) list.get(i3);
                    int iIndexOf = strSubstring.indexOf(61);
                    if (iIndexOf < 0) {
                        break;
                    }
                    if ("TYPE".equalsIgnoreCase(strSubstring.substring(0, iIndexOf))) {
                        strSubstring = strSubstring.substring(iIndexOf + 1);
                        break;
                    }
                    i3++;
                }
                arrayList2.add(strSubstring);
            }
        }
        return (String[]) arrayList2.toArray(m.f37096e);
    }

    @Override // p194p5.m
    public final c d(f fVar) {
        CharSequence charSequence;
        int iIndexOf;
        String strA = m.a(fVar);
        Matcher matcher = f37104f.matcher(strA);
        if (!matcher.find() || matcher.start() != 0) {
            return null;
        }
        ArrayList<List> arrayListH = h("FN", true, strA, false);
        if (arrayListH == null && (arrayListH = h("N", true, strA, false)) != null) {
            for (List list : arrayListH) {
                String str = (String) list.get(0);
                String[] strArr = new String[5];
                int i3 = 0;
                int i10 = 0;
                while (i3 < 4 && (iIndexOf = str.indexOf(59, i10)) >= 0) {
                    strArr[i3] = str.substring(i10, iIndexOf);
                    i3++;
                    i10 = iIndexOf + 1;
                }
                strArr[i3] = str.substring(i10);
                StringBuilder sb2 = new StringBuilder(100);
                i(strArr, 3, sb2);
                i(strArr, 1, sb2);
                i(strArr, 2, sb2);
                i(strArr, 0, sb2);
                i(strArr, 4, sb2);
                list.set(0, sb2.toString().trim());
            }
        }
        List listG = g("NICKNAME", true, strA, false);
        String[] strArrSplit = listG == null ? null : f37110n.split((CharSequence) listG.get(0));
        ArrayList arrayListH2 = h("TEL", true, strA, false);
        ArrayList arrayListH3 = h("EMAIL", true, strA, false);
        List listG2 = g("NOTE", false, strA, false);
        ArrayList arrayListH4 = h("ADR", true, strA, true);
        List listG3 = g("ORG", true, strA, true);
        List listG4 = g("BDAY", true, strA, false);
        if (listG4 != null && (charSequence = (CharSequence) listG4.get(0)) != null && !f37105g.matcher(charSequence).matches()) {
            listG4 = null;
        }
        List listG5 = g("TITLE", true, strA, false);
        ArrayList arrayListH5 = h("URL", true, strA, false);
        List listG6 = g("IMPP", true, strA, false);
        List listG7 = g("GEO", true, strA, false);
        String[] strArrSplit2 = listG7 == null ? null : f37111o.split((CharSequence) listG7.get(0));
        return new d(l(arrayListH), strArrSplit, null, l(arrayListH2), m(arrayListH2), l(arrayListH3), m(arrayListH3), k(listG6), k(listG2), l(arrayListH4), m(arrayListH4), k(listG3), k(listG4), k(listG5), l(arrayListH5), (strArrSplit2 == null || strArrSplit2.length == 2) ? strArrSplit2 : null);
    }
}
