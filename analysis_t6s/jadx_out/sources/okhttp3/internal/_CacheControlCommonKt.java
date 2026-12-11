package okhttp3.internal;

import io.netty.handler.codec.http.HttpHeaders;
import io.netty.util.internal.StringUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import kotlin.text.x;
import kotlin.time.DurationUnit;
import kotlin.time.e;
import okhttp3.CacheControl;
import okhttp3.Headers;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0007H\u0000\u001a\f\u0010\b\u001a\u00020\u0001*\u00020\u0007H\u0000\u001a\f\u0010\t\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\u001c\u0010\n\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u001c\u0010\u000e\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u001c\u0010\u0010\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\f\u0010\u0012\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\f\u0010\u0013\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\f\u0010\u0014\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\f\u0010\u0015\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\u0014\u0010\u0016\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0000\u001a\f\u0010\u0019\u001a\u00020\u001a*\u00020\u0001H\u0000\u001a\u001e\u0010\u001b\u001a\u00020\u0004*\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u0004H\u0002¨\u0006\u001e"}, d2 = {"commonBuild", "Lokhttp3/CacheControl;", "Lokhttp3/CacheControl$Builder;", "commonClampToInt", "", "", "commonForceCache", "Lokhttp3/CacheControl$Companion;", "commonForceNetwork", "commonImmutable", "commonMaxAge", "maxAge", "timeUnit", "Lkotlin/time/DurationUnit;", "commonMaxStale", "maxStale", "commonMinFresh", "minFresh", "commonNoCache", "commonNoStore", "commonNoTransform", "commonOnlyIfCached", "commonParse", "headers", "Lokhttp3/Headers;", "commonToString", "", "indexOfElement", "characters", "startIndex", "okhttp"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class _CacheControlCommonKt {
    public static final CacheControl commonBuild(CacheControl.Builder builder) {
        h.g(builder, "<this>");
        return new CacheControl(builder.getNoCache(), builder.getNoStore(), builder.getMaxAgeSeconds(), -1, false, false, false, builder.getMaxStaleSeconds(), builder.getMinFreshSeconds(), builder.getOnlyIfCached(), builder.getNoTransform(), builder.getImmutable(), null);
    }

    public static final int commonClampToInt(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j;
    }

    public static final CacheControl commonForceCache(CacheControl.Companion companion) {
        h.g(companion, "<this>");
        return new CacheControl.Builder().onlyIfCached().maxStale(Integer.MAX_VALUE, DurationUnit.SECONDS).build();
    }

    public static final CacheControl commonForceNetwork(CacheControl.Companion companion) {
        h.g(companion, "<this>");
        return new CacheControl.Builder().noCache().build();
    }

    public static final CacheControl.Builder commonImmutable(CacheControl.Builder builder) {
        h.g(builder, "<this>");
        builder.setImmutable$okhttp(true);
        return builder;
    }

    public static final CacheControl.Builder commonMaxAge(CacheControl.Builder builder, int i3, DurationUnit timeUnit) {
        h.g(builder, "<this>");
        h.g(timeUnit, "timeUnit");
        if (i3 < 0) {
            throw new IllegalArgumentException(B.b(i3, "maxAge < 0: ").toString());
        }
        long jD = e.d(i3, timeUnit);
        int i10 = kotlin.time.a.c;
        builder.setMaxAgeSeconds$okhttp(commonClampToInt(kotlin.time.a.g(jD, DurationUnit.SECONDS)));
        return builder;
    }

    public static final CacheControl.Builder commonMaxStale(CacheControl.Builder builder, int i3, DurationUnit timeUnit) {
        h.g(builder, "<this>");
        h.g(timeUnit, "timeUnit");
        if (i3 < 0) {
            throw new IllegalArgumentException(B.b(i3, "maxStale < 0: ").toString());
        }
        long jD = e.d(i3, timeUnit);
        int i10 = kotlin.time.a.c;
        builder.setMaxStaleSeconds$okhttp(commonClampToInt(kotlin.time.a.g(jD, DurationUnit.SECONDS)));
        return builder;
    }

    public static final CacheControl.Builder commonMinFresh(CacheControl.Builder builder, int i3, DurationUnit timeUnit) {
        h.g(builder, "<this>");
        h.g(timeUnit, "timeUnit");
        if (i3 < 0) {
            throw new IllegalArgumentException(B.b(i3, "minFresh < 0: ").toString());
        }
        long jD = e.d(i3, timeUnit);
        int i10 = kotlin.time.a.c;
        builder.setMinFreshSeconds$okhttp(commonClampToInt(kotlin.time.a.g(jD, DurationUnit.SECONDS)));
        return builder;
    }

    public static final CacheControl.Builder commonNoCache(CacheControl.Builder builder) {
        h.g(builder, "<this>");
        builder.setNoCache$okhttp(true);
        return builder;
    }

    public static final CacheControl.Builder commonNoStore(CacheControl.Builder builder) {
        h.g(builder, "<this>");
        builder.setNoStore$okhttp(true);
        return builder;
    }

    public static final CacheControl.Builder commonNoTransform(CacheControl.Builder builder) {
        h.g(builder, "<this>");
        builder.setNoTransform$okhttp(true);
        return builder;
    }

    public static final CacheControl.Builder commonOnlyIfCached(CacheControl.Builder builder) {
        h.g(builder, "<this>");
        builder.setOnlyIfCached$okhttp(true);
        return builder;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    /* JADX WARN: Code duplicated, block: B:17:0x006e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:44:0x0104  */
    /* JADX WARN: Code duplicated, block: B:46:0x010c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0113  */
    /* JADX WARN: Code duplicated, block: B:49:0x011b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0122  */
    /* JADX WARN: Code duplicated, block: B:52:0x012a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0131  */
    /* JADX WARN: Code duplicated, block: B:55:0x0139  */
    /* JADX WARN: Code duplicated, block: B:56:0x0141  */
    /* JADX WARN: Code duplicated, block: B:58:0x0149  */
    /* JADX WARN: Code duplicated, block: B:59:0x014f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0158  */
    /* JADX WARN: Code duplicated, block: B:62:0x0161  */
    /* JADX WARN: Code duplicated, block: B:64:0x0169  */
    /* JADX WARN: Code duplicated, block: B:65:0x0172  */
    /* JADX WARN: Code duplicated, block: B:67:0x017a  */
    public static final CacheControl commonParse(CacheControl.Companion companion, Headers headers) {
        int iIndexOfElement;
        int iIndexOfElement2;
        boolean z10;
        String string;
        int i3;
        String string2;
        Headers headers2 = headers;
        h.g(companion, "<this>");
        h.g(headers2, "headers");
        int size = headers2.size();
        boolean z11 = true;
        boolean z12 = true;
        int i10 = 0;
        String str = null;
        boolean z13 = false;
        boolean z14 = false;
        int nonNegativeInt = -1;
        int nonNegativeInt2 = -1;
        boolean z15 = false;
        boolean z16 = false;
        boolean z17 = false;
        int nonNegativeInt3 = -1;
        int nonNegativeInt4 = -1;
        boolean z18 = false;
        boolean z19 = false;
        boolean z20 = false;
        while (i10 < size) {
            String strName = headers2.name(i10);
            String strValue = headers2.value(i10);
            if (x.n0(strName, "Cache-Control", z11)) {
                if (str == null) {
                    str = strValue;
                }
                iIndexOfElement = 0;
                while (iIndexOfElement < strValue.length()) {
                    iIndexOfElement2 = indexOfElement(strValue, "=,;", iIndexOfElement);
                    String strSubstring = strValue.substring(iIndexOfElement, iIndexOfElement2);
                    z10 = z11;
                    h.f(strSubstring, "substring(...)");
                    string = q.l1(strSubstring).toString();
                    if (iIndexOfElement2 != strValue.length()) {
                        i3 = size;
                        if (strValue.charAt(iIndexOfElement2) == ',' && strValue.charAt(iIndexOfElement2) != ';') {
                            int iIndexOfNonWhitespace = _UtilCommonKt.indexOfNonWhitespace(strValue, iIndexOfElement2 + 1);
                            if (iIndexOfNonWhitespace >= strValue.length() || strValue.charAt(iIndexOfNonWhitespace) != '\"') {
                                iIndexOfElement = indexOfElement(strValue, ",;", iIndexOfNonWhitespace);
                                String strSubstring2 = strValue.substring(iIndexOfNonWhitespace, iIndexOfElement);
                                h.f(strSubstring2, "substring(...)");
                                string2 = q.l1(strSubstring2).toString();
                            } else {
                                int i11 = iIndexOfNonWhitespace + 1;
                                int iK0 = q.K0(strValue, StringUtil.DOUBLE_QUOTE, i11, 4);
                                string2 = strValue.substring(i11, iK0);
                                h.f(string2, "substring(...)");
                                iIndexOfElement = iK0 + 1;
                            }
                        }
                        if ("no-cache".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z13 = z11;
                        } else if (HttpHeaders.Values.NO_STORE.equalsIgnoreCase(string)) {
                            z11 = z10;
                            z14 = z11;
                        } else {
                            if ("max-age".equalsIgnoreCase(string)) {
                                nonNegativeInt = _UtilCommonKt.toNonNegativeInt(string2, -1);
                            } else if (HttpHeaders.Values.S_MAXAGE.equalsIgnoreCase(string)) {
                                nonNegativeInt2 = _UtilCommonKt.toNonNegativeInt(string2, -1);
                            } else if ("private".equalsIgnoreCase(string)) {
                                z11 = z10;
                                z15 = z11;
                            } else if ("public".equalsIgnoreCase(string)) {
                                z11 = z10;
                                z16 = z11;
                            } else if ("must-revalidate".equalsIgnoreCase(string)) {
                                z11 = z10;
                                z17 = z11;
                            } else if ("max-stale".equalsIgnoreCase(string)) {
                                nonNegativeInt3 = _UtilCommonKt.toNonNegativeInt(string2, Integer.MAX_VALUE);
                            } else if ("min-fresh".equalsIgnoreCase(string)) {
                                nonNegativeInt4 = _UtilCommonKt.toNonNegativeInt(string2, -1);
                            } else if ("only-if-cached".equalsIgnoreCase(string)) {
                                z11 = z10;
                                z18 = z11;
                            } else if ("no-transform".equalsIgnoreCase(string)) {
                                z11 = z10;
                                z19 = z11;
                            } else if ("immutable".equalsIgnoreCase(string)) {
                                z11 = z10;
                                z20 = z11;
                            }
                            z11 = z10;
                        }
                        size = i3;
                    } else {
                        i3 = size;
                    }
                    iIndexOfElement = iIndexOfElement2 + 1;
                    string2 = null;
                    if ("no-cache".equalsIgnoreCase(string)) {
                        z11 = z10;
                        z13 = z11;
                    } else if (HttpHeaders.Values.NO_STORE.equalsIgnoreCase(string)) {
                        z11 = z10;
                        z14 = z11;
                    } else {
                        if ("max-age".equalsIgnoreCase(string)) {
                            nonNegativeInt = _UtilCommonKt.toNonNegativeInt(string2, -1);
                        } else if (HttpHeaders.Values.S_MAXAGE.equalsIgnoreCase(string)) {
                            nonNegativeInt2 = _UtilCommonKt.toNonNegativeInt(string2, -1);
                        } else if ("private".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z15 = z11;
                        } else if ("public".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z16 = z11;
                        } else if ("must-revalidate".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z17 = z11;
                        } else if ("max-stale".equalsIgnoreCase(string)) {
                            nonNegativeInt3 = _UtilCommonKt.toNonNegativeInt(string2, Integer.MAX_VALUE);
                        } else if ("min-fresh".equalsIgnoreCase(string)) {
                            nonNegativeInt4 = _UtilCommonKt.toNonNegativeInt(string2, -1);
                        } else if ("only-if-cached".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z18 = z11;
                        } else if ("no-transform".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z19 = z11;
                        } else if ("immutable".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z20 = z11;
                        }
                        z11 = z10;
                    }
                    size = i3;
                }
                i10++;
                headers2 = headers;
                z11 = z11;
                size = size;
            } else {
                if (x.n0(strName, HttpHeaders.Names.PRAGMA, z11)) {
                }
                i10++;
                headers2 = headers;
                z11 = z11;
                size = size;
            }
            z12 = false;
            iIndexOfElement = 0;
            while (iIndexOfElement < strValue.length()) {
                iIndexOfElement2 = indexOfElement(strValue, "=,;", iIndexOfElement);
                String strSubstring3 = strValue.substring(iIndexOfElement, iIndexOfElement2);
                z10 = z11;
                h.f(strSubstring3, "substring(...)");
                string = q.l1(strSubstring3).toString();
                if (iIndexOfElement2 != strValue.length()) {
                    i3 = size;
                    if (strValue.charAt(iIndexOfElement2) == ',') {
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        z11 = z10;
                        z13 = z11;
                    } else if (HttpHeaders.Values.NO_STORE.equalsIgnoreCase(string)) {
                        z11 = z10;
                        z14 = z11;
                    } else {
                        if ("max-age".equalsIgnoreCase(string)) {
                            nonNegativeInt = _UtilCommonKt.toNonNegativeInt(string2, -1);
                        } else if (HttpHeaders.Values.S_MAXAGE.equalsIgnoreCase(string)) {
                            nonNegativeInt2 = _UtilCommonKt.toNonNegativeInt(string2, -1);
                        } else if ("private".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z15 = z11;
                        } else if ("public".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z16 = z11;
                        } else if ("must-revalidate".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z17 = z11;
                        } else if ("max-stale".equalsIgnoreCase(string)) {
                            nonNegativeInt3 = _UtilCommonKt.toNonNegativeInt(string2, Integer.MAX_VALUE);
                        } else if ("min-fresh".equalsIgnoreCase(string)) {
                            nonNegativeInt4 = _UtilCommonKt.toNonNegativeInt(string2, -1);
                        } else if ("only-if-cached".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z18 = z11;
                        } else if ("no-transform".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z19 = z11;
                        } else if ("immutable".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z20 = z11;
                        }
                        z11 = z10;
                    }
                    size = i3;
                } else {
                    i3 = size;
                }
                iIndexOfElement = iIndexOfElement2 + 1;
                string2 = null;
                if ("no-cache".equalsIgnoreCase(string)) {
                    z11 = z10;
                    z13 = z11;
                } else if (HttpHeaders.Values.NO_STORE.equalsIgnoreCase(string)) {
                    z11 = z10;
                    z14 = z11;
                } else {
                    if ("max-age".equalsIgnoreCase(string)) {
                        nonNegativeInt = _UtilCommonKt.toNonNegativeInt(string2, -1);
                    } else if (HttpHeaders.Values.S_MAXAGE.equalsIgnoreCase(string)) {
                        nonNegativeInt2 = _UtilCommonKt.toNonNegativeInt(string2, -1);
                    } else if ("private".equalsIgnoreCase(string)) {
                        z11 = z10;
                        z15 = z11;
                    } else if ("public".equalsIgnoreCase(string)) {
                        z11 = z10;
                        z16 = z11;
                    } else if ("must-revalidate".equalsIgnoreCase(string)) {
                        z11 = z10;
                        z17 = z11;
                    } else if ("max-stale".equalsIgnoreCase(string)) {
                        nonNegativeInt3 = _UtilCommonKt.toNonNegativeInt(string2, Integer.MAX_VALUE);
                    } else if ("min-fresh".equalsIgnoreCase(string)) {
                        nonNegativeInt4 = _UtilCommonKt.toNonNegativeInt(string2, -1);
                    } else if ("only-if-cached".equalsIgnoreCase(string)) {
                        z11 = z10;
                        z18 = z11;
                    } else if ("no-transform".equalsIgnoreCase(string)) {
                        z11 = z10;
                        z19 = z11;
                    } else if ("immutable".equalsIgnoreCase(string)) {
                        z11 = z10;
                        z20 = z11;
                    }
                    z11 = z10;
                }
                size = i3;
            }
            i10++;
            headers2 = headers;
            z11 = z11;
            size = size;
        }
        return new CacheControl(z13, z14, nonNegativeInt, nonNegativeInt2, z15, z16, z17, nonNegativeInt3, nonNegativeInt4, z18, z19, z20, !z12 ? null : str);
    }

    public static final String commonToString(CacheControl cacheControl) {
        h.g(cacheControl, "<this>");
        String headerValue = cacheControl.getHeaderValue();
        if (headerValue != null) {
            return headerValue;
        }
        StringBuilder sb2 = new StringBuilder();
        if (cacheControl.noCache()) {
            sb2.append("no-cache, ");
        }
        if (cacheControl.noStore()) {
            sb2.append("no-store, ");
        }
        if (cacheControl.maxAgeSeconds() != -1) {
            sb2.append("max-age=");
            sb2.append(cacheControl.maxAgeSeconds());
            sb2.append(", ");
        }
        if (cacheControl.sMaxAgeSeconds() != -1) {
            sb2.append("s-maxage=");
            sb2.append(cacheControl.sMaxAgeSeconds());
            sb2.append(", ");
        }
        if (cacheControl.getIsPrivate()) {
            sb2.append("private, ");
        }
        if (cacheControl.getIsPublic()) {
            sb2.append("public, ");
        }
        if (cacheControl.mustRevalidate()) {
            sb2.append("must-revalidate, ");
        }
        if (cacheControl.maxStaleSeconds() != -1) {
            sb2.append("max-stale=");
            sb2.append(cacheControl.maxStaleSeconds());
            sb2.append(", ");
        }
        if (cacheControl.minFreshSeconds() != -1) {
            sb2.append("min-fresh=");
            sb2.append(cacheControl.minFreshSeconds());
            sb2.append(", ");
        }
        if (cacheControl.onlyIfCached()) {
            sb2.append("only-if-cached, ");
        }
        if (cacheControl.noTransform()) {
            sb2.append("no-transform, ");
        }
        if (cacheControl.immutable()) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        h.f(sb2.delete(sb2.length() - 2, sb2.length()), "delete(...)");
        String string = sb2.toString();
        h.f(string, "toString(...)");
        cacheControl.setHeaderValue$okhttp(string);
        return string;
    }

    private static final int indexOfElement(String str, String str2, int i3) {
        int length = str.length();
        while (i3 < length) {
            if (q.A0(str2, str.charAt(i3))) {
                return i3;
            }
            i3++;
        }
        return str.length();
    }

    public static /* synthetic */ int indexOfElement$default(String str, String str2, int i3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i3 = 0;
        }
        return indexOfElement(str, str2, i3);
    }
}
