package okhttp3.internal.idn;

import com.facebook.hermes.intl.Constants;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import kotlin.text.x;
import okio.Buffer;
import okio.ByteString;
import org.apache.commons.codec.language.Soundex;
import p000a.a;
import p119ic.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001c\u001a\u00020\bJ(\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001c\u001a\u00020\bJ(\u0010#\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020!H\u0002J\"\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0%*\u00020\b2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0002J\u001c\u0010&\u001a\u00020\u001a*\u00020\b2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u0018\u0010\u0013\u001a\u00020\f*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006'"}, d2 = {"Lokhttp3/internal/idn/Punycode;", "", "()V", "PREFIX", "Lokio/ByteString;", "getPREFIX", "()Lokio/ByteString;", "PREFIX_STRING", "", "getPREFIX_STRING", "()Ljava/lang/String;", Constants.SENSITIVITY_BASE, "", "damp", "initial_bias", "initial_n", "skew", "tmax", "tmin", "punycodeDigit", "getPunycodeDigit", "(I)I", "adapt", "delta", "numpoints", "first", "", "decode", "string", "decodeLabel", "pos", "limit", "result", "Lokio/Buffer;", "encode", "encodeLabel", "codePoints", "", "requiresEncode", "okhttp"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Punycode {
    private static final int base = 36;
    private static final int damp = 700;
    private static final int initial_bias = 72;
    private static final int initial_n = 128;
    private static final int skew = 38;
    private static final int tmax = 26;
    private static final int tmin = 1;
    public static final Punycode INSTANCE = new Punycode();
    private static final String PREFIX_STRING = "xn--";
    private static final ByteString PREFIX = ByteString.INSTANCE.encodeUtf8("xn--");

    private Punycode() {
    }

    private final int adapt(int delta, int numpoints, boolean first) {
        int i3 = first ? delta / 700 : delta / 2;
        int i10 = (i3 / numpoints) + i3;
        int i11 = 0;
        while (i10 > 455) {
            i10 /= 35;
            i11 += 36;
        }
        return ((i10 * 36) / (i10 + 38)) + i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [char] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    private final List<Integer> codePoints(String str, int i3, int i10) {
        ArrayList arrayList = new ArrayList();
        while (i3 < i10) {
            int iCharAt = str.charAt(i3);
            if (55296 <= iCharAt && iCharAt < 57344) {
                int i11 = i3 + 1;
                char cCharAt = i11 < i10 ? str.charAt(i11) : (char) 0;
                if (Character.isLowSurrogate(iCharAt) || !Character.isLowSurrogate(cCharAt)) {
                    iCharAt = 63;
                } else {
                    iCharAt = DataUtil.SIZE_64K + (((iCharAt & 1023) << 10) | (cCharAt & 1023));
                    i3 = i11;
                }
            }
            arrayList.add(Integer.valueOf(iCharAt));
            i3++;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean decodeLabel(String string, int pos, int limit, Buffer result) {
        int i3;
        int i10;
        int i11;
        int i12;
        int i13 = 1;
        if (!x.p0(pos, 0, 4, string, PREFIX_STRING, true)) {
            result.writeUtf8(string, pos, limit);
            return true;
        }
        int i14 = pos + 4;
        ArrayList arrayList = new ArrayList();
        int iP0 = q.P0(string, Soundex.SILENT_MARKER, limit, 4);
        char c = '0';
        char c10 = '[';
        char c11 = '{';
        if (iP0 >= i14) {
            while (i14 < iP0) {
                int i15 = i14 + 1;
                char cCharAt = string.charAt(i14);
                if (('a' > cCharAt || cCharAt >= '{') && (('A' > cCharAt || cCharAt >= '[') && (('0' > cCharAt || cCharAt >= ':') && cCharAt != '-'))) {
                    return false;
                }
                arrayList.add(Integer.valueOf(cCharAt));
                i14 = i15;
            }
            i14++;
        }
        int i16 = 128;
        int iAdapt = initial_bias;
        int i17 = 0;
        while (i14 < limit) {
            int i18 = i13;
            g gVarV0 = a.v0(36, a.D0(36, Integer.MAX_VALUE));
            int i19 = gVarV0.f31153a;
            int i20 = gVarV0.f31154b;
            int i21 = gVarV0.c;
            if ((i21 <= 0 || i19 > i20) && (i21 >= 0 || i20 > i19)) {
                i3 = i17;
            } else {
                i3 = i17;
                int i22 = i18;
                while (true) {
                    if (i14 != limit) {
                        i10 = i14 + 1;
                        char cCharAt2 = string.charAt(i14);
                        if ('a' <= cCharAt2 && cCharAt2 < c11) {
                            i11 = cCharAt2 - 'a';
                        } else if ('A' <= cCharAt2 && cCharAt2 < c10) {
                            i11 = cCharAt2 - 'A';
                        } else if (c <= cCharAt2 && cCharAt2 < ':') {
                            i11 = cCharAt2 - 22;
                        }
                        int i23 = i22;
                        int i24 = i11 * i23;
                        int i25 = i3;
                        if (i25 <= Integer.MAX_VALUE - i24) {
                            i3 = i25 + i24;
                            if (i19 <= iAdapt) {
                                i12 = i18;
                            } else {
                                i12 = i19 >= iAdapt + 26 ? 26 : i19 - iAdapt;
                            }
                            if (i11 < i12) {
                                break;
                            }
                            int i26 = 36 - i12;
                            if (i23 <= Integer.MAX_VALUE / i26) {
                                i22 = i23 * i26;
                                if (i19 == i20) {
                                    break;
                                }
                                i19 += i21;
                                i14 = i10;
                                c = '0';
                                c10 = '[';
                                c11 = '{';
                            }
                        }
                    }
                    return false;
                }
                i14 = i10;
            }
            iAdapt = adapt(i3 - i17, arrayList.size() + 1, i17 == 0 ? i18 : false);
            int size = i3 / (arrayList.size() + 1);
            if (i16 > Integer.MAX_VALUE - size) {
                return false;
            }
            i16 += size;
            int size2 = i3 % (arrayList.size() + 1);
            if (i16 > 1114111) {
                return false;
            }
            arrayList.add(size2, Integer.valueOf(i16));
            i17 = size2 + 1;
            i13 = i18;
            c = '0';
            c10 = '[';
            c11 = '{';
        }
        boolean z10 = i13;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            result.writeUtf8CodePoint(((Number) it.next()).intValue());
        }
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean encodeLabel(String string, int pos, int limit, Buffer result) {
        int i3;
        int i10;
        int i11;
        int i12 = 1;
        if (!requiresEncode(string, pos, limit)) {
            result.writeUtf8(string, pos, limit);
            return true;
        }
        result.write(PREFIX);
        List<Integer> listCodePoints = codePoints(string, pos, limit);
        Iterator<Integer> it = listCodePoints.iterator();
        int i13 = 0;
        while (true) {
            i3 = 128;
            if (!it.hasNext()) {
                break;
            }
            int iIntValue = it.next().intValue();
            if (iIntValue < 128) {
                result.writeByte(iIntValue);
                i13++;
            }
        }
        if (i13 > 0) {
            result.writeByte(45);
        }
        int iAdapt = initial_bias;
        int i14 = 0;
        int i15 = i13;
        while (i15 < listCodePoints.size()) {
            Iterator<T> it2 = listCodePoints.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it2.next();
            if (it2.hasNext()) {
                int iIntValue2 = ((Number) next).intValue();
                if (iIntValue2 < i3) {
                    iIntValue2 = Integer.MAX_VALUE;
                }
                do {
                    Object next2 = it2.next();
                    int iIntValue3 = ((Number) next2).intValue();
                    if (iIntValue3 < i3) {
                        iIntValue3 = Integer.MAX_VALUE;
                    }
                    if (iIntValue2 > iIntValue3) {
                        next = next2;
                        iIntValue2 = iIntValue3;
                    }
                } while (it2.hasNext());
            }
            int iIntValue4 = ((Number) next).intValue();
            int i16 = (i15 + 1) * (iIntValue4 - i3);
            if (i14 <= Integer.MAX_VALUE - i16) {
                int i17 = i14 + i16;
                Iterator<Integer> it3 = listCodePoints.iterator();
                while (it3.hasNext()) {
                    int iIntValue5 = it3.next().intValue();
                    if (iIntValue5 < iIntValue4) {
                        if (i17 != Integer.MAX_VALUE) {
                            i17++;
                        }
                    } else if (iIntValue5 == iIntValue4) {
                        g gVarV0 = a.v0(36, a.D0(36, Integer.MAX_VALUE));
                        int i18 = gVarV0.f31153a;
                        int i19 = gVarV0.f31154b;
                        int i20 = gVarV0.c;
                        if ((i20 > 0 && i18 <= i19) || (i20 < 0 && i19 <= i18)) {
                            i11 = i17;
                            while (true) {
                                if (i18 <= iAdapt) {
                                    i10 = i12;
                                } else {
                                    i10 = i12;
                                    i12 = i18 >= iAdapt + 26 ? 26 : i18 - iAdapt;
                                }
                                if (i11 < i12) {
                                    break;
                                }
                                int i21 = i11 - i12;
                                int i22 = 36 - i12;
                                result.writeByte(getPunycodeDigit((i21 % i22) + i12));
                                i11 = i21 / i22;
                                if (i18 == i19) {
                                    break;
                                }
                                i18 += i20;
                                i12 = i10;
                            }
                        } else {
                            i10 = i12;
                            i11 = i17;
                        }
                        result.writeByte(getPunycodeDigit(i11));
                        int i23 = i15 + 1;
                        iAdapt = adapt(i17, i23, i15 == i13 ? i10 : false);
                        i15 = i23;
                        i17 = 0;
                        i12 = i10;
                    }
                }
                i14 = i17 + 1;
                i3 = iIntValue4 + 1;
            }
            return false;
        }
        return i12;
    }

    private final int getPunycodeDigit(int i3) {
        if (i3 < 26) {
            return i3 + 97;
        }
        if (i3 < 36) {
            return i3 + 22;
        }
        throw new IllegalStateException(("unexpected digit: " + i3).toString());
    }

    private final boolean requiresEncode(String str, int i3, int i10) {
        while (i3 < i10) {
            if (str.charAt(i3) >= 128) {
                return true;
            }
            i3++;
        }
        return false;
    }

    public final String decode(String string) {
        int iK0;
        h.g(string, "string");
        int length = string.length();
        Buffer buffer = new Buffer();
        for (int i3 = 0; i3 < length; i3 = iK0 + 1) {
            iK0 = q.K0(string, '.', i3, 4);
            if (iK0 == -1) {
                iK0 = length;
            }
            if (!decodeLabel(string, i3, iK0, buffer)) {
                return null;
            }
            if (iK0 >= length) {
                break;
            }
            buffer.writeByte(46);
        }
        return buffer.readUtf8();
    }

    public final String encode(String string) {
        int iK0;
        h.g(string, "string");
        int length = string.length();
        Buffer buffer = new Buffer();
        for (int i3 = 0; i3 < length; i3 = iK0 + 1) {
            iK0 = q.K0(string, '.', i3, 4);
            if (iK0 == -1) {
                iK0 = length;
            }
            if (!encodeLabel(string, i3, iK0, buffer)) {
                return null;
            }
            if (iK0 >= length) {
                break;
            }
            buffer.writeByte(46);
        }
        return buffer.readUtf8();
    }

    public final ByteString getPREFIX() {
        return PREFIX;
    }

    public final String getPREFIX_STRING() {
        return PREFIX_STRING;
    }
}
