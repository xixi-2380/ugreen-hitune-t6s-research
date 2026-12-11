package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.util.AsciiString;
import io.netty.util.CharsetUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class HttpHeadersEncoder {
    private static final int COLON_AND_SPACE_SHORT = 14880;

    private HttpHeadersEncoder() {
    }

    public static void encoderHeader(CharSequence charSequence, CharSequence charSequence2, ByteBuf byteBuf) {
        int length = charSequence.length();
        int length2 = charSequence2.length();
        byteBuf.ensureWritable(length + length2 + 4);
        int iWriterIndex = byteBuf.writerIndex();
        writeAscii(byteBuf, iWriterIndex, charSequence);
        int i3 = iWriterIndex + length;
        ByteBufUtil.setShortBE(byteBuf, i3, COLON_AND_SPACE_SHORT);
        int i10 = i3 + 2;
        writeAscii(byteBuf, i10, charSequence2);
        int i11 = i10 + length2;
        ByteBufUtil.setShortBE(byteBuf, i11, 3338);
        byteBuf.writerIndex(i11 + 2);
    }

    private static void writeAscii(ByteBuf byteBuf, int i3, CharSequence charSequence) {
        if (charSequence instanceof AsciiString) {
            ByteBufUtil.copy((AsciiString) charSequence, 0, byteBuf, i3, charSequence.length());
        } else {
            byteBuf.setCharSequence(i3, charSequence, CharsetUtil.US_ASCII);
        }
    }
}
