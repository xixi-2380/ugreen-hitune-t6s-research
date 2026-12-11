package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class SocksCommonUtils {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final SocksRequest UNKNOWN_SOCKS_REQUEST = new UnknownSocksRequest();
    public static final SocksResponse UNKNOWN_SOCKS_RESPONSE = new UnknownSocksResponse();
    private static final char ipv6hextetSeparator = ':';

    private SocksCommonUtils() {
    }

    private static void appendHextet(StringBuilder sb2, byte[] bArr, int i3) {
        StringUtil.toHexString(sb2, bArr, i3 << 1, 2);
    }

    public static String ipv6toStr(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(39);
        ipv6toStr(sb2, bArr, 0, 8);
        return sb2.toString();
    }

    public static String readUsAscii(ByteBuf byteBuf, int i3) {
        String string = byteBuf.toString(byteBuf.readerIndex(), i3, CharsetUtil.US_ASCII);
        byteBuf.skipBytes(i3);
        return string;
    }

    private static void ipv6toStr(StringBuilder sb2, byte[] bArr, int i3, int i10) {
        int i11 = i10 - 1;
        while (i3 < i11) {
            appendHextet(sb2, bArr, i3);
            sb2.append(ipv6hextetSeparator);
            i3++;
        }
        appendHextet(sb2, bArr, i3);
    }
}
