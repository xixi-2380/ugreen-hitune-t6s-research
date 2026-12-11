package kotlin.text;

import com.jieli.jl_rcsp.util.CHexConver;
import kotlin.collections.AbstractC1936f;
import kotlin.collections.C1933c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f35013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f35014b;

    static {
        int[] iArr = new int[256];
        int i3 = 0;
        for (int i10 = 0; i10 < 256; i10++) {
            iArr[i10] = "0123456789abcdef".charAt(i10 & 15) | ("0123456789abcdef".charAt(i10 >> 4) << '\b');
        }
        f35013a = iArr;
        int[] iArr2 = new int[256];
        for (int i11 = 0; i11 < 256; i11++) {
            iArr2[i11] = CHexConver.f23459b.charAt(i11 & 15) | (CHexConver.f23459b.charAt(i11 >> 4) << '\b');
        }
        f35014b = iArr2;
        int[] iArr3 = new int[256];
        for (int i12 = 0; i12 < 256; i12++) {
            iArr3[i12] = -1;
        }
        int i13 = 0;
        int i14 = 0;
        while (i13 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i13)] = i14;
            i13++;
            i14++;
        }
        int i15 = 0;
        int i16 = 0;
        while (i15 < CHexConver.f23459b.length()) {
            iArr3[CHexConver.f23459b.charAt(i15)] = i16;
            i15++;
            i16++;
        }
        long[] jArr = new long[256];
        for (int i17 = 0; i17 < 256; i17++) {
            jArr[i17] = -1;
        }
        int i18 = 0;
        int i19 = 0;
        while (i18 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i18)] = i19;
            i18++;
            i19++;
        }
        int i20 = 0;
        while (i3 < CHexConver.f23459b.length()) {
            jArr[CHexConver.f23459b.charAt(i3)] = i20;
            i3++;
            i20++;
        }
    }

    public static final int a(long j) {
        if (0 <= j && j <= 2147483647L) {
            return (int) j;
        }
        throw new IllegalArgumentException("The resulting string length is too big: " + ((Object) kotlin.k.a(j)));
    }

    public static final int b(byte[] bArr, int i3, int[] iArr, char[] cArr, int i10) {
        int i11 = iArr[bArr[i3] & 255];
        cArr[i10] = (char) (i11 >> 8);
        cArr[i10 + 1] = (char) (i11 & 255);
        return i10 + 2;
    }

    public static final int c(String str, int i3, char[] cArr) {
        int length = str.length();
        if (length != 0) {
            if (length != 1) {
                str.getChars(0, str.length(), cArr, i3);
            } else {
                cArr[i3] = str.charAt(0);
            }
        }
        return str.length() + i3;
    }

    public static String d(byte[] bArr) {
        j format = j.f35018d;
        kotlin.jvm.internal.h.g(bArr, "<this>");
        kotlin.jvm.internal.h.g(format, "format");
        int length = bArr.length;
        C1933c c1933c = AbstractC1936f.Companion;
        int length2 = bArr.length;
        c1933c.getClass();
        C1933c.a(0, length, length2);
        if (length == 0) {
            return "";
        }
        int[] iArr = format.f35019a ? f35014b : f35013a;
        h hVar = format.f35020b;
        if (hVar.f35015a) {
            if (hVar.f35016b) {
                char[] cArr = new char[a(((long) length) * 2)];
                int iB = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    iB = b(bArr, i3, iArr, cArr, iB);
                }
                return new String(cArr);
            }
            if (length <= 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            long j = 0;
            char[] cArr2 = new char[a((((long) length) * (((2 + j) + j) + j)) - j)];
            int iC = c("", b(bArr, 0, iArr, cArr2, c("", 0, cArr2)), cArr2);
            for (int i10 = 1; i10 < length; i10++) {
                iC = c("", b(bArr, i10, iArr, cArr2, c("", c("", iC, cArr2), cArr2)), cArr2);
            }
            return new String(cArr2);
        }
        if (length <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i11 = length - 1;
        int i12 = i11 / Integer.MAX_VALUE;
        int i13 = length % Integer.MAX_VALUE;
        if (i13 == 0) {
            i13 = Integer.MAX_VALUE;
        }
        int i14 = (i13 - 1) / Integer.MAX_VALUE;
        long j2 = 0;
        int iA = a(((2 + j2 + j2) * ((long) length)) + (((long) ((i11 - i12) - i14)) * j2) + (((long) i14) * ((long) 2)) + ((long) i12));
        char[] cArr3 = new char[iA];
        int iC2 = 0;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < length; i17++) {
            if (i15 == Integer.MAX_VALUE) {
                cArr3[iC2] = '\n';
                i16 = 0;
                iC2++;
                i15 = 0;
            } else if (i16 == Integer.MAX_VALUE) {
                iC2 = c("  ", iC2, cArr3);
                i16 = 0;
            }
            if (i16 != 0) {
                iC2 = c("", iC2, cArr3);
            }
            iC2 = c("", b(bArr, i17, iArr, cArr3, c("", iC2, cArr3)), cArr3);
            i16++;
            i15++;
        }
        if (iC2 == iA) {
            return new String(cArr3);
        }
        throw new IllegalStateException("Check failed.");
    }
}
