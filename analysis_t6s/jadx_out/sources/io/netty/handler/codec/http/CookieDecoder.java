package io.netty.handler.codec.http;

import io.netty.handler.codec.DateFormatter;
import io.netty.handler.codec.http.cookie.CookieHeaderNames;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class CookieDecoder {
    private static final String COMMENT = "Comment";
    private static final String COMMENTURL = "CommentURL";
    private static final String DISCARD = "Discard";
    private static final String PORT = "Port";
    private static final String VERSION = "Version";
    private final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) CookieDecoder.class);
    private final boolean strict;
    private static final CookieDecoder STRICT = new CookieDecoder(true);
    private static final CookieDecoder LAX = new CookieDecoder(false);

    private CookieDecoder(boolean z10) {
        this.strict = z10;
    }

    public static Set<Cookie> decode(String str) {
        return decode(str, true);
    }

    private Set<Cookie> doDecode(String str) {
        int i3;
        int i10;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = new ArrayList(8);
        ArrayList arrayList4 = new ArrayList(8);
        extractKeyValuePairs(str, arrayList3, arrayList4);
        if (arrayList3.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        boolean z10 = false;
        if (((String) arrayList3.get(0)).equalsIgnoreCase(VERSION)) {
            try {
                i3 = Integer.parseInt((String) arrayList4.get(0));
            } catch (NumberFormatException unused) {
                i3 = 0;
            }
            i10 = 1;
        } else {
            i3 = 0;
            i10 = 0;
        }
        if (arrayList3.size() <= i10) {
            return Collections.EMPTY_SET;
        }
        TreeSet treeSet = new TreeSet();
        while (i10 < arrayList3.size()) {
            String str2 = (String) arrayList3.get(i10);
            String str3 = (String) arrayList4.get(i10);
            if (str3 == null) {
                str3 = "";
            }
            DefaultCookie defaultCookieInitCookie = initCookie(str2, str3);
            if (defaultCookieInitCookie == null) {
                break;
            }
            ArrayList arrayList5 = new ArrayList(2);
            int i11 = i10 + 1;
            String str4 = null;
            boolean z11 = z10;
            boolean z12 = z11;
            int i12 = i10;
            TreeSet treeSet2 = treeSet;
            String str5 = null;
            long j = Long.MIN_VALUE;
            boolean z13 = z12;
            String str6 = null;
            String str7 = null;
            while (true) {
                if (i11 >= arrayList3.size()) {
                    arrayList = arrayList3;
                    arrayList2 = arrayList4;
                    break;
                }
                String str8 = (String) arrayList3.get(i11);
                arrayList = arrayList3;
                String str9 = (String) arrayList4.get(i11);
                arrayList2 = arrayList4;
                if (!DISCARD.equalsIgnoreCase(str8)) {
                    if (!CookieHeaderNames.SECURE.equalsIgnoreCase(str8)) {
                        if (!CookieHeaderNames.HTTPONLY.equalsIgnoreCase(str8)) {
                            if (!COMMENT.equalsIgnoreCase(str8)) {
                                if (!COMMENTURL.equalsIgnoreCase(str8)) {
                                    if (!CookieHeaderNames.DOMAIN.equalsIgnoreCase(str8)) {
                                        if (!CookieHeaderNames.PATH.equalsIgnoreCase(str8)) {
                                            if (!"Expires".equalsIgnoreCase(str8)) {
                                                if (!"Max-Age".equalsIgnoreCase(str8)) {
                                                    if (!VERSION.equalsIgnoreCase(str8)) {
                                                        if (!PORT.equalsIgnoreCase(str8)) {
                                                            break;
                                                        }
                                                        String[] strArrSplit = str9.split(",");
                                                        int length = strArrSplit.length;
                                                        int i13 = 0;
                                                        while (i13 < length) {
                                                            String[] strArr = strArrSplit;
                                                            try {
                                                                arrayList5.add(Integer.valueOf(strArrSplit[i13]));
                                                            } catch (NumberFormatException unused2) {
                                                            }
                                                            i13++;
                                                            strArrSplit = strArr;
                                                        }
                                                    } else {
                                                        i3 = Integer.parseInt(str9);
                                                    }
                                                } else {
                                                    j = Integer.parseInt(str9);
                                                }
                                            } else {
                                                Date httpDate = DateFormatter.parseHttpDate(str9);
                                                if (httpDate != null) {
                                                    long time = httpDate.getTime() - System.currentTimeMillis();
                                                    j = (time / 1000) + ((long) (time % 1000 != 0 ? 1 : 0));
                                                }
                                            }
                                        } else {
                                            str5 = str9;
                                        }
                                    } else {
                                        str7 = str9;
                                    }
                                } else {
                                    str6 = str9;
                                }
                            } else {
                                str4 = str9;
                            }
                        } else {
                            z13 = true;
                        }
                    } else {
                        z11 = true;
                    }
                } else {
                    z12 = true;
                }
                i11++;
                i12++;
                arrayList4 = arrayList2;
                arrayList3 = arrayList;
            }
            defaultCookieInitCookie.setVersion(i3);
            defaultCookieInitCookie.setMaxAge(j);
            defaultCookieInitCookie.setPath(str5);
            defaultCookieInitCookie.setDomain(str7);
            defaultCookieInitCookie.setSecure(z11);
            defaultCookieInitCookie.setHttpOnly(z13);
            if (i3 > 0) {
                defaultCookieInitCookie.setComment(str4);
            }
            if (i3 > 1) {
                defaultCookieInitCookie.setCommentUrl(str6);
                defaultCookieInitCookie.setPorts(arrayList5);
                defaultCookieInitCookie.setDiscard(z12);
            }
            treeSet2.add(defaultCookieInitCookie);
            i10 = i12 + 1;
            treeSet = treeSet2;
            arrayList4 = arrayList2;
            arrayList3 = arrayList;
            z10 = false;
        }
        return treeSet;
    }

    private static void extractKeyValuePairs(String str, List<String> list, List<String> list2) {
        String strSubstring;
        String string;
        String strSubstring2;
        int length = str.length();
        int i3 = 0;
        while (i3 != length) {
            char cCharAt = str.charAt(i3);
            if (cCharAt != ' ' && cCharAt != ',' && cCharAt != ';') {
                switch (cCharAt) {
                    case '\t':
                    case '\n':
                    case 11:
                    case '\f':
                    case '\r':
                        break;
                    default:
                        while (i3 != length) {
                            if (str.charAt(i3) != '$') {
                                String str2 = null;
                                if (i3 == length) {
                                    string = null;
                                } else {
                                    int i10 = i3;
                                    while (true) {
                                        char cCharAt2 = str.charAt(i10);
                                        if (cCharAt2 == ';') {
                                            strSubstring = str.substring(i3, i10);
                                        } else if (cCharAt2 != '=') {
                                            i10++;
                                            if (i10 == length) {
                                                strSubstring = str.substring(i3);
                                            }
                                        } else {
                                            String strSubstring3 = str.substring(i3, i10);
                                            i3 = i10 + 1;
                                            if (i3 == length) {
                                                string = "";
                                            } else {
                                                char cCharAt3 = str.charAt(i3);
                                                if (cCharAt3 == '\"' || cCharAt3 == '\'') {
                                                    StringBuilder sb2 = new StringBuilder(str.length() - i3);
                                                    int i11 = i10 + 2;
                                                    while (true) {
                                                        boolean z10 = false;
                                                        while (true) {
                                                            if (i11 == length) {
                                                                string = sb2.toString();
                                                                i3 = i11;
                                                            } else if (z10) {
                                                                int i12 = i11 + 1;
                                                                char cCharAt4 = str.charAt(i11);
                                                                if (cCharAt4 == '\"' || cCharAt4 == '\'' || cCharAt4 == '\\') {
                                                                    sb2.setCharAt(sb2.length() - 1, cCharAt4);
                                                                } else {
                                                                    sb2.append(cCharAt4);
                                                                }
                                                                i11 = i12;
                                                            } else {
                                                                int i13 = i11 + 1;
                                                                char cCharAt5 = str.charAt(i11);
                                                                if (cCharAt5 == cCharAt3) {
                                                                    string = sb2.toString();
                                                                    str2 = strSubstring3;
                                                                    i3 = i13;
                                                                } else {
                                                                    sb2.append(cCharAt5);
                                                                    if (cCharAt5 == '\\') {
                                                                        z10 = true;
                                                                    }
                                                                    i11 = i13;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    int iIndexOf = str.indexOf(59, i3);
                                                    if (iIndexOf > 0) {
                                                        strSubstring2 = str.substring(i3, iIndexOf);
                                                    } else {
                                                        strSubstring2 = str.substring(i3);
                                                        iIndexOf = length;
                                                    }
                                                    string = strSubstring2;
                                                    i3 = iIndexOf;
                                                }
                                            }
                                            str2 = strSubstring3;
                                        }
                                        string = null;
                                        str2 = strSubstring;
                                        i3 = i10;
                                    }
                                }
                                list.add(str2);
                                list2.add(string);
                                continue;
                            } else {
                                i3++;
                            }
                            break;
                        }
                        return;
                }
            }
            i3++;
        }
    }

    private DefaultCookie initCookie(String str, String str2) {
        int iFirstInvalidCookieValueOctet;
        int iFirstInvalidCookieNameOctet;
        if (str == null || str.length() == 0) {
            this.logger.debug("Skipping cookie with null name");
            return null;
        }
        if (str2 == null) {
            this.logger.debug("Skipping cookie with null value");
            return null;
        }
        CharSequence charSequenceUnwrapValue = CookieUtil.unwrapValue(str2);
        if (charSequenceUnwrapValue == null) {
            this.logger.debug("Skipping cookie because starting quotes are not properly balanced in '{}'", charSequenceUnwrapValue);
            return null;
        }
        if (this.strict && (iFirstInvalidCookieNameOctet = CookieUtil.firstInvalidCookieNameOctet(str)) >= 0) {
            if (this.logger.isDebugEnabled()) {
                this.logger.debug("Skipping cookie because name '{}' contains invalid char '{}'", str, Character.valueOf(str.charAt(iFirstInvalidCookieNameOctet)));
            }
            return null;
        }
        boolean z10 = charSequenceUnwrapValue.length() != str2.length();
        if (!this.strict || (iFirstInvalidCookieValueOctet = CookieUtil.firstInvalidCookieValueOctet(charSequenceUnwrapValue)) < 0) {
            DefaultCookie defaultCookie = new DefaultCookie(str, charSequenceUnwrapValue.toString());
            defaultCookie.setWrap(z10);
            return defaultCookie;
        }
        if (this.logger.isDebugEnabled()) {
            this.logger.debug("Skipping cookie because value '{}' contains invalid char '{}'", charSequenceUnwrapValue, Character.valueOf(charSequenceUnwrapValue.charAt(iFirstInvalidCookieValueOctet)));
        }
        return null;
    }

    public static Set<Cookie> decode(String str, boolean z10) {
        return (z10 ? STRICT : LAX).doDecode(str);
    }
}
