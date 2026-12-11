package io.netty.handler.codec.xml;

import androidx.compose.foundation.text.o;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.TooLongFrameException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class XmlFrameDecoder extends ByteToMessageDecoder {
    private final int maxFrameLength;

    public XmlFrameDecoder(int i3) {
        if (i3 < 1) {
            throw new IllegalArgumentException("maxFrameLength must be a positive int");
        }
        this.maxFrameLength = i3;
    }

    private static ByteBuf extractFrame(ByteBuf byteBuf, int i3, int i10) {
        return byteBuf.copy(i3, i10);
    }

    private void fail(long j) {
        if (j <= 0) {
            throw new TooLongFrameException(o.p(new StringBuilder("frame length exceeds "), this.maxFrameLength, " - discarding"));
        }
        throw new TooLongFrameException("frame length exceeds " + this.maxFrameLength + ": " + j + " - discarded");
    }

    private static boolean isCDATABlockStart(ByteBuf byteBuf, int i3) {
        return i3 < byteBuf.writerIndex() + (-8) && byteBuf.getByte(i3 + 2) == 91 && byteBuf.getByte(i3 + 3) == 67 && byteBuf.getByte(i3 + 4) == 68 && byteBuf.getByte(i3 + 5) == 65 && byteBuf.getByte(i3 + 6) == 84 && byteBuf.getByte(i3 + 7) == 65 && byteBuf.getByte(i3 + 8) == 91;
    }

    private static boolean isCommentBlockStart(ByteBuf byteBuf, int i3) {
        return i3 < byteBuf.writerIndex() + (-3) && byteBuf.getByte(i3 + 2) == 45 && byteBuf.getByte(i3 + 3) == 45;
    }

    private static boolean isValidStartCharForXmlElement(byte b10) {
        if (b10 < 97 || b10 > 122) {
            return (b10 >= 65 && b10 <= 90) || b10 == 58 || b10 == 95;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0087  */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        long j;
        int i3;
        int i10;
        int iWriterIndex = byteBuf.writerIndex();
        if (iWriterIndex > this.maxFrameLength) {
            byteBuf.skipBytes(byteBuf.readableBytes());
            fail(iWriterIndex);
            return;
        }
        int i11 = byteBuf.readerIndex();
        boolean z10 = false;
        int i12 = 0;
        boolean z11 = false;
        long j2 = 0;
        int i13 = 0;
        boolean z12 = false;
        while (true) {
            if (i11 >= iWriterIndex) {
                j = 0;
                break;
            }
            byte b10 = byteBuf.getByte(i11);
            if (!z10 && Character.isWhitespace(b10)) {
                i12++;
            } else {
                if (!z10 && b10 != 60) {
                    fail(channelHandlerContext);
                    byteBuf.skipBytes(byteBuf.readableBytes());
                    return;
                }
                j = 0;
                if (!z11 && b10 == 60) {
                    int i14 = iWriterIndex - 1;
                    if (i11 < i14) {
                        byte b11 = byteBuf.getByte(i11 + 1);
                        if (b11 == 47) {
                            for (int i15 = i11 + 2; i15 <= i14; i15++) {
                                if (byteBuf.getByte(i15) == 62) {
                                    j2--;
                                    break;
                                }
                            }
                        } else if (isValidStartCharForXmlElement(b11)) {
                            j2++;
                            z12 = true;
                        } else if (b11 == 33) {
                            if (isCommentBlockStart(byteBuf, i11)) {
                                j2++;
                            } else if (isCDATABlockStart(byteBuf, i11)) {
                                j2++;
                                z11 = true;
                            }
                        } else if (b11 == 63) {
                            j2++;
                        }
                    }
                    z10 = true;
                } else if (z11 || b10 != 47) {
                    if (b10 == 62) {
                        i13 = i11 + 1;
                        int i16 = i11 - 1;
                        if (i16 > -1) {
                            byte b12 = byteBuf.getByte(i16);
                            if (z11) {
                                if (b12 == 93 && (i3 = i11 - 2) > -1 && byteBuf.getByte(i3) == 93) {
                                    j2--;
                                    z11 = false;
                                }
                            } else if (b12 == 63 || (b12 == 45 && (i10 = i11 - 2) > -1 && byteBuf.getByte(i10) == 45)) {
                                j2--;
                            }
                        }
                        if (z12 && j2 == 0) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else if (i11 < iWriterIndex - 1 && byteBuf.getByte(i11 + 1) == 62) {
                    j2--;
                }
            }
            i11++;
        }
        int i17 = byteBuf.readerIndex();
        int i18 = i13 - i17;
        if (j2 != j || i18 <= 0) {
            return;
        }
        if (i17 + i18 >= iWriterIndex) {
            i18 = byteBuf.readableBytes();
        }
        ByteBuf byteBufExtractFrame = extractFrame(byteBuf, i17 + i12, i18 - i12);
        byteBuf.skipBytes(i18);
        list.add(byteBufExtractFrame);
    }

    private static void fail(ChannelHandlerContext channelHandlerContext) {
        channelHandlerContext.fireExceptionCaught((Throwable) new CorruptedFrameException("frame contains content before the xml starts"));
    }
}
