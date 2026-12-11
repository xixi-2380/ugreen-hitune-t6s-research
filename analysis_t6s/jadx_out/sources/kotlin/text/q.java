package kotlin.text;

import androidx.appcompat.widget.d1;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import p167n.B;

/* JADX INFO: loaded from: classes5.dex */
public abstract class q extends x {
    public static boolean A0(CharSequence charSequence, char c) {
        kotlin.jvm.internal.h.g(charSequence, "<this>");
        return K0(charSequence, c, 0, 2) >= 0;
    }

    public static String C0(int i3, String str) {
        if (i3 < 0) {
            throw new IllegalArgumentException(d1.m(i3, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length() - i3;
        if (length < 0) {
            length = 0;
        }
        return k1(length, str);
    }

    public static boolean D0(CharSequence suffix, String str) {
        kotlin.jvm.internal.h.g(str, "<this>");
        kotlin.jvm.internal.h.g(suffix, "suffix");
        return suffix instanceof String ? x.m0(str, (String) suffix, false) : S0(str, false, str.length() - suffix.length(), suffix, 0, suffix.length());
    }

    public static boolean E0(String str, char c) {
        kotlin.jvm.internal.h.g(str, "<this>");
        return str.length() > 0 && F0.a.z(str.charAt(H0(str)), c, false);
    }

    public static char F0(String str) {
        kotlin.jvm.internal.h.g(str, "<this>");
        if (str.length() != 0) {
            return str.charAt(0);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static p119ic.i G0(String str) {
        kotlin.jvm.internal.h.g(str, "<this>");
        return new p119ic.i(0, str.length() - 1, 1);
    }

    public static int H0(CharSequence charSequence) {
        kotlin.jvm.internal.h.g(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int I0(CharSequence charSequence, String string, int i3, boolean z10) {
        kotlin.jvm.internal.h.g(charSequence, "<this>");
        kotlin.jvm.internal.h.g(string, "string");
        return (z10 || !(charSequence instanceof String)) ? J0(charSequence, string, i3, charSequence.length(), z10, false) : ((String) charSequence).indexOf(string, i3);
    }

    public static final int J0(CharSequence charSequence, CharSequence charSequence2, int i3, int i10, boolean z10, boolean z11) {
        p119ic.g gVar;
        if (z11) {
            int iH0 = H0(charSequence);
            if (i3 > iH0) {
                i3 = iH0;
            }
            if (i10 < 0) {
                i10 = 0;
            }
            gVar = new p119ic.g(i3, i10, -1);
        } else {
            if (i3 < 0) {
                i3 = 0;
            }
            int length = charSequence.length();
            if (i10 > length) {
                i10 = length;
            }
            gVar = new p119ic.i(i3, i10, 1);
        }
        boolean z12 = charSequence instanceof String;
        int i11 = gVar.c;
        int i12 = gVar.f31154b;
        int i13 = gVar.f31153a;
        if (z12 && (charSequence2 instanceof String)) {
            if ((i11 > 0 && i13 <= i12) || (i11 < 0 && i12 <= i13)) {
                int i14 = i13;
                while (true) {
                    String str = (String) charSequence2;
                    boolean z13 = z10;
                    if (x.p0(0, i14, str.length(), str, (String) charSequence, z13)) {
                        return i14;
                    }
                    if (i14 != i12) {
                        i14 += i11;
                        z10 = z13;
                    }
                }
            }
        } else if ((i11 > 0 && i13 <= i12) || (i11 < 0 && i12 <= i13)) {
            int i15 = i13;
            while (true) {
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                if (S0(charSequence4, z10, 0, charSequence3, i15, charSequence2.length())) {
                    return i15;
                }
                if (i15 != i12) {
                    i15 += i11;
                    charSequence2 = charSequence4;
                    charSequence = charSequence3;
                }
            }
        }
        return -1;
    }

    public static int K0(CharSequence charSequence, char c, int i3, int i10) {
        if ((i10 & 2) != 0) {
            i3 = 0;
        }
        kotlin.jvm.internal.h.g(charSequence, "<this>");
        return !(charSequence instanceof String) ? M0(charSequence, new char[]{c}, i3, false) : ((String) charSequence).indexOf(c, i3);
    }

    public static /* synthetic */ int L0(CharSequence charSequence, String str, int i3, boolean z10, int i10) {
        if ((i10 & 2) != 0) {
            i3 = 0;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return I0(charSequence, str, i3, z10);
    }

    public static final int M0(CharSequence charSequence, char[] cArr, int i3, boolean z10) {
        kotlin.jvm.internal.h.g(charSequence, "<this>");
        if (!z10 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(kotlin.collections.p.J0(cArr), i3);
        }
        if (i3 < 0) {
            i3 = 0;
        }
        int iH0 = H0(charSequence);
        if (i3 > iH0) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i3);
            for (char c : cArr) {
                if (F0.a.z(c, cCharAt, z10)) {
                    return i3;
                }
            }
            if (i3 == iH0) {
                return -1;
            }
            i3++;
        }
    }

    public static boolean N0(CharSequence charSequence) {
        kotlin.jvm.internal.h.g(charSequence, "<this>");
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            if (!F0.a.L(charSequence.charAt(i3))) {
                return false;
            }
        }
        return true;
    }

    public static char O0(CharSequence charSequence) {
        kotlin.jvm.internal.h.g(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(H0(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static int P0(CharSequence charSequence, char c, int i3, int i10) {
        if ((i10 & 2) != 0) {
            i3 = H0(charSequence);
        }
        kotlin.jvm.internal.h.g(charSequence, "<this>");
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c, i3);
        }
        char[] cArr = {c};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(kotlin.collections.p.J0(cArr), i3);
        }
        int iH0 = H0(charSequence);
        if (i3 > iH0) {
            i3 = iH0;
        }
        while (-1 < i3) {
            if (F0.a.z(cArr[0], charSequence.charAt(i3), false)) {
                return i3;
            }
            i3--;
        }
        return -1;
    }

    public static int Q0(CharSequence charSequence, String string, int i3, int i10) {
        if ((i10 & 2) != 0) {
            i3 = H0(charSequence);
        }
        int i11 = i3;
        kotlin.jvm.internal.h.g(charSequence, "<this>");
        kotlin.jvm.internal.h.g(string, "string");
        return !(charSequence instanceof String) ? J0(charSequence, string, i11, 0, false, true) : ((String) charSequence).lastIndexOf(string, i11);
    }

    public static String R0(int i3, String str) {
        CharSequence charSequenceSubSequence;
        kotlin.jvm.internal.h.g(str, "<this>");
        if (i3 < 0) {
            throw new IllegalArgumentException(d1.m(i3, "Desired length ", " is less than zero."));
        }
        if (i3 <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb2 = new StringBuilder(i3);
            int length = i3 - str.length();
            int i10 = 1;
            if (1 <= length) {
                while (true) {
                    sb2.append('0');
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
            sb2.append((CharSequence) str);
            charSequenceSubSequence = sb2;
        }
        return charSequenceSubSequence.toString();
    }

    public static final boolean S0(CharSequence charSequence, boolean z10, int i3, CharSequence other, int i10, int i11) {
        kotlin.jvm.internal.h.g(charSequence, "<this>");
        kotlin.jvm.internal.h.g(other, "other");
        if (i10 < 0 || i3 < 0 || i3 > charSequence.length() - i11 || i10 > other.length() - i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (!F0.a.z(charSequence.charAt(i3 + i12), other.charAt(i10 + i12), z10)) {
                return false;
            }
        }
        return true;
    }

    public static String T0(String str, String prefix) {
        kotlin.jvm.internal.h.g(str, "<this>");
        kotlin.jvm.internal.h.g(prefix, "prefix");
        if (!a1(prefix, str)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String U0(String str, String suffix) {
        kotlin.jvm.internal.h.g(str, "<this>");
        kotlin.jvm.internal.h.g(suffix, "suffix");
        if (!D0(suffix, str)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static StringBuilder V0(CharSequence charSequence, int i3, int i10, CharSequence replacement) {
        kotlin.jvm.internal.h.g(charSequence, "<this>");
        kotlin.jvm.internal.h.g(replacement, "replacement");
        if (i10 < i3) {
            throw new IndexOutOfBoundsException(d1.l(i10, i3, "End index (", ") is less than start index (", ")."));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(charSequence, 0, i3);
        sb2.append(replacement);
        sb2.append(charSequence, i10, charSequence.length());
        return sb2;
    }

    public static final void W0(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(B.b(i3, "Limit must be non-negative, but was ").toString());
        }
    }

    public static final List X0(String str, CharSequence charSequence, int i3) {
        W0(i3);
        int iI0 = I0(charSequence, str, 0, false);
        if (iI0 == -1 || i3 == 1) {
            return kotlin.reflect.full.a.H(charSequence.toString());
        }
        boolean z10 = i3 > 0;
        int i10 = 10;
        if (z10 && i3 <= 10) {
            i10 = i3;
        }
        ArrayList arrayList = new ArrayList(i10);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iI0).toString());
            length = str.length() + iI0;
            if (z10 && arrayList.size() == i3 - 1) {
                break;
            }
            iI0 = I0(charSequence, str, length, false);
        } while (iI0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List Y0(CharSequence charSequence, String[] strArr) {
        kotlin.jvm.internal.h.g(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return X0(str, charSequence, 0);
            }
        }
        W0(0);
        e<p119ic.i> eVar = new e(charSequence, 0, new com.ugreen.aiaudio.vendor.sparkchain.B(kotlin.collections.p.a0(strArr), 8));
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(new kotlin.collections.r(eVar, 7)));
        for (p119ic.i range : eVar) {
            kotlin.jvm.internal.h.g(range, "range");
            arrayList.add(charSequence.subSequence(range.f31153a, range.f31154b + 1).toString());
        }
        return arrayList;
    }

    public static List Z0(String str, int i3, char[] cArr) {
        int i10 = (i3 & 4) != 0 ? 0 : 2;
        kotlin.jvm.internal.h.g(str, "<this>");
        if (cArr.length == 1) {
            return X0(String.valueOf(cArr[0]), str, i10);
        }
        W0(i10);
        e<p119ic.i> eVar = new e(str, i10, new com.ugreen.aiaudio.vendor.sparkchain.B(cArr, 7));
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(new kotlin.collections.r(eVar, 7)));
        for (p119ic.i range : eVar) {
            kotlin.jvm.internal.h.g(range, "range");
            arrayList.add(str.subSequence(range.f31153a, range.f31154b + 1).toString());
        }
        return arrayList;
    }

    public static boolean a1(CharSequence prefix, String str) {
        kotlin.jvm.internal.h.g(str, "<this>");
        kotlin.jvm.internal.h.g(prefix, "prefix");
        return prefix instanceof String ? x.v0(str, (String) prefix, false) : S0(str, false, 0, prefix, 0, prefix.length());
    }

    public static boolean b1(String str, char c) {
        return str.length() > 0 && F0.a.z(str.charAt(0), c, false);
    }

    public static String c1(String str) {
        int iK0 = K0(str, '$', 0, 6);
        if (iK0 == -1) {
            return str;
        }
        String strSubstring = str.substring(iK0 + 1, str.length());
        kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String d1(String missingDelimiterValue, String delimiter) {
        kotlin.jvm.internal.h.g(missingDelimiterValue, "<this>");
        kotlin.jvm.internal.h.g(delimiter, "delimiter");
        kotlin.jvm.internal.h.g(missingDelimiterValue, "missingDelimiterValue");
        int iL0 = L0(missingDelimiterValue, delimiter, 0, false, 6);
        if (iL0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(delimiter.length() + iL0, missingDelimiterValue.length());
        kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String e1(char c, String str, String missingDelimiterValue) {
        kotlin.jvm.internal.h.g(str, "<this>");
        kotlin.jvm.internal.h.g(missingDelimiterValue, "missingDelimiterValue");
        int iP0 = P0(str, c, 0, 6);
        if (iP0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iP0 + 1, str.length());
        kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String f1(String str, String str2, String str3) {
        kotlin.jvm.internal.h.g(str, "<this>");
        int iQ0 = Q0(str, str2, 0, 6);
        if (iQ0 == -1) {
            return str3;
        }
        String strSubstring = str.substring(str2.length() + iQ0, str.length());
        kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String g1(String missingDelimiterValue, char c) {
        kotlin.jvm.internal.h.g(missingDelimiterValue, "<this>");
        kotlin.jvm.internal.h.g(missingDelimiterValue, "missingDelimiterValue");
        int iK0 = K0(missingDelimiterValue, c, 0, 6);
        if (iK0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(0, iK0);
        kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String h1(String missingDelimiterValue, String str) {
        kotlin.jvm.internal.h.g(missingDelimiterValue, "<this>");
        kotlin.jvm.internal.h.g(missingDelimiterValue, "missingDelimiterValue");
        int iL0 = L0(missingDelimiterValue, str, 0, false, 6);
        if (iL0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(0, iL0);
        kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String i1(String str, String str2, String missingDelimiterValue) {
        kotlin.jvm.internal.h.g(str, "<this>");
        kotlin.jvm.internal.h.g(missingDelimiterValue, "missingDelimiterValue");
        int iQ0 = Q0(str, str2, 0, 6);
        if (iQ0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iQ0);
        kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String j1(String missingDelimiterValue, char c) {
        kotlin.jvm.internal.h.g(missingDelimiterValue, "<this>");
        kotlin.jvm.internal.h.g(missingDelimiterValue, "missingDelimiterValue");
        int iP0 = P0(missingDelimiterValue, c, 0, 6);
        if (iP0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(0, iP0);
        kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String k1(int i3, String str) {
        kotlin.jvm.internal.h.g(str, "<this>");
        if (i3 < 0) {
            throw new IllegalArgumentException(d1.m(i3, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i3 > length) {
            i3 = length;
        }
        String strSubstring = str.substring(0, i3);
        kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static CharSequence l1(CharSequence charSequence) {
        kotlin.jvm.internal.h.g(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i3 = 0;
        boolean z10 = false;
        while (i3 <= length) {
            boolean zL = F0.a.L(charSequence.charAt(!z10 ? i3 : length));
            if (z10) {
                if (!zL) {
                    break;
                }
                length--;
            } else if (zL) {
                i3++;
            } else {
                z10 = true;
            }
        }
        return charSequence.subSequence(i3, length + 1);
    }

    public static String m1(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        kotlin.jvm.internal.h.g(str, "<this>");
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i3 = length - 1;
            if (!kotlin.collections.p.d0(cArr, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i3 < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i3;
        }
        return charSequenceSubSequence.toString();
    }

    public static String n1(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        kotlin.jvm.internal.h.g(str, "<this>");
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (!kotlin.collections.p.d0(cArr, str.charAt(i3))) {
                charSequenceSubSequence = str.subSequence(i3, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }

    public static ArrayList y0(String str) {
        kotlin.jvm.internal.h.g(str, "<this>");
        p289y3.a.q(2, 2);
        int length = str.length();
        int i3 = 0;
        ArrayList arrayList = new ArrayList((length / 2) + (length % 2 == 0 ? 0 : 1));
        while (i3 >= 0 && i3 < length) {
            int i10 = i3 + 2;
            CharSequence it = str.subSequence(i3, (i10 < 0 || i10 > length) ? length : i10);
            kotlin.jvm.internal.h.g(it, "it");
            arrayList.add(it.toString());
            i3 = i10;
        }
        return arrayList;
    }

    public static boolean z0(CharSequence charSequence, CharSequence other, boolean z10) {
        kotlin.jvm.internal.h.g(charSequence, "<this>");
        kotlin.jvm.internal.h.g(other, "other");
        if (other instanceof String) {
            if (L0(charSequence, (String) other, 0, z10, 2) >= 0) {
                return true;
            }
        } else if (J0(charSequence, other, 0, charSequence.length(), z10, false) >= 0) {
            return true;
        }
        return false;
    }
}
