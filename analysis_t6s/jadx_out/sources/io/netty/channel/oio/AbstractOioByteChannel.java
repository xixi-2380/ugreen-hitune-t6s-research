package io.netty.channel.oio;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.FileRegion;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.socket.ChannelInputShutdownEvent;
import io.netty.channel.socket.ChannelInputShutdownReadComplete;
import io.netty.util.internal.StringUtil;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractOioByteChannel extends AbstractOioChannel {
    private static final ChannelMetadata METADATA = new ChannelMetadata(false);
    private static final String EXPECTED_TYPES = " (expected: " + StringUtil.simpleClassName((Class<?>) ByteBuf.class) + ", " + StringUtil.simpleClassName((Class<?>) FileRegion.class) + ')';

    public AbstractOioByteChannel(Channel channel) {
        super(channel);
    }

    private void closeOnRead(ChannelPipeline channelPipeline) {
        if (isOpen()) {
            if (Boolean.TRUE.equals(config().getOption(ChannelOption.ALLOW_HALF_CLOSURE))) {
                shutdownInput();
                channelPipeline.fireUserEventTriggered((Object) ChannelInputShutdownEvent.INSTANCE);
            } else {
                unsafe().close(unsafe().voidPromise());
            }
            channelPipeline.fireUserEventTriggered((Object) ChannelInputShutdownReadComplete.INSTANCE);
        }
    }

    private void handleReadException(ChannelPipeline channelPipeline, ByteBuf byteBuf, Throwable th, boolean z10, RecvByteBufAllocator.Handle handle) {
        if (byteBuf != null) {
            if (byteBuf.isReadable()) {
                this.readPending = false;
                channelPipeline.fireChannelRead((Object) byteBuf);
            } else {
                byteBuf.release();
            }
        }
        handle.readComplete();
        channelPipeline.fireChannelReadComplete();
        channelPipeline.fireExceptionCaught(th);
        if (z10 || (th instanceof IOException)) {
            closeOnRead(channelPipeline);
        }
    }

    public abstract int available();

    /* JADX WARN: Code duplicated, block: B:101:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b0 A[Catch: all -> 0x00b6, TryCatch #3 {all -> 0x00b6, blocks: (B:50:0x00aa, B:52:0x00b0, B:55:0x00bb), top: B:101:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00bb A[Catch: all -> 0x00b6, TRY_LEAVE, TryCatch #3 {all -> 0x00b6, blocks: (B:50:0x00aa, B:52:0x00b0, B:55:0x00bb), top: B:101:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c2 A[Catch: all -> 0x0051, TRY_ENTER, TryCatch #1 {all -> 0x0051, blocks: (B:20:0x004e, B:59:0x00c2, B:61:0x00ca), top: B:96:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ca A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #1 {all -> 0x0051, blocks: (B:20:0x004e, B:59:0x00c2, B:61:0x00ca), top: B:96:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:77:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fa A[DONT_GENERATE] */
    @Override // io.netty.channel.oio.AbstractOioChannel
    public void doRead() {
        Throwable th;
        boolean z10;
        ByteBuf byteBufAllocate;
        boolean zIsActive;
        boolean z11;
        ChannelConfig channelConfigConfig = config();
        if (!isInputShutdown() && this.readPending) {
            boolean z12 = false;
            this.readPending = false;
            ChannelPipeline channelPipelinePipeline = pipeline();
            ByteBufAllocator allocator = channelConfigConfig.getAllocator();
            RecvByteBufAllocator.Handle handleRecvBufAllocHandle = unsafe().recvBufAllocHandle();
            handleRecvBufAllocHandle.reset(channelConfigConfig);
            ByteBuf byteBuf = null;
            try {
                byteBufAllocate = handleRecvBufAllocHandle.allocate(allocator);
                boolean z13 = false;
                while (true) {
                    try {
                        handleRecvBufAllocHandle.lastBytesRead(doReadBytes(byteBufAllocate));
                        if (handleRecvBufAllocHandle.lastBytesRead() <= 0) {
                            if (!byteBufAllocate.isReadable()) {
                                byteBufAllocate.release();
                                try {
                                    z11 = handleRecvBufAllocHandle.lastBytesRead() < 0;
                                    if (z11) {
                                        try {
                                            this.readPending = false;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            byteBufAllocate = byteBuf;
                                            z12 = z13;
                                            z10 = z11;
                                            th = th;
                                            try {
                                                this.handleReadException(channelPipelinePipeline, byteBufAllocate, th, z10, handleRecvBufAllocHandle);
                                                if (!this.readPending && !channelConfigConfig.isAutoRead()) {
                                                    if (!z12) {
                                                        return;
                                                    } else {
                                                        if (!zIsActive) {
                                                            return;
                                                        }
                                                    }
                                                }
                                                return;
                                            } finally {
                                                if (this.readPending || channelConfigConfig.isAutoRead() || (!z12 && isActive())) {
                                                    read();
                                                }
                                            }
                                        }
                                    }
                                    byteBufAllocate = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    z10 = false;
                                    byteBufAllocate = null;
                                    z12 = z13;
                                    th = th;
                                    this.handleReadException(channelPipelinePipeline, byteBufAllocate, th, z10, handleRecvBufAllocHandle);
                                    if (!this.readPending) {
                                        if (!z12) {
                                            return;
                                        } else {
                                            if (!zIsActive) {
                                                return;
                                            }
                                        }
                                    }
                                    return;
                                }
                            }
                            if (byteBufAllocate == null) {
                                try {
                                    if (byteBufAllocate.isReadable()) {
                                        this.readPending = false;
                                        channelPipelinePipeline.fireChannelRead((Object) byteBufAllocate);
                                    } else {
                                        byteBufAllocate.release();
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    z12 = z13;
                                    z10 = z11;
                                    th = th;
                                    this.handleReadException(channelPipelinePipeline, byteBufAllocate, th, z10, handleRecvBufAllocHandle);
                                    if (!this.readPending) {
                                        if (!z12) {
                                            return;
                                        } else {
                                            if (!zIsActive) {
                                                return;
                                            }
                                        }
                                    }
                                    return;
                                }
                            } else {
                                byteBuf = byteBufAllocate;
                            }
                            if (z13) {
                                handleRecvBufAllocHandle.readComplete();
                                channelPipelinePipeline.fireChannelReadComplete();
                            }
                            if (z11) {
                                closeOnRead(channelPipelinePipeline);
                            }
                            if (!this.readPending || channelConfigConfig.isAutoRead() || (!z13 && isActive())) {
                                read();
                                return;
                            }
                        } else {
                            try {
                                int iAvailable = available();
                                if (iAvailable > 0) {
                                    if (!byteBufAllocate.isWritable()) {
                                        int iCapacity = byteBufAllocate.capacity();
                                        int iMaxCapacity = byteBufAllocate.maxCapacity();
                                        if (iCapacity == iMaxCapacity) {
                                            handleRecvBufAllocHandle.incMessagesRead(1);
                                            this.readPending = false;
                                            channelPipelinePipeline.fireChannelRead((Object) byteBufAllocate);
                                            byteBufAllocate = handleRecvBufAllocHandle.allocate(allocator);
                                        } else if (byteBufAllocate.writerIndex() + iAvailable > iMaxCapacity) {
                                            byteBufAllocate.capacity(iMaxCapacity);
                                        } else {
                                            byteBufAllocate.ensureWritable(iAvailable);
                                        }
                                    }
                                    if (handleRecvBufAllocHandle.continueReading()) {
                                        z13 = true;
                                    }
                                }
                                z13 = true;
                            } catch (Throwable th5) {
                                this = this;
                                th = th5;
                                z10 = false;
                                z12 = true;
                                this.handleReadException(channelPipelinePipeline, byteBufAllocate, th, z10, handleRecvBufAllocHandle);
                                if (!this.readPending) {
                                    if (!z12) {
                                        return;
                                    } else {
                                        if (!zIsActive) {
                                            return;
                                        }
                                    }
                                }
                                return;
                            }
                        }
                        z11 = false;
                        if (byteBufAllocate == null) {
                            byteBuf = byteBufAllocate;
                        } else if (byteBufAllocate.isReadable()) {
                            this.readPending = false;
                            channelPipelinePipeline.fireChannelRead((Object) byteBufAllocate);
                        } else {
                            byteBufAllocate.release();
                        }
                        if (z13) {
                            handleRecvBufAllocHandle.readComplete();
                            channelPipelinePipeline.fireChannelReadComplete();
                        }
                        if (z11) {
                            closeOnRead(channelPipelinePipeline);
                        }
                        if (!this.readPending) {
                        }
                        read();
                        return;
                    } catch (Throwable th6) {
                        th = th6;
                        z10 = false;
                        z12 = z13;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                z10 = false;
                byteBufAllocate = null;
                this = this;
            }
        }
    }

    public abstract int doReadBytes(ByteBuf byteBuf) throws Exception;

    @Override // io.netty.channel.AbstractChannel
    public void doWrite(ChannelOutboundBuffer channelOutboundBuffer) throws Exception {
        while (true) {
            Object objCurrent = channelOutboundBuffer.current();
            if (objCurrent == null) {
                return;
            }
            if (objCurrent instanceof ByteBuf) {
                ByteBuf byteBuf = (ByteBuf) objCurrent;
                int i3 = byteBuf.readableBytes();
                while (i3 > 0) {
                    doWriteBytes(byteBuf);
                    int i10 = byteBuf.readableBytes();
                    channelOutboundBuffer.progress(i3 - i10);
                    i3 = i10;
                }
                channelOutboundBuffer.remove();
            } else if (objCurrent instanceof FileRegion) {
                FileRegion fileRegion = (FileRegion) objCurrent;
                long jTransferred = fileRegion.transferred();
                doWriteFileRegion(fileRegion);
                channelOutboundBuffer.progress(fileRegion.transferred() - jTransferred);
                channelOutboundBuffer.remove();
            } else {
                channelOutboundBuffer.remove(new UnsupportedOperationException("unsupported message type: " + StringUtil.simpleClassName(objCurrent)));
            }
        }
    }

    public abstract void doWriteBytes(ByteBuf byteBuf) throws Exception;

    public abstract void doWriteFileRegion(FileRegion fileRegion) throws Exception;

    @Override // io.netty.channel.AbstractChannel
    public final Object filterOutboundMessage(Object obj) throws Exception {
        if ((obj instanceof ByteBuf) || (obj instanceof FileRegion)) {
            return obj;
        }
        throw new UnsupportedOperationException("unsupported message type: " + StringUtil.simpleClassName(obj) + EXPECTED_TYPES);
    }

    public abstract boolean isInputShutdown();

    @Override // io.netty.channel.Channel
    public ChannelMetadata metadata() {
        return METADATA;
    }

    public abstract ChannelFuture shutdownInput();
}
