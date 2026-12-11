package okhttp3.internal;

import D0.c;
import java.io.EOFException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.p;
import kotlin.jvm.internal.h;
import kotlin.text.Regex;
import kotlin.text.q;
import kotlin.text.x;
import okhttp3.internal.idn.IdnaMappingTableInstanceKt;
import okhttp3.internal.idn.Punycode;
import okio.Buffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001a0\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\nH\u0000\u001a\"\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0000\u001a\u0012\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\bH\u0000\u001a\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0003H\u0002\u001a\n\u0010\u0013\u001a\u00020\u0006*\u00020\b\u001a\f\u0010\u0014\u001a\u00020\u0006*\u00020\bH\u0000\u001a\f\u0010\u0015\u001a\u00020\u0006*\u00020\bH\u0000\u001a\u000e\u0010\u0016\u001a\u0004\u0018\u00010\b*\u00020\bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"VERIFY_AS_IP_ADDRESS", "Lkotlin/text/Regex;", "canonicalizeInetAddress", "", "address", "decodeIpv4Suffix", "", "input", "", "pos", "", "limit", "addressOffset", "decodeIpv6", "idnToAscii", "host", "inet4AddressToAscii", "inet6AddressToAscii", "isMappedIpv4Address", "canParseAsIpAddress", "containsInvalidHostnameAsciiCodes", "containsInvalidLabelLengths", "toCanonicalHost", "okhttp"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class _HostnamesCommonKt {
    private static final Regex VERIFY_AS_IP_ADDRESS = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    public static final boolean canParseAsIpAddress(String str) {
        h.g(str, "<this>");
        return VERIFY_AS_IP_ADDRESS.matches(str);
    }

    public static final byte[] canonicalizeInetAddress(byte[] address) {
        h.g(address, "address");
        return isMappedIpv4Address(address) ? p.L0(address, p000a.a.D0(12, 16)) : address;
    }

    public static final boolean containsInvalidHostnameAsciiCodes(String str) {
        h.g(str, "<this>");
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (h.i(cCharAt, 31) <= 0 || h.i(cCharAt, 127) >= 0 || q.K0(" #%/:?@[\\]", cCharAt, 0, 6) != -1) {
                return true;
            }
        }
        return false;
    }

    public static final boolean containsInvalidLabelLengths(String str) {
        h.g(str, "<this>");
        int length = str.length();
        if (1 <= length && length < 254) {
            int i3 = 0;
            while (true) {
                int iK0 = q.K0(str, '.', i3, 4);
                int length2 = iK0 == -1 ? str.length() - i3 : iK0 - i3;
                if (1 <= length2 && length2 < 64) {
                    if (iK0 == -1 || iK0 == str.length() - 1) {
                        break;
                    }
                    i3 = iK0 + 1;
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean decodeIpv4Suffix(String input, int i3, int i10, byte[] address, int i11) {
        h.g(input, "input");
        h.g(address, "address");
        int i12 = i11;
        while (i3 < i10) {
            if (i12 == address.length) {
                return false;
            }
            if (i12 != i11) {
                if (input.charAt(i3) != '.') {
                    return false;
                }
                i3++;
            }
            int i13 = i3;
            int i14 = 0;
            while (i13 < i10) {
                char cCharAt = input.charAt(i13);
                if (h.i(cCharAt, 48) < 0 || h.i(cCharAt, 57) > 0) {
                    break;
                }
                if ((i14 == 0 && i3 != i13) || (i14 = ((i14 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i13++;
            }
            if (i13 - i3 == 0) {
                return false;
            }
            address[i12] = (byte) i14;
            i12++;
            i3 = i13;
        }
        return i12 == i11 + 4;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c A[LOOP:1: B:28:0x0050->B:31:0x005c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x0062 A[EDGE_INSN: B:52:0x0062->B:32:0x0062 BREAK  A[LOOP:1: B:28:0x0050->B:31:0x005c], SYNTHETIC] */
    public static final byte[] decodeIpv6(String input, int i3, int i10) {
        int i11;
        int i12;
        int hexDigit;
        h.g(input, "input");
        byte[] bArr = new byte[16];
        int i13 = 0;
        int i14 = -1;
        int i15 = -1;
        while (i3 < i10) {
            if (i13 == 16) {
                return null;
            }
            int i16 = i3 + 2;
            if (i16 <= i10 && x.u0(i3, input, "::", false)) {
                if (i14 != -1) {
                    return null;
                }
                i13 += 2;
                i14 = i13;
                if (i16 == i10) {
                    break;
                }
                i15 = i16;
                i11 = 0;
                i3 = i15;
                while (i3 < i10) {
                    hexDigit = _UtilCommonKt.parseHexDigit(input.charAt(i3));
                    if (hexDigit != -1) {
                        break;
                        break;
                    }
                    i11 = (i11 << 4) + hexDigit;
                    i3++;
                }
                i12 = i3 - i15;
                return i12 == 0 ? null : null;
            }
            if (i13 != 0) {
                if (!x.u0(i3, input, ":", false)) {
                    if (!x.u0(i3, input, ".", false) || !decodeIpv4Suffix(input, i15, i10, bArr, i13 - 2)) {
                        return null;
                    }
                    i13 += 2;
                    break;
                }
                i3++;
            }
            i15 = i3;
            i11 = 0;
            i3 = i15;
            while (i3 < i10) {
                hexDigit = _UtilCommonKt.parseHexDigit(input.charAt(i3));
                if (hexDigit != -1) {
                    break;
                }
                i11 = (i11 << 4) + hexDigit;
                i3++;
            }
            i12 = i3 - i15;
            if (i12 == 0 && i12 <= 4) {
                int i17 = i13 + 1;
                bArr[i13] = (byte) ((i11 >>> 8) & 255);
                i13 += 2;
                bArr[i17] = (byte) (i11 & 255);
            }
        }
        if (i13 != 16) {
            if (i14 == -1) {
                return null;
            }
            p.g0(bArr, 16 - (i13 - i14), i14, bArr, i13);
            Arrays.fill(bArr, i14, (16 - i13) + i14, (byte) 0);
        }
        return bArr;
    }

    public static final String idnToAscii(String host) throws EOFException {
        h.g(host, "host");
        Buffer bufferWriteUtf8 = new Buffer().writeUtf8(host);
        Buffer buffer = new Buffer();
        while (!bufferWriteUtf8.exhausted()) {
            if (!IdnaMappingTableInstanceKt.getIDNA_MAPPING_TABLE().map(bufferWriteUtf8.readUtf8CodePoint(), buffer)) {
                return null;
            }
        }
        bufferWriteUtf8.writeUtf8(_NormalizeJvmKt.normalizeNfc(buffer.readUtf8()));
        Punycode punycode = Punycode.INSTANCE;
        String strDecode = punycode.decode(bufferWriteUtf8.readUtf8());
        if (strDecode != null && strDecode.equals(_NormalizeJvmKt.normalizeNfc(strDecode))) {
            return punycode.encode(strDecode);
        }
        return null;
    }

    public static final String inet4AddressToAscii(byte[] address) {
        h.g(address, "address");
        if (address.length == 4) {
            return new Buffer().writeDecimalLong(_UtilCommonKt.and(address[0], 255)).writeByte(46).writeDecimalLong(_UtilCommonKt.and(address[1], 255)).writeByte(46).writeDecimalLong(_UtilCommonKt.and(address[2], 255)).writeByte(46).writeDecimalLong(_UtilCommonKt.and(address[3], 255)).readUtf8();
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static final String inet6AddressToAscii(byte[] address) {
        h.g(address, "address");
        int i3 = -1;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i11 < address.length) {
            int i13 = i11;
            while (i13 < 16 && address[i13] == 0 && address[i13 + 1] == 0) {
                i13 += 2;
            }
            int i14 = i13 - i11;
            if (i14 > i12 && i14 >= 4) {
                i3 = i11;
                i12 = i14;
            }
            i11 = i13 + 2;
        }
        Buffer buffer = new Buffer();
        while (i10 < address.length) {
            if (i10 == i3) {
                buffer.writeByte(58);
                i10 += i12;
                if (i10 == 16) {
                    buffer.writeByte(58);
                }
            } else {
                if (i10 > 0) {
                    buffer.writeByte(58);
                }
                buffer.writeHexadecimalUnsignedLong((_UtilCommonKt.and(address[i10], 255) << 8) | _UtilCommonKt.and(address[i10 + 1], 255));
                i10 += 2;
            }
        }
        return buffer.readUtf8();
    }

    private static final boolean isMappedIpv4Address(byte[] bArr) {
        if (bArr.length != 16) {
            return false;
        }
        for (int i3 = 0; i3 < 10; i3++) {
            if (bArr[i3] != 0) {
                return false;
            }
        }
        return bArr[10] == -1 && bArr[11] == -1;
    }

    public static final String toCanonicalHost(String str) {
        h.g(str, "<this>");
        if (q.z0(str, ":", false)) {
            byte[] bArrDecodeIpv6 = (x.v0(str, "[", false) && x.m0(str, "]", false)) ? decodeIpv6(str, 1, str.length() - 1) : decodeIpv6(str, 0, str.length());
            if (bArrDecodeIpv6 != null) {
                byte[] bArrCanonicalizeInetAddress = canonicalizeInetAddress(bArrDecodeIpv6);
                if (bArrCanonicalizeInetAddress.length == 16) {
                    return inet6AddressToAscii(bArrCanonicalizeInetAddress);
                }
                if (bArrCanonicalizeInetAddress.length == 4) {
                    return inet4AddressToAscii(bArrCanonicalizeInetAddress);
                }
                throw new AssertionError(c.h('\'', "Invalid IPv6 address: '", str));
            }
        } else {
            String strIdnToAscii = idnToAscii(str);
            if (strIdnToAscii != null && strIdnToAscii.length() != 0 && !containsInvalidHostnameAsciiCodes(strIdnToAscii) && !containsInvalidLabelLengths(strIdnToAscii)) {
                return strIdnToAscii;
            }
        }
        return null;
    }
}
