package io.netty.resolver.dns;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.handler.codec.dns.DnsRawRecord;
import io.netty.handler.codec.dns.DnsRecord;
import java.net.IDN;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class DnsAddressDecoder {
    private static final int INADDRSZ4 = 4;
    private static final int INADDRSZ6 = 16;

    private DnsAddressDecoder() {
    }

    public static InetAddress decodeAddress(DnsRecord dnsRecord, String str, boolean z10) {
        if (!(dnsRecord instanceof DnsRawRecord)) {
            return null;
        }
        ByteBuf byteBufContent = ((ByteBufHolder) dnsRecord).content();
        int i3 = byteBufContent.readableBytes();
        if (i3 != 4 && i3 != 16) {
            return null;
        }
        byte[] bArr = new byte[i3];
        byteBufContent.getBytes(byteBufContent.readerIndex(), bArr);
        if (z10) {
            try {
                str = IDN.toUnicode(str);
            } catch (UnknownHostException e10) {
                throw new Error(e10);
            }
        }
        return InetAddress.getByAddress(str, bArr);
    }
}
