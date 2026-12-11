package io.netty.handler.codec.http.cookie;

import io.netty.util.internal.ObjectUtil;
import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class ServerCookieDecoder extends CookieDecoder {
    private static final String RFC2965_DOMAIN = "$Domain";
    private static final String RFC2965_PATH = "$Path";
    private static final String RFC2965_PORT = "$Port";
    private static final String RFC2965_VERSION = "$Version";
    public static final ServerCookieDecoder STRICT = new ServerCookieDecoder(true);
    public static final ServerCookieDecoder LAX = new ServerCookieDecoder(false);

    private ServerCookieDecoder(boolean z10) {
        super(z10);
    }

    public Set<Cookie> decode(String str) {
        boolean z10;
        int iIndexOf;
        int i3;
        int i10;
        int i11;
        int i12;
        int length = ((String) ObjectUtil.checkNotNull(str, "header")).length();
        if (length == 0) {
            return Collections.EMPTY_SET;
        }
        TreeSet treeSet = new TreeSet();
        String str2 = str;
        if (str2.regionMatches(true, 0, RFC2965_VERSION, 0, 8)) {
            iIndexOf = str2.indexOf(59) + 1;
            z10 = true;
        } else {
            z10 = false;
            iIndexOf = 0;
        }
        while (iIndexOf != length) {
            char cCharAt = str2.charAt(iIndexOf);
            if (cCharAt == '\t' || cCharAt == '\n' || cCharAt == 11 || cCharAt == '\f' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == ',' || cCharAt == ';') {
                iIndexOf++;
            } else {
                int i13 = iIndexOf;
                while (true) {
                    char cCharAt2 = str2.charAt(i13);
                    i3 = -1;
                    if (cCharAt2 == ';') {
                        i10 = i13;
                        i11 = i10;
                    } else if (cCharAt2 == '=') {
                        i3 = i13 + 1;
                        if (i3 != length) {
                            int iIndexOf2 = str2.indexOf(59, i3);
                            if (iIndexOf2 <= 0) {
                                iIndexOf2 = length;
                            }
                            i12 = iIndexOf2;
                            i11 = i12;
                            i10 = i13;
                            break;
                        }
                        i10 = i13;
                        i11 = i3;
                        i3 = 0;
                    } else {
                        i13++;
                        if (i13 == length) {
                            i10 = length;
                            i11 = i13;
                        }
                    }
                    i12 = i3;
                    break;
                }
                if (!z10 || (!str2.regionMatches(iIndexOf, RFC2965_PATH, 0, 5) && !str2.regionMatches(iIndexOf, RFC2965_DOMAIN, 0, 7) && !str2.regionMatches(iIndexOf, RFC2965_PORT, 0, 5))) {
                    String str3 = str2;
                    DefaultCookie defaultCookieInitCookie = initCookie(str3, iIndexOf, i10, i3, i12);
                    str2 = str3;
                    if (defaultCookieInitCookie != null) {
                        treeSet.add(defaultCookieInitCookie);
                    }
                }
                iIndexOf = i11;
            }
        }
        return treeSet;
    }
}
