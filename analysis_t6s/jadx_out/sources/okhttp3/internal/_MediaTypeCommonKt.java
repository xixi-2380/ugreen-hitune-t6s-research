package okhttp3.internal;

import D0.c;
import androidx.compose.foundation.text.o;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.G;
import kotlin.jvm.internal.h;
import kotlin.text.Regex;
import kotlin.text.l;
import kotlin.text.m;
import kotlin.text.n;
import kotlin.text.x;
import okhttp3.MediaType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0016\u0010\u0006\u001a\u00020\u0007*\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0000\u001a\f\u0010\u000b\u001a\u00020\f*\u00020\bH\u0000\u001a\u0016\u0010\r\u001a\u0004\u0018\u00010\u0003*\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0003H\u0000\u001a\f\u0010\u000f\u001a\u00020\b*\u00020\u0003H\u0000\u001a\f\u0010\u0010\u001a\u0004\u0018\u00010\b*\u00020\u0003\u001a\f\u0010\u0011\u001a\u00020\u0003*\u00020\bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"PARAMETER", "Lkotlin/text/Regex;", "QUOTED", "", "TOKEN", "TYPE_SUBTYPE", "commonEquals", "", "Lokhttp3/MediaType;", "other", "", "commonHashCode", "", "commonParameter", "name", "commonToMediaType", "commonToMediaTypeOrNull", "commonToString", "okhttp"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class _MediaTypeCommonKt {
    private static final String QUOTED = "\"([^\"]*)\"";
    private static final String TOKEN = "([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)";
    private static final Regex TYPE_SUBTYPE = new Regex("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
    private static final Regex PARAMETER = new Regex(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    public static final boolean commonEquals(MediaType mediaType, Object obj) {
        h.g(mediaType, "<this>");
        return (obj instanceof MediaType) && h.b(((MediaType) obj).getMediaType(), mediaType.getMediaType());
    }

    public static final int commonHashCode(MediaType mediaType) {
        h.g(mediaType, "<this>");
        return mediaType.getMediaType().hashCode();
    }

    public static final String commonParameter(MediaType mediaType, String name) {
        h.g(mediaType, "<this>");
        h.g(name, "name");
        int i3 = 0;
        int I10 = com.ugreen.unisdk.h6magic.custom.ota.a.I(0, mediaType.getParameterNamesAndValues().length - 1, 2);
        if (I10 < 0) {
            return null;
        }
        while (!x.n0(mediaType.getParameterNamesAndValues()[i3], name, true)) {
            if (i3 == I10) {
                return null;
            }
            i3 += 2;
        }
        return mediaType.getParameterNamesAndValues()[i3 + 1];
    }

    public static final MediaType commonToMediaType(String str) {
        h.g(str, "<this>");
        m mVarMatchAtPolyfill = _UtilCommonKt.matchAtPolyfill(TYPE_SUBTYPE, str, 0);
        if (mVarMatchAtPolyfill == null) {
            throw new IllegalArgumentException(c.h(StringUtil.DOUBLE_QUOTE, "No subtype found for: \"", str));
        }
        n nVar = (n) mVarMatchAtPolyfill;
        String str2 = (String) ((G) nVar.a()).get(1);
        Locale locale = Locale.ROOT;
        String lowerCase = str2.toLowerCase(locale);
        h.f(lowerCase, "toLowerCase(...)");
        String lowerCase2 = ((String) ((G) nVar.a()).get(2)).toLowerCase(locale);
        h.f(lowerCase2, "toLowerCase(...)");
        ArrayList arrayList = new ArrayList();
        int i3 = nVar.b().f31154b;
        while (true) {
            int i10 = i3 + 1;
            if (i10 >= str.length()) {
                return new MediaType(str, lowerCase, lowerCase2, (String[]) arrayList.toArray(new String[0]));
            }
            m mVarMatchAtPolyfill2 = _UtilCommonKt.matchAtPolyfill(PARAMETER, str, i10);
            if (mVarMatchAtPolyfill2 == null) {
                StringBuilder sb2 = new StringBuilder("Parameter is not formatted correctly: \"");
                String strSubstring = str.substring(i10);
                h.f(strSubstring, "substring(...)");
                sb2.append(strSubstring);
                sb2.append("\" for: \"");
                throw new IllegalArgumentException(o.t(sb2, str, StringUtil.DOUBLE_QUOTE).toString());
            }
            n nVar2 = (n) mVarMatchAtPolyfill2;
            A.m mVar = nVar2.c;
            l lVarA = mVar.a(1);
            String str3 = lVarA != null ? lVarA.f35025a : null;
            if (str3 == null) {
                i3 = nVar2.b().f31154b;
            } else {
                l lVarA2 = mVar.a(2);
                String strSubstring2 = lVarA2 != null ? lVarA2.f35025a : null;
                if (strSubstring2 == null) {
                    l lVarA3 = mVar.a(3);
                    h.d(lVarA3);
                    strSubstring2 = lVarA3.f35025a;
                } else if (x.v0(strSubstring2, "'", false) && x.m0(strSubstring2, "'", false) && strSubstring2.length() > 2) {
                    strSubstring2 = strSubstring2.substring(1, strSubstring2.length() - 1);
                    h.f(strSubstring2, "substring(...)");
                }
                arrayList.add(str3);
                arrayList.add(strSubstring2);
                i3 = nVar2.b().f31154b;
            }
        }
    }

    public static final MediaType commonToMediaTypeOrNull(String str) {
        h.g(str, "<this>");
        try {
            return commonToMediaType(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static final String commonToString(MediaType mediaType) {
        h.g(mediaType, "<this>");
        return mediaType.getMediaType();
    }
}
