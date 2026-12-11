package p194p5;

import Ac.c;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.f;
import java.util.regex.Pattern;
import org.apache.commons.codec.binary.BaseNCodec;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class s extends m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f37118f = Pattern.compile("[IOQ]");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f37119g = Pattern.compile("[A-Z0-9]{17}");

    public static String g(String str) {
        char cCharAt = str.charAt(0);
        char cCharAt2 = str.charAt(1);
        if (cCharAt == '9') {
            if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                return "BR";
            }
            if (cCharAt2 < '3' || cCharAt2 > '9') {
                return null;
            }
            return "BR";
        }
        if (cCharAt == 'S') {
            if (cCharAt2 >= 'A' && cCharAt2 <= 'M') {
                return "UK";
            }
            if (cCharAt2 < 'N' || cCharAt2 > 'T') {
                return null;
            }
            return "DE";
        }
        if (cCharAt == 'Z') {
            if (cCharAt2 < 'A' || cCharAt2 > 'R') {
                return null;
            }
            return "IT";
        }
        switch (cCharAt) {
            case '1':
            case '4':
            case '5':
                return "US";
            case '2':
                return "CA";
            case '3':
                if (cCharAt2 < 'A' || cCharAt2 > 'W') {
                    return null;
                }
                return "MX";
            default:
                switch (cCharAt) {
                    case 'J':
                        if (cCharAt2 < 'A' || cCharAt2 > 'T') {
                            return null;
                        }
                        return "JP";
                    case 'K':
                        if (cCharAt2 < 'L' || cCharAt2 > 'R') {
                            return null;
                        }
                        return "KO";
                    case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
                        return "CN";
                    case 'M':
                        if (cCharAt2 < 'A' || cCharAt2 > 'E') {
                            return null;
                        }
                        return "IN";
                    default:
                        switch (cCharAt) {
                            case 'V':
                                if (cCharAt2 >= 'F' && cCharAt2 <= 'R') {
                                    return "FR";
                                }
                                if (cCharAt2 < 'S' || cCharAt2 > 'W') {
                                    return null;
                                }
                                return "ES";
                            case 'W':
                                return "DE";
                            case 'X':
                                if (cCharAt2 == '0') {
                                    return "RU";
                                }
                                if (cCharAt2 < '3' || cCharAt2 > '9') {
                                    return null;
                                }
                                return "RU";
                            default:
                                return null;
                        }
                }
        }
    }

    @Override // p194p5.m
    public final c d(f fVar) {
        char c;
        int i3;
        int i10;
        if (fVar.f22154d != BarcodeFormat.CODE_39) {
            return null;
        }
        String strTrim = f37118f.matcher(fVar.f22152a).replaceAll("").trim();
        if (!f37119g.matcher(strTrim).matches()) {
            return null;
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            try {
                int i13 = 10;
                if (i11 >= strTrim.length()) {
                    char cCharAt = strTrim.charAt(8);
                    int i14 = i12 % 11;
                    if (i14 < 10) {
                        c = (char) (i14 + 48);
                    } else {
                        if (i14 != 10) {
                            throw new IllegalArgumentException();
                        }
                        c = 'X';
                    }
                    if (cCharAt != c) {
                        return null;
                    }
                    String strSubstring = strTrim.substring(0, 3);
                    String strSubstring2 = strTrim.substring(3, 9);
                    String strSubstring3 = strTrim.substring(9, 17);
                    String strG = g(strSubstring);
                    strTrim.substring(3, 8);
                    char cCharAt2 = strTrim.charAt(9);
                    if (cCharAt2 >= 'E' && cCharAt2 <= 'H') {
                        i3 = cCharAt2 + 1915;
                    } else if (cCharAt2 >= 'J' && cCharAt2 <= 'N') {
                        i3 = cCharAt2 + 1914;
                    } else if (cCharAt2 == 'P') {
                        i3 = 1993;
                    } else if (cCharAt2 >= 'R' && cCharAt2 <= 'T') {
                        i3 = cCharAt2 + 1912;
                    } else if (cCharAt2 >= 'V' && cCharAt2 <= 'Y') {
                        i3 = cCharAt2 + 1911;
                    } else if (cCharAt2 >= '1' && cCharAt2 <= '9') {
                        i3 = cCharAt2 + 1952;
                    } else {
                        if (cCharAt2 < 'A' || cCharAt2 > 'D') {
                            throw new IllegalArgumentException();
                        }
                        i3 = cCharAt2 + 1945;
                    }
                    return new r(strSubstring, strSubstring2, strSubstring3, strG, i3, strTrim.charAt(10), strTrim.substring(11));
                }
                int i15 = i11 + 1;
                if (i15 >= 1 && i15 <= 7) {
                    i13 = 9 - i15;
                } else if (i15 != 8) {
                    if (i15 == 9) {
                        i13 = 0;
                    } else {
                        if (i15 < 10 || i15 > 17) {
                            throw new IllegalArgumentException();
                        }
                        i13 = 19 - i15;
                    }
                }
                char cCharAt3 = strTrim.charAt(i11);
                if (cCharAt3 >= 'A' && cCharAt3 <= 'I') {
                    i10 = cCharAt3 - '@';
                } else if (cCharAt3 >= 'J' && cCharAt3 <= 'R') {
                    i10 = cCharAt3 - 'I';
                } else if (cCharAt3 >= 'S' && cCharAt3 <= 'Z') {
                    i10 = cCharAt3 - 'Q';
                } else {
                    if (cCharAt3 < '0' || cCharAt3 > '9') {
                        throw new IllegalArgumentException();
                    }
                    i10 = cCharAt3 - '0';
                }
                i12 += i13 * i10;
                i11 = i15;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }
}
