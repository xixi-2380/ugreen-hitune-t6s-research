package io.netty.handler.codec.json;

import D0.c;
import androidx.compose.foundation.text.o;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.TooLongFrameException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class JsonObjectDecoder extends ByteToMessageDecoder {
    private static final int ST_CORRUPTED = -1;
    private static final int ST_DECODING_ARRAY_STREAM = 2;
    private static final int ST_DECODING_NORMAL = 1;
    private static final int ST_INIT = 0;
    private int idx;
    private boolean insideString;
    private int lastReaderIndex;
    private final int maxObjectLength;
    private int openBraces;
    private int state;
    private final boolean streamArrayElements;

    public JsonObjectDecoder() {
        this(1048576);
    }

    private void decodeByte(byte b10, ByteBuf byteBuf, int i3) {
        if ((b10 == 123 || b10 == 91) && !this.insideString) {
            this.openBraces++;
            return;
        }
        if ((b10 == 125 || b10 == 93) && !this.insideString) {
            this.openBraces--;
            return;
        }
        if (b10 == 34) {
            if (!this.insideString) {
                this.insideString = true;
                return;
            }
            int i10 = 0;
            for (int i11 = i3 - 1; i11 >= 0 && byteBuf.getByte(i11) == 92; i11--) {
                i10++;
            }
            if (i10 % 2 == 0) {
                this.insideString = false;
            }
        }
    }

    private void initDecoding(byte b10) {
        this.openBraces = 1;
        if (b10 == 91 && this.streamArrayElements) {
            this.state = 2;
        } else {
            this.state = 1;
        }
    }

    private void reset() {
        this.insideString = false;
        this.state = 0;
        this.openBraces = 0;
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        int i3;
        if (this.state == -1) {
            byteBuf.skipBytes(byteBuf.readableBytes());
            return;
        }
        if (this.idx > byteBuf.readerIndex() && this.lastReaderIndex != byteBuf.readerIndex()) {
            this.idx = byteBuf.readerIndex();
            if (this.state == 2) {
                this.insideString = false;
                this.openBraces = 1;
            }
        }
        int i10 = this.idx;
        int iWriterIndex = byteBuf.writerIndex();
        if (iWriterIndex > this.maxObjectLength) {
            byteBuf.skipBytes(byteBuf.readableBytes());
            reset();
            throw new TooLongFrameException(o.q(new StringBuilder("object length exceeds "), this.maxObjectLength, ": ", iWriterIndex, " bytes discarded"));
        }
        while (i10 < iWriterIndex) {
            byte b10 = byteBuf.getByte(i10);
            int i11 = this.state;
            if (i11 == 1) {
                decodeByte(b10, byteBuf, i10);
                if (this.openBraces == 0) {
                    int i12 = i10 + 1;
                    ByteBuf byteBufExtractObject = extractObject(channelHandlerContext, byteBuf, byteBuf.readerIndex(), i12 - byteBuf.readerIndex());
                    if (byteBufExtractObject != null) {
                        list.add(byteBufExtractObject);
                    }
                    byteBuf.readerIndex(i12);
                    reset();
                }
            } else if (i11 == 2) {
                decodeByte(b10, byteBuf, i10);
                if (!this.insideString && (((i3 = this.openBraces) == 1 && b10 == 44) || (i3 == 0 && b10 == 93))) {
                    for (int i13 = byteBuf.readerIndex(); Character.isWhitespace(byteBuf.getByte(i13)); i13++) {
                        byteBuf.skipBytes(1);
                    }
                    int i14 = i10 - 1;
                    while (i14 >= byteBuf.readerIndex() && Character.isWhitespace(byteBuf.getByte(i14))) {
                        i14--;
                    }
                    ByteBuf byteBufExtractObject2 = extractObject(channelHandlerContext, byteBuf, byteBuf.readerIndex(), (i14 + 1) - byteBuf.readerIndex());
                    if (byteBufExtractObject2 != null) {
                        list.add(byteBufExtractObject2);
                    }
                    byteBuf.readerIndex(i10 + 1);
                    if (b10 == 93) {
                        reset();
                    }
                }
            } else if (b10 == 123 || b10 == 91) {
                initDecoding(b10);
                if (this.state == 2) {
                    byteBuf.skipBytes(1);
                }
            } else {
                if (!Character.isWhitespace(b10)) {
                    this.state = -1;
                    StringBuilder sbP = c.p(i10, "invalid JSON received at byte position ", ": ");
                    sbP.append(ByteBufUtil.hexDump(byteBuf));
                    throw new CorruptedFrameException(sbP.toString());
                }
                byteBuf.skipBytes(1);
            }
            i10++;
        }
        if (byteBuf.readableBytes() == 0) {
            this.idx = 0;
        } else {
            this.idx = i10;
        }
        this.lastReaderIndex = byteBuf.readerIndex();
    }

    public ByteBuf extractObject(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, int i3, int i10) {
        return byteBuf.retainedSlice(i3, i10);
    }

    public JsonObjectDecoder(int i3) {
        this(i3, false);
    }

    public JsonObjectDecoder(boolean z10) {
        this(1048576, z10);
    }

    public JsonObjectDecoder(int i3, boolean z10) {
        if (i3 >= 1) {
            this.maxObjectLength = i3;
            this.streamArrayElements = z10;
            return;
        }
        throw new IllegalArgumentException("maxObjectLength must be a positive int");
    }
}
