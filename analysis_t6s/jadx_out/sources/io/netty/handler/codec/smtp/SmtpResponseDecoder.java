package io.netty.handler.codec.smtp;

import androidx.compose.foundation.text.o;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.LineBasedFrameDecoder;
import io.netty.util.CharsetUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class SmtpResponseDecoder extends LineBasedFrameDecoder {
    private List<CharSequence> details;

    public SmtpResponseDecoder(int i3) {
        super(i3);
    }

    private static DecoderException newDecoderException(ByteBuf byteBuf, int i3, int i10) {
        return new DecoderException(o.t(new StringBuilder("Received invalid line: '"), byteBuf.toString(i3, i10, CharsetUtil.US_ASCII), '\''));
    }

    private static int parseCode(ByteBuf byteBuf) {
        return (parseNumber(byteBuf.readByte()) * 100) + (parseNumber(byteBuf.readByte()) * 10) + parseNumber(byteBuf.readByte());
    }

    private static int parseNumber(byte b10) {
        return Character.digit((char) b10, 10);
    }

    @Override // io.netty.handler.codec.LineBasedFrameDecoder
    public SmtpResponse decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Exception {
        ByteBuf byteBuf2 = (ByteBuf) super.decode(channelHandlerContext, byteBuf);
        if (byteBuf2 == null) {
            return null;
        }
        try {
            int i3 = byteBuf2.readableBytes();
            int i10 = byteBuf2.readerIndex();
            if (i3 < 3) {
                throw newDecoderException(byteBuf, i10, i3);
            }
            int code = parseCode(byteBuf2);
            byte b10 = byteBuf2.readByte();
            String string = byteBuf2.isReadable() ? byteBuf2.toString(CharsetUtil.US_ASCII) : null;
            List listSingletonList = this.details;
            if (b10 == 32) {
                this.details = null;
                if (listSingletonList == null) {
                    listSingletonList = string == null ? Collections.EMPTY_LIST : Collections.singletonList(string);
                } else if (string != null) {
                    listSingletonList.add(string);
                }
                DefaultSmtpResponse defaultSmtpResponse = new DefaultSmtpResponse(code, (List<CharSequence>) listSingletonList);
                byteBuf2.release();
                return defaultSmtpResponse;
            }
            if (b10 != 45) {
                throw newDecoderException(byteBuf, i10, i3);
            }
            if (string != null) {
                if (listSingletonList == null) {
                    listSingletonList = new ArrayList(4);
                    this.details = listSingletonList;
                }
                listSingletonList.add(string);
            }
            byteBuf2.release();
            return null;
        } catch (Throwable th) {
            byteBuf2.release();
            throw th;
        }
    }
}
