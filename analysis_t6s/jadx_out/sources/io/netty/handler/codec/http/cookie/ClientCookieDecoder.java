package io.netty.handler.codec.http.cookie;

import io.netty.handler.codec.DateFormatter;
import io.netty.util.internal.ObjectUtil;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class ClientCookieDecoder extends CookieDecoder {
    public static final ClientCookieDecoder STRICT = new ClientCookieDecoder(true);
    public static final ClientCookieDecoder LAX = new ClientCookieDecoder(false);

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class CookieBuilder {
        private final DefaultCookie cookie;
        private String domain;
        private int expiresEnd;
        private int expiresStart;
        private final String header;
        private boolean httpOnly;
        private long maxAge = Long.MIN_VALUE;
        private String path;
        private boolean secure;

        public CookieBuilder(DefaultCookie defaultCookie, String str) {
            this.cookie = defaultCookie;
            this.header = str;
        }

        private String computeValue(int i3, int i10) {
            if (isValueDefined(i3, i10)) {
                return this.header.substring(i3, i10);
            }
            return null;
        }

        private static boolean isValueDefined(int i3, int i10) {
            return (i3 == -1 || i3 == i10) ? false : true;
        }

        private long mergeMaxAgeAndExpires() {
            Date httpDate;
            long j = this.maxAge;
            if (j != Long.MIN_VALUE) {
                return j;
            }
            if (!isValueDefined(this.expiresStart, this.expiresEnd) || (httpDate = DateFormatter.parseHttpDate(this.header, this.expiresStart, this.expiresEnd)) == null) {
                return Long.MIN_VALUE;
            }
            long time = httpDate.getTime() - System.currentTimeMillis();
            return (time / 1000) + ((long) (time % 1000 != 0 ? 1 : 0));
        }

        private void parse4(int i3, int i10, int i11) {
            if (this.header.regionMatches(true, i3, CookieHeaderNames.PATH, 0, 4)) {
                this.path = computeValue(i10, i11);
            }
        }

        private void parse6(int i3, int i10, int i11) {
            if (this.header.regionMatches(true, i3, CookieHeaderNames.DOMAIN, 0, 5)) {
                this.domain = computeValue(i10, i11);
            } else if (this.header.regionMatches(true, i3, CookieHeaderNames.SECURE, 0, 5)) {
                this.secure = true;
            }
        }

        private void parse7(int i3, int i10, int i11) {
            if (this.header.regionMatches(true, i3, "Expires", 0, 7)) {
                this.expiresStart = i10;
                this.expiresEnd = i11;
            } else if (this.header.regionMatches(true, i3, "Max-Age", 0, 7)) {
                setMaxAge(computeValue(i10, i11));
            }
        }

        private void parse8(int i3) {
            if (this.header.regionMatches(true, i3, CookieHeaderNames.HTTPONLY, 0, 8)) {
                this.httpOnly = true;
            }
        }

        private void setMaxAge(String str) {
            try {
                this.maxAge = Math.max(Long.parseLong(str), 0L);
            } catch (NumberFormatException unused) {
            }
        }

        public void appendAttribute(int i3, int i10, int i11, int i12) {
            int i13 = i10 - i3;
            if (i13 == 4) {
                parse4(i3, i11, i12);
                return;
            }
            if (i13 == 6) {
                parse6(i3, i11, i12);
            } else if (i13 == 7) {
                parse7(i3, i11, i12);
            } else if (i13 == 8) {
                parse8(i3);
            }
        }

        public Cookie cookie() {
            this.cookie.setDomain(this.domain);
            this.cookie.setPath(this.path);
            this.cookie.setMaxAge(mergeMaxAgeAndExpires());
            this.cookie.setSecure(this.secure);
            this.cookie.setHttpOnly(this.httpOnly);
            return this.cookie;
        }
    }

    private ClientCookieDecoder(boolean z10) {
        super(z10);
    }

    public Cookie decode(String str) {
        int i3;
        int i10;
        int i11;
        int i12;
        String str2;
        int length = ((String) ObjectUtil.checkNotNull(str, "header")).length();
        if (length == 0) {
            return null;
        }
        CookieBuilder cookieBuilder = null;
        int i13 = 0;
        while (i13 != length) {
            char cCharAt = str.charAt(i13);
            if (cCharAt == ',') {
                break;
            }
            if (cCharAt == '\t' || cCharAt == '\n' || cCharAt == 11 || cCharAt == '\f' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == ';') {
                i13++;
                str = str;
            } else {
                int i14 = i13;
                while (true) {
                    char cCharAt2 = str.charAt(i14);
                    i3 = -1;
                    if (cCharAt2 == ';') {
                        i10 = i14;
                        i11 = i10;
                    } else {
                        if (cCharAt2 == '=') {
                            int i15 = i14 + 1;
                            if (i15 != length) {
                                int iIndexOf = str.indexOf(59, i15);
                                if (iIndexOf <= 0) {
                                    iIndexOf = length;
                                }
                                i11 = iIndexOf;
                                i12 = i15;
                                i10 = i14;
                                i3 = i11;
                                break;
                            }
                            i12 = 0;
                            i10 = i14;
                            i11 = i15;
                            i3 = 0;
                            break;
                        }
                        i14++;
                        if (i14 == length) {
                            i10 = length;
                            i11 = i14;
                        } else {
                            i13 = i13;
                            str = str;
                        }
                    }
                    i12 = -1;
                    break;
                }
                if (i3 > 0 && str.charAt(i3 - 1) == ',') {
                    i3--;
                }
                if (cookieBuilder == null) {
                    String str3 = str;
                    DefaultCookie defaultCookieInitCookie = initCookie(str3, i13, i10, i12, i3);
                    str2 = str3;
                    if (defaultCookieInitCookie == null) {
                        return null;
                    }
                    cookieBuilder = new CookieBuilder(defaultCookieInitCookie, str2);
                } else {
                    int i16 = i13;
                    str2 = str;
                    cookieBuilder.appendAttribute(i16, i10, i12, i3);
                }
                str = str2;
                i13 = i11;
            }
        }
        return cookieBuilder.cookie();
    }
}
