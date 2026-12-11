package io.netty.handler.codec.dns;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.socket.DatagramPacket;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.MessageToMessageDecoder;
import io.netty.util.internal.ObjectUtil;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@ChannelHandler.Sharable
public class DatagramDnsResponseDecoder extends MessageToMessageDecoder<DatagramPacket> {
    private final DnsRecordDecoder recordDecoder;

    public DatagramDnsResponseDecoder() {
        this(DnsRecordDecoder.DEFAULT);
    }

    private void decodeQuestions(DnsResponse dnsResponse, ByteBuf byteBuf, int i3) throws Exception {
        while (i3 > 0) {
            dnsResponse.addRecord(DnsSection.QUESTION, (DnsRecord) this.recordDecoder.decodeQuestion(byteBuf));
            i3--;
        }
    }

    private void decodeRecords(DnsResponse dnsResponse, DnsSection dnsSection, ByteBuf byteBuf, int i3) throws Exception {
        while (i3 > 0) {
            DnsRecord dnsRecordDecodeRecord = this.recordDecoder.decodeRecord(byteBuf);
            if (dnsRecordDecodeRecord == null) {
                return;
            }
            dnsResponse.addRecord(dnsSection, dnsRecordDecodeRecord);
            i3--;
        }
    }

    private static DnsResponse newResponse(DatagramPacket datagramPacket, ByteBuf byteBuf) {
        int unsignedShort = byteBuf.readUnsignedShort();
        int unsignedShort2 = byteBuf.readUnsignedShort();
        if ((unsignedShort2 >> 15) == 0) {
            throw new CorruptedFrameException("not a response");
        }
        DatagramDnsResponse datagramDnsResponse = new DatagramDnsResponse(datagramPacket.sender(), datagramPacket.recipient(), unsignedShort, DnsOpCode.valueOf((byte) ((unsignedShort2 >> 11) & 15)), DnsResponseCode.valueOf((byte) (unsignedShort2 & 15)));
        datagramDnsResponse.setRecursionDesired(((unsignedShort2 >> 8) & 1) == 1);
        datagramDnsResponse.setAuthoritativeAnswer(((unsignedShort2 >> 10) & 1) == 1);
        datagramDnsResponse.setTruncated(((unsignedShort2 >> 9) & 1) == 1);
        datagramDnsResponse.setRecursionAvailable(((unsignedShort2 >> 7) & 1) == 1);
        datagramDnsResponse.setZ((unsignedShort2 >> 4) & 7);
        return datagramDnsResponse;
    }

    @Override // io.netty.handler.codec.MessageToMessageDecoder
    public /* bridge */ /* synthetic */ void decode(ChannelHandlerContext channelHandlerContext, DatagramPacket datagramPacket, List list) throws Exception {
        decode2(channelHandlerContext, datagramPacket, (List<Object>) list);
    }

    public DatagramDnsResponseDecoder(DnsRecordDecoder dnsRecordDecoder) {
        this.recordDecoder = (DnsRecordDecoder) ObjectUtil.checkNotNull(dnsRecordDecoder, "recordDecoder");
    }

    /* JADX INFO: renamed from: decode, reason: avoid collision after fix types in other method */
    public void decode2(ChannelHandlerContext channelHandlerContext, DatagramPacket datagramPacket, List<Object> list) throws Exception {
        ByteBuf byteBufContent = datagramPacket.content();
        DnsResponse dnsResponseNewResponse = newResponse(datagramPacket, byteBufContent);
        try {
            int unsignedShort = byteBufContent.readUnsignedShort();
            int unsignedShort2 = byteBufContent.readUnsignedShort();
            int unsignedShort3 = byteBufContent.readUnsignedShort();
            int unsignedShort4 = byteBufContent.readUnsignedShort();
            decodeQuestions(dnsResponseNewResponse, byteBufContent, unsignedShort);
            decodeRecords(dnsResponseNewResponse, DnsSection.ANSWER, byteBufContent, unsignedShort2);
            decodeRecords(dnsResponseNewResponse, DnsSection.AUTHORITY, byteBufContent, unsignedShort3);
            decodeRecords(dnsResponseNewResponse, DnsSection.ADDITIONAL, byteBufContent, unsignedShort4);
            list.add(dnsResponseNewResponse);
        } catch (Throwable th) {
            dnsResponseNewResponse.release();
            throw th;
        }
    }
}
