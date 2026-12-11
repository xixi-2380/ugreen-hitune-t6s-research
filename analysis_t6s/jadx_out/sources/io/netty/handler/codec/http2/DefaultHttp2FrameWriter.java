package io.netty.handler.codec.http2;

import D0.c;
import androidx.compose.foundation.text.o;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.collection.CharObjectMap;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class DefaultHttp2FrameWriter implements Http2FrameWriter, Http2FrameSizePolicy, Http2FrameWriter.Configuration {
    private static final String STREAM_DEPENDENCY = "Stream Dependency";
    private static final String STREAM_ID = "Stream ID";
    private static final ByteBuf ZERO_BUFFER = Unpooled.unreleasableBuffer(Unpooled.directBuffer(255).writeZero(255)).asReadOnly();
    private final Http2HeadersEncoder headersEncoder;
    private int maxFrameSize;

    public DefaultHttp2FrameWriter() {
        this(new DefaultHttp2HeadersEncoder());
    }

    private static int paddingBytes(int i3) {
        return i3 - 1;
    }

    private static void verifyErrorCode(long j) {
        if (j < 0 || j > 4294967295L) {
            throw new IllegalArgumentException(o.i(j, "Invalid errorCode: "));
        }
    }

    private static void verifyPingPayload(ByteBuf byteBuf) {
        if (byteBuf == null || byteBuf.readableBytes() != 8) {
            throw new IllegalArgumentException("Opaque data must be 8 bytes");
        }
    }

    private static void verifyStreamId(int i3, String str) {
        if (i3 <= 0) {
            throw new IllegalArgumentException(o.m(str, " must be > 0"));
        }
    }

    private static void verifyStreamOrConnectionId(int i3, String str) {
        if (i3 < 0) {
            throw new IllegalArgumentException(o.m(str, " must be >= 0"));
        }
    }

    private static void verifyWeight(short s10) {
        if (s10 < 1 || s10 > 256) {
            throw new IllegalArgumentException(B.b(s10, "Invalid weight: "));
        }
    }

    private static void verifyWindowSizeIncrement(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("WindowSizeIncrement must be >= 0");
        }
    }

    private ChannelFuture writeContinuationFrames(ChannelHandlerContext channelHandlerContext, int i3, ByteBuf byteBuf, int i10, Http2CodecUtil.SimpleChannelPromiseAggregator simpleChannelPromiseAggregator) {
        Http2Flags http2FlagsPaddingPresent = new Http2Flags().paddingPresent(i10 > 0);
        int i11 = this.maxFrameSize - i10;
        if (i11 <= 0) {
            return simpleChannelPromiseAggregator.setFailure((Throwable) new IllegalArgumentException(o.p(c.p(i10, "Padding [", "] is too large for max frame size ["), this.maxFrameSize, "]")));
        }
        if (byteBuf.isReadable()) {
            int iMin = Math.min(byteBuf.readableBytes(), i11) + i10;
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(10);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, iMin, (byte) 9, http2FlagsPaddingPresent, i3);
            writePaddingLength(byteBufBuffer, i10);
            do {
                int iMin2 = Math.min(byteBuf.readableBytes(), i11);
                ByteBuf retainedSlice = byteBuf.readRetainedSlice(iMin2);
                int i12 = iMin2 + i10;
                if (byteBuf.isReadable()) {
                    channelHandlerContext.write(byteBufBuffer.retain(), simpleChannelPromiseAggregator.newPromise());
                } else {
                    http2FlagsPaddingPresent = http2FlagsPaddingPresent.endOfHeaders(true);
                    byteBufBuffer.release();
                    byteBufBuffer = channelHandlerContext.alloc().buffer(10);
                    Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, i12, (byte) 9, http2FlagsPaddingPresent, i3);
                    writePaddingLength(byteBufBuffer, i10);
                    channelHandlerContext.write(byteBufBuffer, simpleChannelPromiseAggregator.newPromise());
                }
                channelHandlerContext.write(retainedSlice, simpleChannelPromiseAggregator.newPromise());
                if (paddingBytes(i10) > 0) {
                    channelHandlerContext.write(ZERO_BUFFER.slice(0, paddingBytes(i10)), simpleChannelPromiseAggregator.newPromise());
                }
            } while (byteBuf.isReadable());
        }
        return simpleChannelPromiseAggregator;
    }

    private ChannelFuture writeHeadersInternal(ChannelHandlerContext channelHandlerContext, int i3, Http2Headers http2Headers, int i10, boolean z10, boolean z11, int i11, short s10, boolean z12, ChannelPromise channelPromise) {
        Http2CodecUtil.SimpleChannelPromiseAggregator simpleChannelPromiseAggregator;
        Http2CodecUtil.SimpleChannelPromiseAggregator simpleChannelPromiseAggregator2 = new Http2CodecUtil.SimpleChannelPromiseAggregator(channelPromise, channelHandlerContext.channel(), channelHandlerContext.executor());
        ByteBuf byteBufBuffer = null;
        try {
            try {
                verifyStreamId(i3, STREAM_ID);
                if (z11) {
                    verifyStreamOrConnectionId(i11, STREAM_DEPENDENCY);
                    Http2CodecUtil.verifyPadding(i10);
                    verifyWeight(s10);
                }
                byteBufBuffer = channelHandlerContext.alloc().buffer();
                this.headersEncoder.encodeHeaders(i3, http2Headers, byteBufBuffer);
                Http2Flags http2FlagsPaddingPresent = new Http2Flags().endOfStream(z10).priorityPresent(z11).paddingPresent(i10 > 0);
                int numPriorityBytes = http2FlagsPaddingPresent.getNumPriorityBytes() + i10;
                ByteBuf retainedSlice = byteBufBuffer.readRetainedSlice(Math.min(byteBufBuffer.readableBytes(), this.maxFrameSize - numPriorityBytes));
                http2FlagsPaddingPresent.endOfHeaders(!byteBufBuffer.isReadable());
                int i12 = retainedSlice.readableBytes() + numPriorityBytes;
                ByteBuf byteBufBuffer2 = channelHandlerContext.alloc().buffer(15);
                Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer2, i12, (byte) 1, http2FlagsPaddingPresent, i3);
                writePaddingLength(byteBufBuffer2, i10);
                if (z11) {
                    byteBufBuffer2.writeInt(z12 ? (int) (((long) i11) | 2147483648L) : i11);
                    byteBufBuffer2.writeByte(s10 - 1);
                }
                channelHandlerContext.write(byteBufBuffer2, simpleChannelPromiseAggregator2.newPromise());
                channelHandlerContext.write(retainedSlice, simpleChannelPromiseAggregator2.newPromise());
                if (paddingBytes(i10) > 0) {
                    channelHandlerContext.write(ZERO_BUFFER.slice(0, paddingBytes(i10)), simpleChannelPromiseAggregator2.newPromise());
                }
                if (http2FlagsPaddingPresent.endOfHeaders()) {
                    simpleChannelPromiseAggregator = simpleChannelPromiseAggregator2;
                } else {
                    try {
                        writeContinuationFrames(channelHandlerContext, i3, byteBufBuffer, i10, simpleChannelPromiseAggregator2);
                        simpleChannelPromiseAggregator = simpleChannelPromiseAggregator2;
                    } catch (Http2Exception e10) {
                        e = e10;
                        byteBufBuffer = byteBufBuffer;
                        simpleChannelPromiseAggregator = simpleChannelPromiseAggregator2;
                        simpleChannelPromiseAggregator.setFailure((Throwable) e);
                        if (byteBufBuffer != null) {
                        }
                        return simpleChannelPromiseAggregator.doneAllocatingPromises();
                    } catch (Throwable th) {
                        th = th;
                        byteBufBuffer = byteBufBuffer;
                        simpleChannelPromiseAggregator = simpleChannelPromiseAggregator2;
                        simpleChannelPromiseAggregator.setFailure(th);
                        simpleChannelPromiseAggregator.doneAllocatingPromises();
                        PlatformDependent.throwException(th);
                        if (byteBufBuffer != null) {
                        }
                        return simpleChannelPromiseAggregator.doneAllocatingPromises();
                    }
                }
            } catch (Throwable th2) {
                if (byteBufBuffer != null) {
                    byteBufBuffer.release();
                }
                throw th2;
            }
        } catch (Http2Exception e11) {
            e = e11;
            simpleChannelPromiseAggregator = simpleChannelPromiseAggregator2;
        } catch (Throwable th3) {
            th = th3;
            simpleChannelPromiseAggregator = simpleChannelPromiseAggregator2;
        }
        byteBufBuffer.release();
        return simpleChannelPromiseAggregator.doneAllocatingPromises();
    }

    private static void writePaddingLength(ByteBuf byteBuf, int i3) {
        if (i3 > 0) {
            byteBuf.writeByte(i3 - 1);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter.Configuration
    public Http2HeadersEncoder.Configuration headersConfiguration() {
        return this.headersEncoder.configuration();
    }

    @Override // io.netty.handler.codec.http2.Http2FrameSizePolicy
    public void maxFrameSize(int i3) throws Http2Exception {
        if (!Http2CodecUtil.isMaxFrameSizeValid(i3)) {
            throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Invalid MAX_FRAME_SIZE specified in sent settings: %d", Integer.valueOf(i3));
        }
        this.maxFrameSize = i3;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0102  */
    /* JADX WARN: Code duplicated, block: B:46:0x0108  */
    /* JADX WARN: Code duplicated, block: B:47:0x0109  */
    /* JADX WARN: Code duplicated, block: B:50:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0120 A[Catch: all -> 0x0132, TRY_LEAVE, TryCatch #0 {all -> 0x0132, blocks: (B:38:0x00db, B:44:0x0103, B:48:0x010a, B:51:0x0120, B:58:0x0136, B:59:0x0141, B:61:0x0147), top: B:76:0x00db }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0136 A[Catch: all -> 0x0132, TRY_ENTER, TryCatch #0 {all -> 0x0132, blocks: (B:38:0x00db, B:44:0x0103, B:48:0x010a, B:51:0x0120, B:58:0x0136, B:59:0x0141, B:61:0x0147), top: B:76:0x00db }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0147 A[Catch: all -> 0x0132, TRY_LEAVE, TryCatch #0 {all -> 0x0132, blocks: (B:38:0x00db, B:44:0x0103, B:48:0x010a, B:51:0x0120, B:58:0x0136, B:59:0x0141, B:61:0x0147), top: B:76:0x00db }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0163  */
    /* JADX WARN: Code duplicated, block: B:82:0x0168 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // io.netty.handler.codec.http2.Http2DataWriter
    public ChannelFuture writeData(ChannelHandlerContext channelHandlerContext, int i3, ByteBuf byteBuf, int i10, boolean z10, ChannelPromise channelPromise) {
        Throwable th;
        ByteBuf byteBuf2;
        ByteBuf byteBufBuffer;
        ByteBuf byteBufSlice;
        ByteBuf byteBuf3;
        int i11;
        int i12;
        int iMin;
        boolean z11;
        int iMin2;
        boolean z12;
        int i13;
        ByteBuf byteBuf4 = byteBuf;
        Http2CodecUtil.SimpleChannelPromiseAggregator simpleChannelPromiseAggregator = new Http2CodecUtil.SimpleChannelPromiseAggregator(channelPromise, channelHandlerContext.channel(), channelHandlerContext.executor());
        try {
            verifyStreamId(i3, STREAM_ID);
            Http2CodecUtil.verifyPadding(i10);
            int i14 = byteBuf4.readableBytes();
            Http2Flags http2Flags = new Http2Flags();
            http2Flags.endOfStream(false);
            http2Flags.paddingPresent(false);
            if (i14 > this.maxFrameSize) {
                byteBufBuffer = channelHandlerContext.alloc().buffer(9);
                try {
                    Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, this.maxFrameSize, (byte) 0, http2Flags, i3);
                    do {
                        channelHandlerContext.write(byteBufBuffer.retainedSlice(), simpleChannelPromiseAggregator.newPromise());
                        channelHandlerContext.write(byteBuf4.readRetainedSlice(this.maxFrameSize), simpleChannelPromiseAggregator.newPromise());
                        i13 = this.maxFrameSize;
                        i14 -= i13;
                    } while (i14 > i13);
                } catch (Throwable th2) {
                    th = th2;
                    byteBuf2 = byteBufBuffer;
                    if (byteBuf2 != null) {
                        byteBuf2.release();
                    }
                    if (byteBuf4 != null) {
                        try {
                            byteBuf4.release();
                        } finally {
                            simpleChannelPromiseAggregator.setFailure(th);
                            simpleChannelPromiseAggregator.doneAllocatingPromises();
                        }
                    }
                    return simpleChannelPromiseAggregator;
                }
            } else {
                byteBufBuffer = null;
            }
            try {
                if (i10 == 0) {
                    if (byteBufBuffer != null) {
                        byteBufBuffer.release();
                    }
                    ByteBuf byteBufBuffer2 = channelHandlerContext.alloc().buffer(9);
                    http2Flags.endOfStream(z10);
                    Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer2, i14, (byte) 0, http2Flags, i3);
                    channelHandlerContext.write(byteBufBuffer2, simpleChannelPromiseAggregator.newPromise());
                    channelHandlerContext.write(byteBuf4.readSlice(i14), simpleChannelPromiseAggregator.newPromise());
                } else {
                    int i15 = this.maxFrameSize;
                    if (i14 != i15) {
                        if (byteBufBuffer != null) {
                            byteBufBuffer.release();
                            i11 = i14;
                            byteBuf3 = null;
                        } else {
                            byteBuf3 = byteBufBuffer;
                        }
                        i12 = i10;
                        while (true) {
                            try {
                                iMin = Math.min(i11, this.maxFrameSize);
                                z11 = true;
                                iMin2 = Math.min(i12, Math.max(0, (this.maxFrameSize - 1) - iMin));
                                i12 -= iMin2;
                                i11 -= iMin;
                                ByteBuf byteBufBuffer3 = channelHandlerContext.alloc().buffer(10);
                                if (!z10 && i11 == 0 && i12 == 0) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                http2Flags.endOfStream(z12);
                                if (iMin2 > 0) {
                                    z11 = false;
                                }
                                http2Flags.paddingPresent(z11);
                                Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer3, iMin2 + iMin, (byte) 0, http2Flags, i3);
                                writePaddingLength(byteBufBuffer3, iMin2);
                                channelHandlerContext.write(byteBufBuffer3, simpleChannelPromiseAggregator.newPromise());
                                if (iMin != 0) {
                                    if (i11 == 0) {
                                        try {
                                            channelHandlerContext.write(byteBuf4.readSlice(iMin), simpleChannelPromiseAggregator.newPromise());
                                            byteBuf4 = null;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            byteBuf2 = byteBuf3;
                                            byteBuf4 = null;
                                            if (byteBuf2 != null) {
                                                byteBuf2.release();
                                            }
                                            if (byteBuf4 != null) {
                                                byteBuf4.release();
                                            }
                                            return simpleChannelPromiseAggregator;
                                        }
                                    } else {
                                        channelHandlerContext.write(byteBuf4.readRetainedSlice(iMin), simpleChannelPromiseAggregator.newPromise());
                                    }
                                }
                                if (paddingBytes(iMin2) > 0) {
                                    channelHandlerContext.write(ZERO_BUFFER.slice(0, paddingBytes(iMin2)), simpleChannelPromiseAggregator.newPromise());
                                }
                                if (i11 != 0 && i12 == 0) {
                                    break;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                byteBuf2 = byteBuf3;
                                if (byteBuf2 != null) {
                                    byteBuf2.release();
                                }
                                if (byteBuf4 != null) {
                                    byteBuf4.release();
                                }
                                return simpleChannelPromiseAggregator;
                            }
                        }
                    } else {
                        i14 -= i15;
                        if (byteBufBuffer == null) {
                            byteBufSlice = channelHandlerContext.alloc().buffer(9);
                            Http2CodecUtil.writeFrameHeaderInternal(byteBufSlice, this.maxFrameSize, (byte) 0, http2Flags, i3);
                        } else {
                            byteBufSlice = byteBufBuffer.slice();
                            byteBufBuffer = null;
                        }
                        channelHandlerContext.write(byteBufSlice, simpleChannelPromiseAggregator.newPromise());
                        channelHandlerContext.write(byteBuf4.readSlice(this.maxFrameSize), simpleChannelPromiseAggregator.newPromise());
                        byteBuf3 = byteBufBuffer;
                        byteBuf4 = null;
                    }
                    i11 = i14;
                    i12 = i10;
                    while (true) {
                        iMin = Math.min(i11, this.maxFrameSize);
                        z11 = true;
                        iMin2 = Math.min(i12, Math.max(0, (this.maxFrameSize - 1) - iMin));
                        i12 -= iMin2;
                        i11 -= iMin;
                        ByteBuf byteBufBuffer4 = channelHandlerContext.alloc().buffer(10);
                        if (!z10) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        http2Flags.endOfStream(z12);
                        if (iMin2 > 0) {
                            z11 = false;
                        }
                        http2Flags.paddingPresent(z11);
                        Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer4, iMin2 + iMin, (byte) 0, http2Flags, i3);
                        writePaddingLength(byteBufBuffer4, iMin2);
                        channelHandlerContext.write(byteBufBuffer4, simpleChannelPromiseAggregator.newPromise());
                        if (iMin != 0) {
                            if (i11 == 0) {
                                channelHandlerContext.write(byteBuf4.readSlice(iMin), simpleChannelPromiseAggregator.newPromise());
                                byteBuf4 = null;
                            } else {
                                channelHandlerContext.write(byteBuf4.readRetainedSlice(iMin), simpleChannelPromiseAggregator.newPromise());
                            }
                        }
                        if (paddingBytes(iMin2) > 0) {
                            channelHandlerContext.write(ZERO_BUFFER.slice(0, paddingBytes(iMin2)), simpleChannelPromiseAggregator.newPromise());
                        }
                        if (i11 != 0) {
                        }
                    }
                }
                return simpleChannelPromiseAggregator.doneAllocatingPromises();
            } catch (Throwable th5) {
                th = th5;
                byteBuf2 = byteBufBuffer;
            }
        } catch (Throwable th6) {
            th = th6;
            byteBuf2 = null;
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeFrame(ChannelHandlerContext channelHandlerContext, byte b10, int i3, Http2Flags http2Flags, ByteBuf byteBuf, ChannelPromise channelPromise) {
        Http2CodecUtil.SimpleChannelPromiseAggregator simpleChannelPromiseAggregator = new Http2CodecUtil.SimpleChannelPromiseAggregator(channelPromise, channelHandlerContext.channel(), channelHandlerContext.executor());
        try {
            verifyStreamOrConnectionId(i3, STREAM_ID);
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(9);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, byteBuf.readableBytes(), b10, http2Flags, i3);
            channelHandlerContext.write(byteBufBuffer, simpleChannelPromiseAggregator.newPromise());
            try {
                channelHandlerContext.write(byteBuf, simpleChannelPromiseAggregator.newPromise());
            } catch (Throwable th) {
                simpleChannelPromiseAggregator.setFailure(th);
            }
            return simpleChannelPromiseAggregator.doneAllocatingPromises();
        } catch (Throwable th2) {
            try {
                byteBuf.release();
                return simpleChannelPromiseAggregator;
            } finally {
                simpleChannelPromiseAggregator.setFailure(th2);
                simpleChannelPromiseAggregator.doneAllocatingPromises();
            }
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeGoAway(ChannelHandlerContext channelHandlerContext, int i3, long j, ByteBuf byteBuf, ChannelPromise channelPromise) {
        Http2CodecUtil.SimpleChannelPromiseAggregator simpleChannelPromiseAggregator = new Http2CodecUtil.SimpleChannelPromiseAggregator(channelPromise, channelHandlerContext.channel(), channelHandlerContext.executor());
        try {
            verifyStreamOrConnectionId(i3, "Last Stream ID");
            verifyErrorCode(j);
            int i10 = byteBuf.readableBytes() + 8;
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(17);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, i10, (byte) 7, new Http2Flags(), 0);
            byteBufBuffer.writeInt(i3);
            byteBufBuffer.writeInt((int) j);
            channelHandlerContext.write(byteBufBuffer, simpleChannelPromiseAggregator.newPromise());
            try {
                channelHandlerContext.write(byteBuf, simpleChannelPromiseAggregator.newPromise());
            } catch (Throwable th) {
                simpleChannelPromiseAggregator.setFailure(th);
            }
            return simpleChannelPromiseAggregator.doneAllocatingPromises();
        } catch (Throwable th2) {
            try {
                byteBuf.release();
                return simpleChannelPromiseAggregator;
            } finally {
                simpleChannelPromiseAggregator.setFailure(th2);
                simpleChannelPromiseAggregator.doneAllocatingPromises();
            }
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeHeaders(ChannelHandlerContext channelHandlerContext, int i3, Http2Headers http2Headers, int i10, boolean z10, ChannelPromise channelPromise) {
        return writeHeadersInternal(channelHandlerContext, i3, http2Headers, i10, z10, false, 0, (short) 0, false, channelPromise);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writePing(ChannelHandlerContext channelHandlerContext, boolean z10, long j, ChannelPromise channelPromise) {
        Http2Flags http2FlagsAck = z10 ? new Http2Flags().ack(true) : new Http2Flags();
        ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(17);
        Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, 8, (byte) 6, http2FlagsAck, 0);
        byteBufBuffer.writeLong(j);
        return channelHandlerContext.write(byteBufBuffer, channelPromise);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writePriority(ChannelHandlerContext channelHandlerContext, int i3, int i10, short s10, boolean z10, ChannelPromise channelPromise) {
        try {
            verifyStreamId(i3, STREAM_ID);
            verifyStreamId(i10, STREAM_DEPENDENCY);
            verifyWeight(s10);
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(14);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, 5, (byte) 2, new Http2Flags(), i3);
            if (z10) {
                i10 = (int) (((long) i10) | 2147483648L);
            }
            byteBufBuffer.writeInt(i10);
            byteBufBuffer.writeByte(s10 - 1);
            return channelHandlerContext.write(byteBufBuffer, channelPromise);
        } catch (Throwable th) {
            return channelPromise.setFailure(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c3 A[PHI: r1
  0x00c3: PHI (r1v9 io.netty.buffer.ByteBuf) = (r1v7 io.netty.buffer.ByteBuf), (r1v10 io.netty.buffer.ByteBuf) binds: [B:32:0x00c1, B:37:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writePushPromise(ChannelHandlerContext channelHandlerContext, int i3, int i10, Http2Headers http2Headers, int i11, ChannelPromise channelPromise) {
        Throwable th;
        Http2Exception http2Exception;
        ByteBuf byteBuf;
        Http2CodecUtil.SimpleChannelPromiseAggregator simpleChannelPromiseAggregator = new Http2CodecUtil.SimpleChannelPromiseAggregator(channelPromise, channelHandlerContext.channel(), channelHandlerContext.executor());
        ByteBuf byteBufBuffer = null;
        try {
            try {
                verifyStreamId(i3, STREAM_ID);
                verifyStreamId(i10, "Promised Stream ID");
                Http2CodecUtil.verifyPadding(i11);
                byteBufBuffer = channelHandlerContext.alloc().buffer();
                try {
                    this.headersEncoder.encodeHeaders(i3, http2Headers, byteBufBuffer);
                    Http2Flags http2FlagsPaddingPresent = new Http2Flags().paddingPresent(i11 > 0);
                    int i12 = i11 + 4;
                    ByteBuf retainedSlice = byteBufBuffer.readRetainedSlice(Math.min(byteBufBuffer.readableBytes(), this.maxFrameSize - i12));
                    http2FlagsPaddingPresent.endOfHeaders(true ^ byteBufBuffer.isReadable());
                    int i13 = retainedSlice.readableBytes() + i12;
                    ByteBuf byteBufBuffer2 = channelHandlerContext.alloc().buffer(14);
                    Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer2, i13, (byte) 5, http2FlagsPaddingPresent, i3);
                    writePaddingLength(byteBufBuffer2, i11);
                    byteBufBuffer2.writeInt(i10);
                    channelHandlerContext.write(byteBufBuffer2, simpleChannelPromiseAggregator.newPromise());
                    channelHandlerContext.write(retainedSlice, simpleChannelPromiseAggregator.newPromise());
                    if (paddingBytes(i11) > 0) {
                        channelHandlerContext.write(ZERO_BUFFER.slice(0, paddingBytes(i11)), simpleChannelPromiseAggregator.newPromise());
                    }
                    if (http2FlagsPaddingPresent.endOfHeaders()) {
                        byteBuf = byteBufBuffer;
                    } else {
                        byteBuf = byteBufBuffer;
                        try {
                            writeContinuationFrames(channelHandlerContext, i3, byteBuf, i11, simpleChannelPromiseAggregator);
                        } catch (Http2Exception e10) {
                            http2Exception = e10;
                            byteBufBuffer = byteBuf;
                            simpleChannelPromiseAggregator.setFailure((Throwable) http2Exception);
                            if (byteBufBuffer != null) {
                                byteBufBuffer.release();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            byteBufBuffer = byteBuf;
                            simpleChannelPromiseAggregator.setFailure(th);
                            simpleChannelPromiseAggregator.doneAllocatingPromises();
                            PlatformDependent.throwException(th);
                            if (byteBufBuffer != null) {
                                byteBufBuffer.release();
                            }
                        }
                    }
                    byteBuf.release();
                } catch (Http2Exception e11) {
                    e = e11;
                    http2Exception = e;
                    simpleChannelPromiseAggregator.setFailure((Throwable) http2Exception);
                    if (byteBufBuffer != null) {
                        byteBufBuffer.release();
                    }
                    return simpleChannelPromiseAggregator.doneAllocatingPromises();
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    simpleChannelPromiseAggregator.setFailure(th);
                    simpleChannelPromiseAggregator.doneAllocatingPromises();
                    PlatformDependent.throwException(th);
                    if (byteBufBuffer != null) {
                        byteBufBuffer.release();
                    }
                    return simpleChannelPromiseAggregator.doneAllocatingPromises();
                }
            } catch (Throwable th4) {
                if (byteBufBuffer == null) {
                    throw th4;
                }
                byteBufBuffer.release();
                throw th4;
            }
        } catch (Http2Exception e12) {
            e = e12;
        } catch (Throwable th5) {
            th = th5;
        }
        return simpleChannelPromiseAggregator.doneAllocatingPromises();
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeRstStream(ChannelHandlerContext channelHandlerContext, int i3, long j, ChannelPromise channelPromise) {
        try {
            verifyStreamId(i3, STREAM_ID);
            verifyErrorCode(j);
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(13);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, 4, (byte) 3, new Http2Flags(), i3);
            byteBufBuffer.writeInt((int) j);
            return channelHandlerContext.write(byteBufBuffer, channelPromise);
        } catch (Throwable th) {
            return channelPromise.setFailure(th);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeSettings(ChannelHandlerContext channelHandlerContext, Http2Settings http2Settings, ChannelPromise channelPromise) {
        try {
            ObjectUtil.checkNotNull(http2Settings, "settings");
            int size = http2Settings.size() * 6;
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer((http2Settings.size() * 6) + 9);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, size, (byte) 4, new Http2Flags(), 0);
            for (CharObjectMap.PrimitiveEntry<Long> primitiveEntry : http2Settings.entries()) {
                byteBufBuffer.writeChar(primitiveEntry.key());
                byteBufBuffer.writeInt(primitiveEntry.value().intValue());
            }
            return channelHandlerContext.write(byteBufBuffer, channelPromise);
        } catch (Throwable th) {
            return channelPromise.setFailure(th);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeSettingsAck(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        try {
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(9);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, 0, (byte) 4, new Http2Flags().ack(true), 0);
            return channelHandlerContext.write(byteBufBuffer, channelPromise);
        } catch (Throwable th) {
            return channelPromise.setFailure(th);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeWindowUpdate(ChannelHandlerContext channelHandlerContext, int i3, int i10, ChannelPromise channelPromise) {
        try {
            verifyStreamOrConnectionId(i3, STREAM_ID);
            verifyWindowSizeIncrement(i10);
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(13);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, 4, (byte) 8, new Http2Flags(), i3);
            byteBufBuffer.writeInt(i10);
            return channelHandlerContext.write(byteBufBuffer, channelPromise);
        } catch (Throwable th) {
            return channelPromise.setFailure(th);
        }
    }

    public DefaultHttp2FrameWriter(Http2HeadersEncoder.SensitivityDetector sensitivityDetector) {
        this(new DefaultHttp2HeadersEncoder(sensitivityDetector));
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeHeaders(ChannelHandlerContext channelHandlerContext, int i3, Http2Headers http2Headers, int i10, short s10, boolean z10, int i11, boolean z11, ChannelPromise channelPromise) {
        return writeHeadersInternal(channelHandlerContext, i3, http2Headers, i11, z11, true, i10, s10, z10, channelPromise);
    }

    public DefaultHttp2FrameWriter(Http2HeadersEncoder.SensitivityDetector sensitivityDetector, boolean z10) {
        this(new DefaultHttp2HeadersEncoder(sensitivityDetector, z10));
    }

    public DefaultHttp2FrameWriter(Http2HeadersEncoder http2HeadersEncoder) {
        this.headersEncoder = http2HeadersEncoder;
        this.maxFrameSize = 16384;
    }

    @Override // io.netty.handler.codec.http2.Http2FrameSizePolicy
    public int maxFrameSize() {
        return this.maxFrameSize;
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public Http2FrameWriter.Configuration configuration() {
        return this;
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter.Configuration
    public Http2FrameSizePolicy frameSizePolicy() {
        return this;
    }
}
