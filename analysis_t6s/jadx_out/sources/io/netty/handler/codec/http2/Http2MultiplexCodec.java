package io.netty.handler.codec.http2;

import androidx.compose.foundation.text.o;
import com.google.android.exoplayer2.AbstractC1141j;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelId;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelProgressivePromise;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.DefaultChannelPipeline;
import io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator;
import io.netty.channel.EventLoop;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.VoidChannelPromise;
import io.netty.channel.WriteBufferWaterMark;
import io.netty.util.DefaultAttributeMap;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.internal.StringUtil;
import java.net.SocketAddress;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class Http2MultiplexCodec extends Http2FrameCodec {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int MIN_HTTP2_FRAME_SIZE = 9;
    volatile ChannelHandlerContext ctx;
    private DefaultHttp2StreamChannel head;
    private int idCount;
    private final ChannelHandler inboundStreamHandler;
    private int initialOutboundStreamWindow;
    private boolean parentReadInProgress;
    private DefaultHttp2StreamChannel tail;
    private static final ChannelFutureListener CHILD_CHANNEL_REGISTRATION_LISTENER = new ChannelFutureListener() { // from class: io.netty.handler.codec.http2.Http2MultiplexCodec.1
        @Override // io.netty.util.concurrent.GenericFutureListener
        public void operationComplete(ChannelFuture channelFuture) throws Exception {
            Http2MultiplexCodec.registerDone(channelFuture);
        }
    };
    private static final ChannelMetadata METADATA = new ChannelMetadata(false, 16);
    private static final ClosedChannelException CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException) AbstractC1141j.t(DefaultHttp2StreamChannel.Http2ChannelUnsafe.class, "write(...)");

    /* JADX INFO: renamed from: io.netty.handler.codec.http2.Http2MultiplexCodec$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http2$Http2MultiplexCodec$ReadState;
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State;

        static {
            int[] iArr = new int[ReadState.values().length];
            $SwitchMap$io$netty$handler$codec$http2$Http2MultiplexCodec$ReadState = iArr;
            try {
                iArr[ReadState.READ_PROCESSED_BUT_STOP_READING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http2$Http2MultiplexCodec$ReadState[ReadState.READ_PROCESSED_OK_TO_PROCESS_MORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http2$Http2MultiplexCodec$ReadState[ReadState.READ_IGNORED_CHANNEL_INACTIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http2$Http2MultiplexCodec$ReadState[ReadState.READ_QUEUED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[Http2Stream.State.values().length];
            $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State = iArr2;
            try {
                iArr2[Http2Stream.State.HALF_CLOSED_REMOTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[Http2Stream.State.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[Http2Stream.State.CLOSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class DefaultHttp2StreamChannel extends DefaultAttributeMap implements Http2StreamChannel {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final ChannelId channelId;
        private boolean closePending;
        private final ChannelPromise closePromise;
        boolean fireChannelReadPending;
        private boolean firstFrameWritten;
        private boolean inFireChannelReadComplete;
        private Queue<Object> inboundBuffer;
        DefaultHttp2StreamChannel next;
        private final boolean outbound;
        private boolean outboundClosed;
        private final ChannelPipeline pipeline;
        private boolean readInProgress;
        private volatile boolean registered;
        private final Http2FrameCodec.DefaultHttp2FrameStream stream;
        private boolean streamClosedWithoutError;
        private volatile boolean writable;
        private final Http2StreamChannelConfig config = new Http2StreamChannelConfig(this);
        private final Http2ChannelUnsafe unsafe = new Http2ChannelUnsafe();

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public final class Http2ChannelUnsafe implements Channel.Unsafe {
            private boolean closeInitiated;
            private RecvByteBufAllocator.ExtendedHandle recvHandle;
            private final VoidChannelPromise unsafeVoidPromise;
            private boolean writeDoneAndNoFlush;

            private Http2ChannelUnsafe() {
                this.unsafeVoidPromise = new VoidChannelPromise(DefaultHttp2StreamChannel.this, false);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void firstWriteComplete(ChannelFuture channelFuture, ChannelPromise channelPromise) {
                Throwable thCause = channelFuture.cause();
                if (thCause != null) {
                    channelPromise.setFailure(wrapStreamClosedError(thCause));
                    closeForcibly();
                } else {
                    DefaultHttp2StreamChannel defaultHttp2StreamChannel = DefaultHttp2StreamChannel.this;
                    defaultHttp2StreamChannel.writabilityChanged(Http2MultiplexCodec.this.isWritable(defaultHttp2StreamChannel.stream));
                    channelPromise.setSuccess();
                }
            }

            private Http2StreamFrame validateStreamFrame(Http2StreamFrame http2StreamFrame) {
                if (http2StreamFrame.stream() == null || http2StreamFrame.stream() == DefaultHttp2StreamChannel.this.stream) {
                    return http2StreamFrame;
                }
                String string = http2StreamFrame.toString();
                ReferenceCountUtil.release(http2StreamFrame);
                throw new IllegalArgumentException("Stream " + http2StreamFrame.stream() + " must not be set on the frame: " + string);
            }

            private Throwable wrapStreamClosedError(Throwable th) {
                return ((th instanceof Http2Exception) && ((Http2Exception) th).error() == Http2Error.STREAM_CLOSED) ? new ClosedChannelException().initCause(th) : th;
            }

            private ChannelFuture write0(Object obj) {
                ChannelPromise channelPromiseNewPromise = Http2MultiplexCodec.this.ctx.newPromise();
                Http2MultiplexCodec http2MultiplexCodec = Http2MultiplexCodec.this;
                http2MultiplexCodec.write(http2MultiplexCodec.ctx, obj, channelPromiseNewPromise);
                return channelPromiseNewPromise;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void writeComplete(ChannelFuture channelFuture, ChannelPromise channelPromise) {
                Throwable thCause = channelFuture.cause();
                if (thCause == null) {
                    channelPromise.setSuccess();
                    return;
                }
                Throwable thWrapStreamClosedError = wrapStreamClosedError(thCause);
                channelPromise.setFailure(thWrapStreamClosedError);
                if (thWrapStreamClosedError instanceof ClosedChannelException) {
                    if (DefaultHttp2StreamChannel.this.config.isAutoClose()) {
                        closeForcibly();
                    } else {
                        DefaultHttp2StreamChannel.this.outboundClosed = true;
                    }
                }
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void beginRead() {
                boolean zContinueReading;
                if (DefaultHttp2StreamChannel.this.readInProgress || !DefaultHttp2StreamChannel.this.isActive()) {
                    return;
                }
                DefaultHttp2StreamChannel.this.readInProgress = true;
                RecvByteBufAllocator.Handle handleRecvBufAllocHandle = DefaultHttp2StreamChannel.this.unsafe().recvBufAllocHandle();
                handleRecvBufAllocHandle.reset(DefaultHttp2StreamChannel.this.config());
                if (DefaultHttp2StreamChannel.this.inboundBuffer == null || DefaultHttp2StreamChannel.this.inboundBuffer.isEmpty()) {
                    if (DefaultHttp2StreamChannel.this.closePending) {
                        DefaultHttp2StreamChannel.this.unsafe.closeForcibly();
                        return;
                    }
                    return;
                }
                do {
                    Object objPoll = DefaultHttp2StreamChannel.this.inboundBuffer.poll();
                    if (objPoll == null) {
                        zContinueReading = false;
                        break;
                    } else {
                        doRead0((Http2Frame) objPoll, handleRecvBufAllocHandle);
                        zContinueReading = handleRecvBufAllocHandle.continueReading();
                    }
                } while (zContinueReading);
                if (zContinueReading && Http2MultiplexCodec.this.parentReadInProgress) {
                    DefaultHttp2StreamChannel defaultHttp2StreamChannel = DefaultHttp2StreamChannel.this;
                    Http2MultiplexCodec.this.addChildChannelToReadPendingQueue(defaultHttp2StreamChannel);
                    return;
                }
                DefaultHttp2StreamChannel.this.readInProgress = false;
                handleRecvBufAllocHandle.readComplete();
                DefaultHttp2StreamChannel.this.pipeline().fireChannelReadComplete();
                flush();
                if (DefaultHttp2StreamChannel.this.closePending) {
                    DefaultHttp2StreamChannel.this.unsafe.closeForcibly();
                }
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void bind(SocketAddress socketAddress, ChannelPromise channelPromise) {
                if (channelPromise.setUncancellable()) {
                    channelPromise.setFailure((Throwable) new UnsupportedOperationException());
                }
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void close(final ChannelPromise channelPromise) {
                if (channelPromise.setUncancellable()) {
                    if (this.closeInitiated) {
                        if (DefaultHttp2StreamChannel.this.closePromise.isDone()) {
                            channelPromise.setSuccess();
                            return;
                        } else {
                            if (channelPromise instanceof VoidChannelPromise) {
                                return;
                            }
                            DefaultHttp2StreamChannel.this.closePromise.addListener((GenericFutureListener<? extends Future<? super Void>>) new ChannelFutureListener() { // from class: io.netty.handler.codec.http2.Http2MultiplexCodec.DefaultHttp2StreamChannel.Http2ChannelUnsafe.1
                                @Override // io.netty.util.concurrent.GenericFutureListener
                                public void operationComplete(ChannelFuture channelFuture) throws Exception {
                                    channelPromise.setSuccess();
                                }
                            });
                            return;
                        }
                    }
                    this.closeInitiated = true;
                    DefaultHttp2StreamChannel.this.closePending = false;
                    DefaultHttp2StreamChannel defaultHttp2StreamChannel = DefaultHttp2StreamChannel.this;
                    defaultHttp2StreamChannel.fireChannelReadPending = false;
                    if (defaultHttp2StreamChannel.parent().isActive() && !DefaultHttp2StreamChannel.this.streamClosedWithoutError && Http2CodecUtil.isStreamIdValid(DefaultHttp2StreamChannel.this.stream().id())) {
                        write(new DefaultHttp2ResetFrame(Http2Error.CANCEL).stream(DefaultHttp2StreamChannel.this.stream()), DefaultHttp2StreamChannel.this.unsafe().voidPromise());
                        flush();
                    }
                    if (DefaultHttp2StreamChannel.this.inboundBuffer != null) {
                        while (true) {
                            Object objPoll = DefaultHttp2StreamChannel.this.inboundBuffer.poll();
                            if (objPoll == null) {
                                break;
                            } else {
                                ReferenceCountUtil.release(objPoll);
                            }
                        }
                    }
                    DefaultHttp2StreamChannel.this.outboundClosed = true;
                    DefaultHttp2StreamChannel.this.closePromise.setSuccess();
                    channelPromise.setSuccess();
                    DefaultHttp2StreamChannel.this.pipeline().fireChannelInactive();
                    if (DefaultHttp2StreamChannel.this.isRegistered()) {
                        deregister(DefaultHttp2StreamChannel.this.unsafe().voidPromise());
                    }
                }
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void closeForcibly() {
                close(DefaultHttp2StreamChannel.this.unsafe().voidPromise());
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
                if (channelPromise.setUncancellable()) {
                    channelPromise.setFailure((Throwable) new UnsupportedOperationException());
                }
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void deregister(ChannelPromise channelPromise) {
                if (channelPromise.setUncancellable()) {
                    if (!DefaultHttp2StreamChannel.this.registered) {
                        channelPromise.setFailure((Throwable) new IllegalStateException("Not registered"));
                        return;
                    }
                    DefaultHttp2StreamChannel.this.registered = true;
                    channelPromise.setSuccess();
                    DefaultHttp2StreamChannel.this.pipeline().fireChannelUnregistered();
                }
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void disconnect(ChannelPromise channelPromise) {
                close(channelPromise);
            }

            public void doRead0(Http2Frame http2Frame, RecvByteBufAllocator.Handle handle) {
                int iInitialFlowControlledBytes;
                if (http2Frame instanceof Http2DataFrame) {
                    iInitialFlowControlledBytes = ((Http2DataFrame) http2Frame).initialFlowControlledBytes();
                    handle.lastBytesRead(iInitialFlowControlledBytes);
                } else {
                    handle.lastBytesRead(9);
                    iInitialFlowControlledBytes = 0;
                }
                handle.incMessagesRead(1);
                DefaultHttp2StreamChannel.this.pipeline().fireChannelRead((Object) http2Frame);
                if (iInitialFlowControlledBytes != 0) {
                    try {
                        boolean z10 = this.writeDoneAndNoFlush;
                        Http2MultiplexCodec http2MultiplexCodec = Http2MultiplexCodec.this;
                        this.writeDoneAndNoFlush = z10 | http2MultiplexCodec.onBytesConsumed(http2MultiplexCodec.ctx, DefaultHttp2StreamChannel.this.stream, iInitialFlowControlledBytes);
                    } catch (Http2Exception e10) {
                        DefaultHttp2StreamChannel.this.pipeline().fireExceptionCaught((Throwable) e10);
                    }
                }
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void flush() {
                if (this.writeDoneAndNoFlush) {
                    try {
                        if (!DefaultHttp2StreamChannel.this.inFireChannelReadComplete) {
                            Http2MultiplexCodec http2MultiplexCodec = Http2MultiplexCodec.this;
                            http2MultiplexCodec.flush0(http2MultiplexCodec.ctx);
                        }
                    } finally {
                        this.writeDoneAndNoFlush = false;
                    }
                }
            }

            @Override // io.netty.channel.Channel.Unsafe
            public SocketAddress localAddress() {
                return DefaultHttp2StreamChannel.this.parent().unsafe().localAddress();
            }

            @Override // io.netty.channel.Channel.Unsafe
            public ChannelOutboundBuffer outboundBuffer() {
                return null;
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void register(EventLoop eventLoop, ChannelPromise channelPromise) {
                if (channelPromise.setUncancellable()) {
                    if (DefaultHttp2StreamChannel.this.registered) {
                        throw new UnsupportedOperationException("Re-register is not supported");
                    }
                    DefaultHttp2StreamChannel.this.registered = true;
                    if (!DefaultHttp2StreamChannel.this.outbound) {
                        DefaultHttp2StreamChannel.this.pipeline().addLast(Http2MultiplexCodec.this.inboundStreamHandler);
                    }
                    channelPromise.setSuccess();
                    DefaultHttp2StreamChannel.this.pipeline().fireChannelRegistered();
                    if (DefaultHttp2StreamChannel.this.isActive()) {
                        DefaultHttp2StreamChannel.this.pipeline().fireChannelActive();
                    }
                }
            }

            @Override // io.netty.channel.Channel.Unsafe
            public SocketAddress remoteAddress() {
                return DefaultHttp2StreamChannel.this.parent().unsafe().remoteAddress();
            }

            @Override // io.netty.channel.Channel.Unsafe
            public ChannelPromise voidPromise() {
                return this.unsafeVoidPromise;
            }

            @Override // io.netty.channel.Channel.Unsafe
            public void write(Object obj, final ChannelPromise channelPromise) {
                if (!channelPromise.setUncancellable()) {
                    ReferenceCountUtil.release(obj);
                    return;
                }
                if (!DefaultHttp2StreamChannel.this.isActive() || (DefaultHttp2StreamChannel.this.outboundClosed && ((obj instanceof Http2HeadersFrame) || (obj instanceof Http2DataFrame)))) {
                    ReferenceCountUtil.release(obj);
                    channelPromise.setFailure((Throwable) Http2MultiplexCodec.CLOSED_CHANNEL_EXCEPTION);
                    return;
                }
                try {
                    if (!(obj instanceof Http2StreamFrame)) {
                        String string = obj.toString();
                        ReferenceCountUtil.release(obj);
                        channelPromise.setFailure((Throwable) new IllegalArgumentException("Message must be an " + StringUtil.simpleClassName((Class<?>) Http2StreamFrame.class) + ": " + string));
                        this.writeDoneAndNoFlush = true;
                        return;
                    }
                    Http2StreamFrame http2StreamFrameStream = validateStreamFrame((Http2StreamFrame) obj).stream(DefaultHttp2StreamChannel.this.stream());
                    if (DefaultHttp2StreamChannel.this.firstFrameWritten || Http2CodecUtil.isStreamIdValid(DefaultHttp2StreamChannel.this.stream().id())) {
                        ChannelFuture channelFutureWrite0 = write0(obj);
                        if (channelFutureWrite0.isDone()) {
                            writeComplete(channelFutureWrite0, channelPromise);
                        } else {
                            channelFutureWrite0.addListener((GenericFutureListener<? extends Future<? super Void>>) new ChannelFutureListener() { // from class: io.netty.handler.codec.http2.Http2MultiplexCodec.DefaultHttp2StreamChannel.Http2ChannelUnsafe.3
                                @Override // io.netty.util.concurrent.GenericFutureListener
                                public void operationComplete(ChannelFuture channelFuture) throws Exception {
                                    Http2ChannelUnsafe.this.writeComplete(channelFuture, channelPromise);
                                }
                            });
                        }
                        this.writeDoneAndNoFlush = true;
                        return;
                    }
                    if (!(http2StreamFrameStream instanceof Http2HeadersFrame)) {
                        ReferenceCountUtil.release(http2StreamFrameStream);
                        channelPromise.setFailure((Throwable) new IllegalArgumentException("The first frame must be a headers frame. Was: " + http2StreamFrameStream.name()));
                        this.writeDoneAndNoFlush = true;
                        return;
                    }
                    DefaultHttp2StreamChannel.this.firstFrameWritten = true;
                    ChannelFuture channelFutureWrite1 = write0(http2StreamFrameStream);
                    if (channelFutureWrite1.isDone()) {
                        firstWriteComplete(channelFutureWrite1, channelPromise);
                    } else {
                        channelFutureWrite1.addListener((GenericFutureListener<? extends Future<? super Void>>) new ChannelFutureListener() { // from class: io.netty.handler.codec.http2.Http2MultiplexCodec.DefaultHttp2StreamChannel.Http2ChannelUnsafe.2
                            @Override // io.netty.util.concurrent.GenericFutureListener
                            public void operationComplete(ChannelFuture channelFuture) throws Exception {
                                Http2ChannelUnsafe.this.firstWriteComplete(channelFuture, channelPromise);
                            }
                        });
                    }
                    this.writeDoneAndNoFlush = true;
                } catch (Throwable th) {
                    try {
                        channelPromise.tryFailure(th);
                    } finally {
                        this.writeDoneAndNoFlush = true;
                    }
                }
            }

            @Override // io.netty.channel.Channel.Unsafe
            public RecvByteBufAllocator.ExtendedHandle recvBufAllocHandle() {
                if (this.recvHandle == null) {
                    this.recvHandle = (RecvByteBufAllocator.ExtendedHandle) DefaultHttp2StreamChannel.this.config().getRecvByteBufAllocator().newHandle();
                }
                return this.recvHandle;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public final class Http2StreamChannelConfig extends DefaultChannelConfig {
            public Http2StreamChannelConfig(Channel channel) {
                super(channel);
                setRecvByteBufAllocator(new Http2StreamChannelRecvByteBufAllocator());
            }

            @Override // io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
            public MessageSizeEstimator getMessageSizeEstimator() {
                return FlowControlledFrameSizeEstimator.INSTANCE;
            }

            @Override // io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
            public int getWriteBufferHighWaterMark() {
                return Math.min(DefaultHttp2StreamChannel.this.parent().config().getWriteBufferHighWaterMark(), Http2MultiplexCodec.this.initialOutboundStreamWindow);
            }

            @Override // io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
            public int getWriteBufferLowWaterMark() {
                return Math.min(DefaultHttp2StreamChannel.this.parent().config().getWriteBufferLowWaterMark(), Http2MultiplexCodec.this.initialOutboundStreamWindow);
            }

            @Override // io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
            public WriteBufferWaterMark getWriteBufferWaterMark() {
                int writeBufferHighWaterMark = getWriteBufferHighWaterMark();
                return new WriteBufferWaterMark(writeBufferHighWaterMark, writeBufferHighWaterMark);
            }

            @Override // io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
            public ChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator) {
                throw new UnsupportedOperationException();
            }

            @Override // io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
            public ChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator) {
                if (!(recvByteBufAllocator.newHandle() instanceof RecvByteBufAllocator.ExtendedHandle)) {
                    throw new IllegalArgumentException(o.k(RecvByteBufAllocator.ExtendedHandle.class, "allocator.newHandle() must return an object of type: "));
                }
                super.setRecvByteBufAllocator(recvByteBufAllocator);
                return this;
            }

            @Override // io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
            @Deprecated
            public ChannelConfig setWriteBufferHighWaterMark(int i3) {
                throw new UnsupportedOperationException();
            }

            @Override // io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
            @Deprecated
            public ChannelConfig setWriteBufferLowWaterMark(int i3) {
                throw new UnsupportedOperationException();
            }

            @Override // io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
            public ChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark) {
                throw new UnsupportedOperationException();
            }
        }

        public DefaultHttp2StreamChannel(Http2FrameCodec.DefaultHttp2FrameStream defaultHttp2FrameStream, boolean z10) {
            this.stream = defaultHttp2FrameStream;
            this.outbound = z10;
            this.writable = Http2MultiplexCodec.this.initialWritability(defaultHttp2FrameStream);
            ((Http2MultiplexCodecStream) defaultHttp2FrameStream).channel = this;
            DefaultChannelPipeline defaultChannelPipeline = new DefaultChannelPipeline(this) { // from class: io.netty.handler.codec.http2.Http2MultiplexCodec.DefaultHttp2StreamChannel.1
                @Override // io.netty.channel.DefaultChannelPipeline
                public void decrementPendingOutboundBytes(long j) {
                }

                @Override // io.netty.channel.DefaultChannelPipeline
                public void incrementPendingOutboundBytes(long j) {
                }
            };
            this.pipeline = defaultChannelPipeline;
            this.closePromise = defaultChannelPipeline.newPromise();
            this.channelId = new Http2StreamChannelId(parent().id(), Http2MultiplexCodec.access$304(Http2MultiplexCodec.this));
        }

        @Override // io.netty.channel.Channel
        public ByteBufAllocator alloc() {
            return config().getAllocator();
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture bind(SocketAddress socketAddress) {
            return pipeline().bind(socketAddress);
        }

        @Override // io.netty.channel.Channel
        public long bytesBeforeUnwritable() {
            return config().getWriteBufferHighWaterMark();
        }

        @Override // io.netty.channel.Channel
        public long bytesBeforeWritable() {
            return 0L;
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture close() {
            return pipeline().close();
        }

        @Override // io.netty.channel.Channel
        public ChannelFuture closeFuture() {
            return this.closePromise;
        }

        @Override // io.netty.channel.Channel
        public ChannelConfig config() {
            return this.config;
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture connect(SocketAddress socketAddress) {
            return pipeline().connect(socketAddress);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture deregister() {
            return pipeline().deregister();
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture disconnect() {
            return pipeline().disconnect();
        }

        public boolean equals(Object obj) {
            return this == obj;
        }

        @Override // io.netty.channel.Channel
        public EventLoop eventLoop() {
            return parent().eventLoop();
        }

        public ReadState fireChildRead(Http2Frame http2Frame) {
            Queue<Object> queue;
            if (!isActive()) {
                ReferenceCountUtil.release(http2Frame);
                return ReadState.READ_IGNORED_CHANNEL_INACTIVE;
            }
            if (this.readInProgress && ((queue = this.inboundBuffer) == null || queue.isEmpty())) {
                RecvByteBufAllocator.ExtendedHandle extendedHandleRecvBufAllocHandle = this.unsafe.recvBufAllocHandle();
                this.unsafe.doRead0(http2Frame, extendedHandleRecvBufAllocHandle);
                return extendedHandleRecvBufAllocHandle.continueReading() ? ReadState.READ_PROCESSED_OK_TO_PROCESS_MORE : ReadState.READ_PROCESSED_BUT_STOP_READING;
            }
            if (this.inboundBuffer == null) {
                this.inboundBuffer = new ArrayDeque(4);
            }
            this.inboundBuffer.add(http2Frame);
            return ReadState.READ_QUEUED;
        }

        public void fireChildReadComplete() {
            try {
                if (this.readInProgress) {
                    this.inFireChannelReadComplete = true;
                    this.readInProgress = false;
                    unsafe().recvBufAllocHandle().readComplete();
                    pipeline().fireChannelReadComplete();
                }
            } finally {
                this.inFireChannelReadComplete = false;
            }
        }

        public int hashCode() {
            return id().hashCode();
        }

        @Override // io.netty.channel.Channel
        public ChannelId id() {
            return this.channelId;
        }

        @Override // io.netty.channel.Channel
        public boolean isActive() {
            return isOpen();
        }

        @Override // io.netty.channel.Channel
        public boolean isOpen() {
            return !this.closePromise.isDone();
        }

        @Override // io.netty.channel.Channel
        public boolean isRegistered() {
            return this.registered;
        }

        @Override // io.netty.channel.Channel
        public boolean isWritable() {
            return this.writable;
        }

        @Override // io.netty.channel.Channel
        public SocketAddress localAddress() {
            return parent().localAddress();
        }

        @Override // io.netty.channel.Channel
        public ChannelMetadata metadata() {
            return Http2MultiplexCodec.METADATA;
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture newFailedFuture(Throwable th) {
            return pipeline().newFailedFuture(th);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelProgressivePromise newProgressivePromise() {
            return pipeline().newProgressivePromise();
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelPromise newPromise() {
            return pipeline().newPromise();
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture newSucceededFuture() {
            return pipeline().newSucceededFuture();
        }

        @Override // io.netty.channel.Channel
        public Channel parent() {
            return Http2MultiplexCodec.this.ctx.channel();
        }

        @Override // io.netty.channel.Channel
        public ChannelPipeline pipeline() {
            return this.pipeline;
        }

        @Override // io.netty.channel.Channel
        public SocketAddress remoteAddress() {
            return parent().remoteAddress();
        }

        @Override // io.netty.handler.codec.http2.Http2StreamChannel
        public Http2FrameStream stream() {
            return this.stream;
        }

        public void streamClosed() {
            this.streamClosedWithoutError = true;
            if (this.readInProgress) {
                unsafe().closeForcibly();
            } else {
                this.closePending = true;
            }
        }

        public String toString() {
            return parent().toString() + "(H2 - " + this.stream + ')';
        }

        @Override // io.netty.channel.Channel
        public Channel.Unsafe unsafe() {
            return this.unsafe;
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelPromise voidPromise() {
            return pipeline().voidPromise();
        }

        public void writabilityChanged(boolean z10) {
            if (z10 == this.writable || !isActive()) {
                return;
            }
            this.writable = z10;
            pipeline().fireChannelWritabilityChanged();
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture write(Object obj) {
            return pipeline().write(obj);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture writeAndFlush(Object obj, ChannelPromise channelPromise) {
            return pipeline().writeAndFlush(obj, channelPromise);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture bind(SocketAddress socketAddress, ChannelPromise channelPromise) {
            return pipeline().bind(socketAddress, channelPromise);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture close(ChannelPromise channelPromise) {
            return pipeline().close(channelPromise);
        }

        @Override // java.lang.Comparable
        public int compareTo(Channel channel) {
            if (this == channel) {
                return 0;
            }
            return id().compareTo(channel.id());
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture connect(SocketAddress socketAddress, SocketAddress socketAddress2) {
            return pipeline().connect(socketAddress, socketAddress2);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture deregister(ChannelPromise channelPromise) {
            return pipeline().deregister(channelPromise);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture disconnect(ChannelPromise channelPromise) {
            return pipeline().disconnect(channelPromise);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public Channel flush() {
            pipeline().flush();
            return this;
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public Channel read() {
            pipeline().read();
            return this;
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture write(Object obj, ChannelPromise channelPromise) {
            return pipeline().write(obj, channelPromise);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture writeAndFlush(Object obj) {
            return pipeline().writeAndFlush(obj);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture connect(SocketAddress socketAddress, ChannelPromise channelPromise) {
            return pipeline().connect(socketAddress, channelPromise);
        }

        @Override // io.netty.channel.ChannelOutboundInvoker
        public ChannelFuture connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
            return pipeline().connect(socketAddress, socketAddress2, channelPromise);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class FlowControlledFrameSizeEstimator implements MessageSizeEstimator {
        static final FlowControlledFrameSizeEstimator INSTANCE = new FlowControlledFrameSizeEstimator();
        static final MessageSizeEstimator.Handle HANDLE_INSTANCE = new MessageSizeEstimator.Handle() { // from class: io.netty.handler.codec.http2.Http2MultiplexCodec.FlowControlledFrameSizeEstimator.1
            @Override // io.netty.channel.MessageSizeEstimator.Handle
            public int size(Object obj) {
                if (obj instanceof Http2DataFrame) {
                    return (int) Math.min(2147483647L, ((long) ((Http2DataFrame) obj).initialFlowControlledBytes()) + 9);
                }
                return 9;
            }
        };

        private FlowControlledFrameSizeEstimator() {
        }

        @Override // io.netty.channel.MessageSizeEstimator
        public MessageSizeEstimator.Handle newHandle() {
            return HANDLE_INSTANCE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Http2MultiplexCodecStream extends Http2FrameCodec.DefaultHttp2FrameStream {
        DefaultHttp2StreamChannel channel;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Http2StreamChannelRecvByteBufAllocator extends DefaultMaxMessagesRecvByteBufAllocator {
        private Http2StreamChannelRecvByteBufAllocator() {
        }

        @Override // io.netty.channel.RecvByteBufAllocator
        public DefaultMaxMessagesRecvByteBufAllocator.MaxMessageHandle newHandle() {
            return new DefaultMaxMessagesRecvByteBufAllocator.MaxMessageHandle() { // from class: io.netty.handler.codec.http2.Http2MultiplexCodec.Http2StreamChannelRecvByteBufAllocator.1
                @Override // io.netty.channel.RecvByteBufAllocator.Handle
                public int guess() {
                    return 1024;
                }
            };
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum ReadState {
        READ_QUEUED,
        READ_IGNORED_CHANNEL_INACTIVE,
        READ_PROCESSED_BUT_STOP_READING,
        READ_PROCESSED_OK_TO_PROCESS_MORE
    }

    public Http2MultiplexCodec(Http2ConnectionEncoder http2ConnectionEncoder, Http2ConnectionDecoder http2ConnectionDecoder, Http2Settings http2Settings, ChannelHandler channelHandler) {
        super(http2ConnectionEncoder, http2ConnectionDecoder, http2Settings);
        this.initialOutboundStreamWindow = 65535;
        this.inboundStreamHandler = channelHandler;
    }

    public static /* synthetic */ int access$304(Http2MultiplexCodec http2MultiplexCodec) {
        int i3 = http2MultiplexCodec.idCount + 1;
        http2MultiplexCodec.idCount = i3;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean initialWritability(Http2FrameCodec.DefaultHttp2FrameStream defaultHttp2FrameStream) {
        return !Http2CodecUtil.isStreamIdValid(defaultHttp2FrameStream.id()) || isWritable(defaultHttp2FrameStream);
    }

    private void onHttp2GoAwayFrame(ChannelHandlerContext channelHandlerContext, final Http2GoAwayFrame http2GoAwayFrame) {
        try {
            forEachActiveStream(new Http2FrameStreamVisitor() { // from class: io.netty.handler.codec.http2.Http2MultiplexCodec.2
                @Override // io.netty.handler.codec.http2.Http2FrameStreamVisitor
                public boolean visit(Http2FrameStream http2FrameStream) {
                    int iId = http2FrameStream.id();
                    DefaultHttp2StreamChannel defaultHttp2StreamChannel = ((Http2MultiplexCodecStream) http2FrameStream).channel;
                    if (iId <= http2GoAwayFrame.lastStreamId() || !Http2MultiplexCodec.this.connection().local().isValidStreamId(iId)) {
                        return true;
                    }
                    defaultHttp2StreamChannel.pipeline().fireUserEventTriggered((Object) http2GoAwayFrame.retainedDuplicate());
                    return true;
                }
            });
        } catch (Http2Exception e10) {
            channelHandlerContext.fireExceptionCaught((Throwable) e10);
            channelHandlerContext.close();
        } finally {
            http2GoAwayFrame.release();
        }
    }

    private void onHttp2StreamFrame(DefaultHttp2StreamChannel defaultHttp2StreamChannel, Http2StreamFrame http2StreamFrame) {
        int i3 = AnonymousClass3.$SwitchMap$io$netty$handler$codec$http2$Http2MultiplexCodec$ReadState[defaultHttp2StreamChannel.fireChildRead(http2StreamFrame).ordinal()];
        if (i3 == 1) {
            defaultHttp2StreamChannel.fireChildReadComplete();
        } else if (i3 == 2) {
            addChildChannelToReadPendingQueue(defaultHttp2StreamChannel);
        } else if (i3 != 3 && i3 != 4) {
            throw new Error();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void registerDone(ChannelFuture channelFuture) {
        if (channelFuture.isSuccess()) {
            return;
        }
        Channel channel = channelFuture.channel();
        if (channel.isRegistered()) {
            channel.close();
        } else {
            channel.unsafe().closeForcibly();
        }
    }

    public final void addChildChannelToReadPendingQueue(DefaultHttp2StreamChannel defaultHttp2StreamChannel) {
        if (defaultHttp2StreamChannel.fireChannelReadPending) {
            return;
        }
        DefaultHttp2StreamChannel defaultHttp2StreamChannel2 = this.tail;
        if (defaultHttp2StreamChannel2 == null) {
            this.head = defaultHttp2StreamChannel;
            this.tail = defaultHttp2StreamChannel;
        } else {
            defaultHttp2StreamChannel2.next = defaultHttp2StreamChannel;
            this.tail = defaultHttp2StreamChannel;
        }
        defaultHttp2StreamChannel.fireChannelReadPending = true;
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public final void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        this.parentReadInProgress = true;
        super.channelRead(channelHandlerContext, obj);
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler, io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public final void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.parentReadInProgress = false;
        onChannelReadComplete(channelHandlerContext);
        channelReadComplete0(channelHandlerContext);
    }

    public void flush0(ChannelHandlerContext channelHandlerContext) {
        flush(channelHandlerContext);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameCodec
    public final void handlerAdded0(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (channelHandlerContext.executor() != channelHandlerContext.channel().eventLoop()) {
            throw new IllegalStateException("EventExecutor must be EventLoop of Channel");
        }
        this.ctx = channelHandlerContext;
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler, io.netty.handler.codec.ByteToMessageDecoder
    public final void handlerRemoved0(ChannelHandlerContext channelHandlerContext) throws Exception {
        super.handlerRemoved0(channelHandlerContext);
        DefaultHttp2StreamChannel defaultHttp2StreamChannel = this.head;
        while (defaultHttp2StreamChannel != null) {
            DefaultHttp2StreamChannel defaultHttp2StreamChannel2 = defaultHttp2StreamChannel.next;
            defaultHttp2StreamChannel.next = null;
            defaultHttp2StreamChannel = defaultHttp2StreamChannel2;
        }
        this.tail = null;
        this.head = null;
    }

    public final Http2StreamChannel newOutboundStream() {
        return new DefaultHttp2StreamChannel(newStream(), true);
    }

    public boolean onBytesConsumed(ChannelHandlerContext channelHandlerContext, Http2FrameStream http2FrameStream, int i3) throws Http2Exception {
        return consumeBytes(http2FrameStream.id(), i3);
    }

    public final void onChannelReadComplete(ChannelHandlerContext channelHandlerContext) {
        try {
            for (DefaultHttp2StreamChannel defaultHttp2StreamChannel = this.head; defaultHttp2StreamChannel != null; defaultHttp2StreamChannel = null) {
                if (defaultHttp2StreamChannel.fireChannelReadPending) {
                    defaultHttp2StreamChannel.fireChannelReadPending = false;
                    defaultHttp2StreamChannel.fireChildReadComplete();
                }
                defaultHttp2StreamChannel.next = null;
            }
        } finally {
            this.head = null;
            this.tail = null;
            flush0(channelHandlerContext);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameCodec
    public final void onHttp2Frame(ChannelHandlerContext channelHandlerContext, Http2Frame http2Frame) {
        if (http2Frame instanceof Http2StreamFrame) {
            Http2StreamFrame http2StreamFrame = (Http2StreamFrame) http2Frame;
            onHttp2StreamFrame(((Http2MultiplexCodecStream) http2StreamFrame.stream()).channel, http2StreamFrame);
            return;
        }
        if (http2Frame instanceof Http2GoAwayFrame) {
            onHttp2GoAwayFrame(channelHandlerContext, (Http2GoAwayFrame) http2Frame);
            channelHandlerContext.fireChannelRead((Object) http2Frame);
        } else {
            if (!(http2Frame instanceof Http2SettingsFrame)) {
                channelHandlerContext.fireChannelRead((Object) http2Frame);
                return;
            }
            Http2Settings http2Settings = ((Http2SettingsFrame) http2Frame).settings();
            if (http2Settings.initialWindowSize() != null) {
                this.initialOutboundStreamWindow = http2Settings.initialWindowSize().intValue();
            }
            channelHandlerContext.fireChannelRead((Object) http2Frame);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameCodec
    public final void onHttp2FrameStreamException(ChannelHandlerContext channelHandlerContext, Http2FrameStreamException http2FrameStreamException) {
        DefaultHttp2StreamChannel defaultHttp2StreamChannel = ((Http2MultiplexCodecStream) http2FrameStreamException.stream()).channel;
        try {
            defaultHttp2StreamChannel.pipeline().fireExceptionCaught(http2FrameStreamException.getCause());
        } finally {
            defaultHttp2StreamChannel.unsafe().closeForcibly();
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameCodec
    public final void onHttp2StreamStateChanged(ChannelHandlerContext channelHandlerContext, Http2FrameStream http2FrameStream) {
        DefaultHttp2StreamChannel defaultHttp2StreamChannel;
        Http2MultiplexCodecStream http2MultiplexCodecStream = (Http2MultiplexCodecStream) http2FrameStream;
        int i3 = AnonymousClass3.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[http2FrameStream.state().ordinal()];
        if (i3 != 1 && i3 != 2) {
            if (i3 == 3 && (defaultHttp2StreamChannel = http2MultiplexCodecStream.channel) != null) {
                defaultHttp2StreamChannel.streamClosed();
                return;
            }
            return;
        }
        if (http2MultiplexCodecStream.channel != null) {
            return;
        }
        ChannelFuture channelFutureRegister = channelHandlerContext.channel().eventLoop().register(new DefaultHttp2StreamChannel(http2MultiplexCodecStream, false));
        if (channelFutureRegister.isDone()) {
            registerDone(channelFutureRegister);
        } else {
            channelFutureRegister.addListener((GenericFutureListener<? extends Future<? super Void>>) CHILD_CHANNEL_REGISTRATION_LISTENER);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameCodec
    public final void onHttp2StreamWritabilityChanged(ChannelHandlerContext channelHandlerContext, Http2FrameStream http2FrameStream, boolean z10) {
        ((Http2MultiplexCodecStream) http2FrameStream).channel.writabilityChanged(z10);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameCodec
    public Http2MultiplexCodecStream newStream() {
        return new Http2MultiplexCodecStream();
    }
}
