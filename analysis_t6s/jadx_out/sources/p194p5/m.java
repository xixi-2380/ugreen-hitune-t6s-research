package p194p5;

import Ac.c;
import com.google.zxing.f;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m[] f37093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f37094b = Pattern.compile("\\d+");
    public static final Pattern c = Pattern.compile("&");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f37095d = Pattern.compile("=");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f37096e = new String[0];

    static {
        int i3 = 2;
        int i10 = 0;
        f37093a = new m[]{new c(i3), new c(i10), new h(), new b(i10), new q(), new c(1), new b(9), new g(), new b(6), new b(7), new b(4), new b(5), new k(), new b(10), new b(8), new p(), new b(i3), new b(3), new b(1), new s()};
    }

    public static String a(f fVar) {
        String str = fVar.f22152a;
        return str.startsWith("\ufeff") ? str.substring(1) : str;
    }

    public static String[] b(String str, String str2, char c10, boolean z10) {
        int length = str2.length();
        int i3 = 0;
        ArrayList arrayList = null;
        while (i3 < length) {
            int iIndexOf = str2.indexOf(str, i3);
            if (iIndexOf < 0) {
                break;
            }
            int length2 = str.length() + iIndexOf;
            boolean z11 = true;
            ArrayList arrayList2 = arrayList;
            int length3 = length2;
            while (z11) {
                int iIndexOf2 = str2.indexOf(c10, length3);
                if (iIndexOf2 < 0) {
                    length3 = str2.length();
                } else {
                    int i10 = 0;
                    for (int i11 = iIndexOf2 - 1; i11 >= 0 && str2.charAt(i11) == '\\'; i11--) {
                        i10++;
                    }
                    if (i10 % 2 != 0) {
                        length3 = iIndexOf2 + 1;
                    } else {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(3);
                        }
                        String strSubstring = str2.substring(length2, iIndexOf2);
                        int iIndexOf3 = strSubstring.indexOf(92);
                        if (iIndexOf3 >= 0) {
                            int length4 = strSubstring.length();
                            StringBuilder sb2 = new StringBuilder(length4 - 1);
                            sb2.append(strSubstring.toCharArray(), 0, iIndexOf3);
                            boolean z12 = false;
                            while (iIndexOf3 < length4) {
                                char cCharAt = strSubstring.charAt(iIndexOf3);
                                if (z12 || cCharAt != '\\') {
                                    sb2.append(cCharAt);
                                    z12 = false;
                                } else {
                                    z12 = true;
                                }
                                iIndexOf3++;
                            }
                            strSubstring = sb2.toString();
                        }
                        if (z10) {
                            strSubstring = strSubstring.trim();
                        }
                        if (!strSubstring.isEmpty()) {
                            arrayList2.add(strSubstring);
                        }
                        length3 = iIndexOf2 + 1;
                    }
                }
                z11 = false;
            }
            i3 = length3;
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (String[]) arrayList.toArray(f37096e);
    }

    public static String c(String str, String str2, char c10, boolean z10) {
        String[] strArrB = b(str, str2, c10, z10);
        if (strArrB == null) {
            return null;
        }
        return strArrB[0];
    }

    public static int e(char c10) {
        if (c10 >= '0' && c10 <= '9') {
            return c10 - '0';
        }
        if (c10 >= 'a' && c10 <= 'f') {
            return c10 - 'W';
        }
        if (c10 < 'A' || c10 > 'F') {
            return -1;
        }
        return c10 - '7';
    }

    public static HashMap f(String str) {
        int iIndexOf = str.indexOf(63);
        if (iIndexOf < 0) {
            return null;
        }
        HashMap map = new HashMap(3);
        for (String str2 : c.split(str.substring(iIndexOf + 1))) {
            String[] strArrSplit = f37095d.split(str2, 2);
            if (strArrSplit.length == 2) {
                try {
                    try {
                        map.put(strArrSplit[0], URLDecoder.decode(strArrSplit[1], "UTF-8"));
                    } catch (UnsupportedEncodingException e10) {
                        throw new IllegalStateException(e10);
                    }
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        return map;
    }

    public abstract c d(f fVar);
}
