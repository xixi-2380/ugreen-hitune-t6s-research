package io.netty.handler.codec.http;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class QueryStringDecoder {
    private static final int DEFAULT_MAX_PARAMS = 1024;
    private final Charset charset;
    private final int maxParams;
    private Map<String, List<String>> params;
    private String path;
    private int pathEndIdx;
    private final String uri;

    public QueryStringDecoder(String str) {
        this(str, HttpConstants.DEFAULT_CHARSET);
    }

    private static boolean addParam(String str, int i3, int i10, int i11, Map<String, List<String>> map, Charset charset) {
        if (i3 >= i11) {
            return false;
        }
        if (i10 <= i3) {
            i10 = i11 + 1;
        }
        String strDecodeComponent = decodeComponent(str, i3, i10 - 1, charset, false);
        String strDecodeComponent2 = decodeComponent(str, i10, i11, charset, false);
        List<String> arrayList = map.get(strDecodeComponent);
        if (arrayList == null) {
            arrayList = new ArrayList<>(1);
            map.put(strDecodeComponent, arrayList);
        }
        arrayList.add(strDecodeComponent2);
        return true;
    }

    public static String decodeComponent(String str) {
        return decodeComponent(str, HttpConstants.DEFAULT_CHARSET);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    private static Map<String, List<String>> decodeParams(String str, int i3, Charset charset, int i10) {
        Charset charset2;
        int length = str.length();
        if (i3 >= length) {
            return Collections.EMPTY_MAP;
        }
        if (str.charAt(i3) == '?') {
            i3++;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i11 = i3;
        int i12 = i11;
        int i13 = -1;
        while (i12 < length) {
            char cCharAt = str.charAt(i12);
            if (cCharAt == '#') {
                break;
            }
            if (cCharAt == '&' || cCharAt == ';') {
                str = str;
                charset2 = charset;
                if (addParam(str, i11, i13, i12, linkedHashMap, charset2) && (i10 = i10 - 1) == 0) {
                    return linkedHashMap;
                }
                i11 = i12 + 1;
            } else {
                if (cCharAt == '=') {
                    if (i11 == i12) {
                        i11 = i12 + 1;
                    } else if (i13 < i11) {
                        i13 = i12 + 1;
                    }
                }
                charset2 = charset;
            }
            i12++;
            str = str;
            charset = charset2;
        }
        addParam(str, i11, i13, i12, linkedHashMap, charset);
        return linkedHashMap;
    }

    private static int findPathEndIndex(String str) {
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '?' || cCharAt == '#') {
                return i3;
            }
        }
        return length;
    }

    private int pathEndIdx() {
        if (this.pathEndIdx == -1) {
            this.pathEndIdx = findPathEndIndex(this.uri);
        }
        return this.pathEndIdx;
    }

    public Map<String, List<String>> parameters() {
        if (this.params == null) {
            this.params = decodeParams(this.uri, pathEndIdx(), this.charset, this.maxParams);
        }
        return this.params;
    }

    public String path() {
        if (this.path == null) {
            this.path = decodeComponent(this.uri, 0, pathEndIdx(), this.charset, true);
        }
        return this.path;
    }

    public String rawPath() {
        return this.uri.substring(0, pathEndIdx());
    }

    public String rawQuery() {
        int iPathEndIdx = pathEndIdx() + 1;
        return iPathEndIdx < this.uri.length() ? this.uri.substring(iPathEndIdx) : "";
    }

    public String toString() {
        return uri();
    }

    public String uri() {
        return this.uri;
    }

    public QueryStringDecoder(String str, boolean z10) {
        this(str, HttpConstants.DEFAULT_CHARSET, z10);
    }

    public static String decodeComponent(String str, Charset charset) {
        return str == null ? "" : decodeComponent(str, 0, str.length(), charset, false);
    }

    public QueryStringDecoder(String str, Charset charset) {
        this(str, charset, true);
    }

    public QueryStringDecoder(String str, Charset charset, boolean z10) {
        this(str, charset, z10, 1024);
    }

    private static String decodeComponent(String str, int i3, int i10, Charset charset, boolean z10) {
        int i11 = i10 - i3;
        if (i11 <= 0) {
            return "";
        }
        int i12 = i3;
        while (true) {
            if (i12 >= i10) {
                i12 = -1;
                break;
            }
            char cCharAt = str.charAt(i12);
            if (cCharAt == '%' || (cCharAt == '+' && !z10)) {
                break;
            }
            i12++;
        }
        if (i12 == -1) {
            return str.substring(i3, i10);
        }
        CharsetDecoder charsetDecoderDecoder = CharsetUtil.decoder(charset);
        int i13 = (i10 - i12) / 3;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i13);
        CharBuffer charBufferAllocate = CharBuffer.allocate(i13);
        StringBuilder sb2 = new StringBuilder(i11);
        sb2.append((CharSequence) str, i3, i12);
        while (i12 < i10) {
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 != '%') {
                if (cCharAt2 == '+' && !z10) {
                    cCharAt2 = ' ';
                }
                sb2.append(cCharAt2);
            } else {
                byteBufferAllocate.clear();
                while (true) {
                    int i14 = i12 + 3;
                    if (i14 <= i10) {
                        byteBufferAllocate.put(StringUtil.decodeHexByte(str, i12 + 1));
                        if (i14 >= i10 || str.charAt(i14) != '%') {
                            break;
                        }
                        i12 = i14;
                    } else {
                        throw new IllegalArgumentException(d.d(i12, "unterminated escape sequence at index ", " of: ", str));
                    }
                }
                i12 += 2;
                byteBufferAllocate.flip();
                charBufferAllocate.clear();
                CoderResult coderResultDecode = charsetDecoderDecoder.reset().decode(byteBufferAllocate, charBufferAllocate, true);
                try {
                    if (!coderResultDecode.isUnderflow()) {
                        coderResultDecode.throwException();
                    }
                    CoderResult coderResultFlush = charsetDecoderDecoder.flush(charBufferAllocate);
                    if (!coderResultFlush.isUnderflow()) {
                        coderResultFlush.throwException();
                    }
                    sb2.append(charBufferAllocate.flip());
                } catch (CharacterCodingException e10) {
                    throw new IllegalStateException(e10);
                }
            }
            i12++;
        }
        return sb2.toString();
    }

    public QueryStringDecoder(String str, Charset charset, boolean z10, int i3) {
        this.uri = (String) ObjectUtil.checkNotNull(str, "uri");
        this.charset = (Charset) ObjectUtil.checkNotNull(charset, "charset");
        this.maxParams = ObjectUtil.checkPositive(i3, "maxParams");
        this.pathEndIdx = z10 ? -1 : 0;
    }

    public QueryStringDecoder(URI uri) {
        this(uri, HttpConstants.DEFAULT_CHARSET);
    }

    public QueryStringDecoder(URI uri, Charset charset) {
        this(uri, charset, 1024);
    }

    public QueryStringDecoder(URI uri, Charset charset, int i3) {
        String rawPath = uri.getRawPath();
        rawPath = rawPath == null ? "" : rawPath;
        String rawQuery = uri.getRawQuery();
        this.uri = rawQuery == null ? rawPath : o.g('?', rawPath, rawQuery);
        this.charset = (Charset) ObjectUtil.checkNotNull(charset, "charset");
        this.maxParams = ObjectUtil.checkPositive(i3, "maxParams");
        this.pathEndIdx = rawPath.length();
    }
}
