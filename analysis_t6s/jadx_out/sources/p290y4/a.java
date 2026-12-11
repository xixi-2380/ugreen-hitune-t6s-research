package p290y4;

import C4.w;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f39313d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f39314a = new w(0, (byte) 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringBuilder f39315b = new StringBuilder();

    public static String a(w wVar, StringBuilder sb2) {
        boolean z10 = false;
        sb2.setLength(0);
        int i3 = wVar.c;
        int i10 = wVar.f647d;
        while (i3 < i10 && !z10) {
            char c10 = (char) wVar.f646b[i3];
            if ((c10 < 'A' || c10 > 'Z') && ((c10 < 'a' || c10 > 'z') && !((c10 >= '0' && c10 <= '9') || c10 == '#' || c10 == '-' || c10 == '.' || c10 == '_'))) {
                z10 = true;
            } else {
                i3++;
                sb2.append(c10);
            }
        }
        wVar.B(i3 - wVar.c);
        return sb2.toString();
    }

    public static String b(w wVar, StringBuilder sb2) {
        c(wVar);
        if (wVar.b() == 0) {
            return null;
        }
        String strA = a(wVar, sb2);
        if (!"".equals(strA)) {
            return strA;
        }
        char cQ = (char) wVar.q();
        StringBuilder sb3 = new StringBuilder(1);
        sb3.append(cQ);
        return sb3.toString();
    }

    public static void c(w wVar) {
        while (true) {
            for (boolean z10 = true; wVar.b() > 0 && z10; z10 = false) {
                int i3 = wVar.c;
                byte[] bArr = wVar.f646b;
                byte b10 = bArr[i3];
                char c10 = (char) b10;
                if (c10 == '\t' || c10 == '\n' || c10 == '\f' || c10 == '\r' || c10 == ' ') {
                    wVar.B(1);
                } else {
                    int i10 = wVar.f647d;
                    int i11 = i3 + 2;
                    if (i11 <= i10) {
                        int i12 = i3 + 1;
                        if (b10 == 47 && bArr[i12] == 42) {
                            while (true) {
                                int i13 = i11 + 1;
                                if (i13 >= i10) {
                                    break;
                                }
                                if (((char) bArr[i11]) == '*' && ((char) bArr[i13]) == '/') {
                                    i11 += 2;
                                    i10 = i11;
                                } else {
                                    i11 = i13;
                                }
                            }
                            wVar.B(i10 - wVar.c);
                        }
                    }
                }
            }
            return;
        }
    }
}
