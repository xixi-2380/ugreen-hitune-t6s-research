package io.netty.handler.codec.dns;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.util.CharsetUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class DefaultDnsRecordDecoder implements DnsRecordDecoder {
    static final String ROOT = ".";

    public static String decodeName(ByteBuf byteBuf) {
        int iWriterIndex = byteBuf.writerIndex();
        int i3 = byteBuf.readableBytes();
        if (i3 == 0) {
            return ".";
        }
        StringBuilder sb2 = new StringBuilder(i3 << 1);
        int i10 = 0;
        int i11 = -1;
        while (byteBuf.isReadable()) {
            short unsignedByte = byteBuf.readUnsignedByte();
            if ((unsignedByte & 192) != 192) {
                if (unsignedByte == 0) {
                    break;
                }
                if (!byteBuf.isReadable(unsignedByte)) {
                    throw new CorruptedFrameException("truncated label in a name");
                }
                sb2.append(byteBuf.toString(byteBuf.readerIndex(), unsignedByte, CharsetUtil.UTF_8));
                sb2.append('.');
                byteBuf.skipBytes(unsignedByte);
            } else {
                if (i11 == -1) {
                    i11 = byteBuf.readerIndex() + 1;
                }
                if (!byteBuf.isReadable()) {
                    throw new CorruptedFrameException("truncated pointer in a name");
                }
                int unsignedByte2 = ((unsignedByte & 63) << 8) | byteBuf.readUnsignedByte();
                if (unsignedByte2 >= iWriterIndex) {
                    throw new CorruptedFrameException("name has an out-of-range pointer");
                }
                byteBuf.readerIndex(unsignedByte2);
                i10 += 2;
                if (i10 >= iWriterIndex) {
                    throw new CorruptedFrameException("name contains a loop.");
                }
            }
        }
        if (i11 != -1) {
            byteBuf.readerIndex(i11);
        }
        if (sb2.length() == 0) {
            return ".";
        }
        if (sb2.charAt(sb2.length() - 1) != '.') {
            sb2.append('.');
        }
        return sb2.toString();
    }

    public String decodeName0(ByteBuf byteBuf) {
        return decodeName(byteBuf);
    }

    @Override // io.netty.handler.codec.dns.DnsRecordDecoder
    public final DnsQuestion decodeQuestion(ByteBuf byteBuf) throws Exception {
        return new DefaultDnsQuestion(decodeName(byteBuf), DnsRecordType.valueOf(byteBuf.readUnsignedShort()), byteBuf.readUnsignedShort());
    }

    @Override // io.netty.handler.codec.dns.DnsRecordDecoder
    public final <T extends DnsRecord> T decodeRecord(ByteBuf byteBuf) throws Exception {
        int i3 = byteBuf.readerIndex();
        String strDecodeName = decodeName(byteBuf);
        int iWriterIndex = byteBuf.writerIndex();
        if (iWriterIndex - i3 < 10) {
            byteBuf.readerIndex(i3);
            return null;
        }
        DnsRecordType dnsRecordTypeValueOf = DnsRecordType.valueOf(byteBuf.readUnsignedShort());
        int unsignedShort = byteBuf.readUnsignedShort();
        long unsignedInt = byteBuf.readUnsignedInt();
        int unsignedShort2 = byteBuf.readUnsignedShort();
        int i10 = byteBuf.readerIndex();
        if (iWriterIndex - i10 < unsignedShort2) {
            byteBuf.readerIndex(i3);
            return null;
        }
        T t3 = (T) decodeRecord(strDecodeName, dnsRecordTypeValueOf, unsignedShort, unsignedInt, byteBuf, i10, unsignedShort2);
        byteBuf.readerIndex(i10 + unsignedShort2);
        return t3;
    }

    public DnsRecord decodeRecord(String str, DnsRecordType dnsRecordType, int i3, long j, ByteBuf byteBuf, int i10, int i11) throws Exception {
        if (dnsRecordType == DnsRecordType.PTR) {
            return new DefaultDnsPtrRecord(str, i3, j, decodeName0(byteBuf.duplicate().setIndex(i10, i11 + i10)));
        }
        return new DefaultDnsRawRecord(str, dnsRecordType, i3, j, byteBuf.retainedDuplicate().setIndex(i10, i11 + i10));
    }
}
