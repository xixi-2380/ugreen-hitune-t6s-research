package p194p5;

import Ac.c;
import com.google.zxing.f;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f37075f = Pattern.compile(",");

    @Override // p194p5.m
    public final c d(f fVar) {
        String[] strArr;
        String[] strArr2;
        String str;
        String str2;
        String str3;
        String strA = m.a(fVar);
        if (!strA.startsWith("mailto:") && !strA.startsWith("MAILTO:")) {
            if (!h.f37076f.matcher(strA).matches() || strA.indexOf(64) < 0) {
                return null;
            }
            return new f(new String[]{strA}, null, null, null, null);
        }
        String strSubstring = strA.substring(7);
        int iIndexOf = strSubstring.indexOf(63);
        if (iIndexOf >= 0) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        try {
            try {
                String strDecode = URLDecoder.decode(strSubstring, "UTF-8");
                boolean zIsEmpty = strDecode.isEmpty();
                Pattern pattern = f37075f;
                String[] strArrSplit = !zIsEmpty ? pattern.split(strDecode) : null;
                HashMap mapF = m.f(strA);
                if (mapF != null) {
                    if (strArrSplit == null && (str3 = (String) mapF.get("to")) != null) {
                        strArrSplit = pattern.split(str3);
                    }
                    String str4 = (String) mapF.get("cc");
                    String[] strArrSplit2 = str4 != null ? pattern.split(str4) : null;
                    String str5 = (String) mapF.get("bcc");
                    String[] strArrSplit3 = str5 != null ? pattern.split(str5) : null;
                    String str6 = (String) mapF.get("subject");
                    str2 = (String) mapF.get("body");
                    strArr2 = strArrSplit3;
                    strArr = strArrSplit2;
                    str = str6;
                } else {
                    strArr = null;
                    strArr2 = null;
                    str = null;
                    str2 = null;
                }
                return new f(strArrSplit, strArr, strArr2, str, str2);
            } catch (UnsupportedEncodingException e10) {
                throw new IllegalStateException(e10);
            }
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
