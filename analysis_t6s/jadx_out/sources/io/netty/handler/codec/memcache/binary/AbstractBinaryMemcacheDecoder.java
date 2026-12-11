package io.netty.handler.codec.memcache.binary;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.memcache.AbstractMemcacheObjectDecoder;
import io.netty.handler.codec.memcache.DefaultLastMemcacheContent;
import io.netty.handler.codec.memcache.DefaultMemcacheContent;
import io.netty.handler.codec.memcache.LastMemcacheContent;
import io.netty.handler.codec.memcache.MemcacheContent;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage;
import java.util.List;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractBinaryMemcacheDecoder<M extends BinaryMemcacheMessage> extends AbstractMemcacheObjectDecoder {
    public static final int DEFAULT_MAX_CHUNK_SIZE = 8192;
    private int alreadyReadChunkSize;
    private final int chunkSize;
    private M currentMessage;
    private State state;

    /* JADX INFO: renamed from: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$memcache$binary$AbstractBinaryMemcacheDecoder$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$io$netty$handler$codec$memcache$binary$AbstractBinaryMemcacheDecoder$State = iArr;
            try {
                iArr[State.READ_HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$memcache$binary$AbstractBinaryMemcacheDecoder$State[State.READ_EXTRAS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$memcache$binary$AbstractBinaryMemcacheDecoder$State[State.READ_KEY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$memcache$binary$AbstractBinaryMemcacheDecoder$State[State.READ_CONTENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$memcache$binary$AbstractBinaryMemcacheDecoder$State[State.BAD_MESSAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum State {
        READ_HEADER,
        READ_EXTRAS,
        READ_KEY,
        READ_CONTENT,
        BAD_MESSAGE
    }

    public AbstractBinaryMemcacheDecoder() {
        this(8192);
    }

    private MemcacheContent invalidChunk(Exception exc) {
        this.state = State.BAD_MESSAGE;
        DefaultLastMemcacheContent defaultLastMemcacheContent = new DefaultLastMemcacheContent(Unpooled.EMPTY_BUFFER);
        defaultLastMemcacheContent.setDecoderResult(DecoderResult.failure(exc));
        return defaultLastMemcacheContent;
    }

    private M invalidMessage(Exception exc) {
        this.state = State.BAD_MESSAGE;
        M m2 = (M) buildInvalidMessage();
        m2.setDecoderResult(DecoderResult.failure(exc));
        return m2;
    }

    public abstract M buildInvalidMessage();

    @Override // io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        super.channelInactive(channelHandlerContext);
        resetDecoder();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0077 A[Catch: Exception -> 0x0088, TryCatch #2 {Exception -> 0x0088, blocks: (B:29:0x006f, B:31:0x0077, B:34:0x007e, B:37:0x008b), top: B:73:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:33:0x007d  */
    /* JADX WARN: Code duplicated, block: B:34:0x007e A[Catch: Exception -> 0x0088, TryCatch #2 {Exception -> 0x0088, blocks: (B:29:0x006f, B:31:0x0077, B:34:0x007e, B:37:0x008b), top: B:73:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b5 A[Catch: Exception -> 0x00d2, TryCatch #3 {Exception -> 0x00d2, blocks: (B:38:0x0098, B:42:0x00b5, B:45:0x00ba, B:48:0x00c1, B:50:0x00cc, B:54:0x00d9, B:58:0x00e6, B:53:0x00d4, B:57:0x00e1), top: B:75:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cc A[Catch: Exception -> 0x00d2, TryCatch #3 {Exception -> 0x00d2, blocks: (B:38:0x0098, B:42:0x00b5, B:45:0x00ba, B:48:0x00c1, B:50:0x00cc, B:54:0x00d9, B:58:0x00e6, B:53:0x00d4, B:57:0x00e1), top: B:75:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d4 A[Catch: Exception -> 0x00d2, TryCatch #3 {Exception -> 0x00d2, blocks: (B:38:0x0098, B:42:0x00b5, B:45:0x00ba, B:48:0x00c1, B:50:0x00cc, B:54:0x00d9, B:58:0x00e6, B:53:0x00d4, B:57:0x00e1), top: B:75:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1 A[Catch: Exception -> 0x00d2, TryCatch #3 {Exception -> 0x00d2, blocks: (B:38:0x0098, B:42:0x00b5, B:45:0x00ba, B:48:0x00c1, B:50:0x00cc, B:54:0x00d9, B:58:0x00e6, B:53:0x00d4, B:57:0x00e1), top: B:75:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        short sKeyLength;
        int iKeyLength;
        int i3;
        int i10;
        int i11;
        ByteBuf retainedSlice;
        int i12;
        Object defaultMemcacheContent;
        int i13 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$memcache$binary$AbstractBinaryMemcacheDecoder$State[this.state.ordinal()];
        try {
            try {
                try {
                    if (i13 != 1) {
                        if (i13 != 2) {
                            if (i13 != 3) {
                                if (i13 != 4) {
                                    if (i13 == 5) {
                                        byteBuf.skipBytes(actualReadableBytes());
                                        return;
                                    } else {
                                        throw new Error("Unknown state reached: " + this.state);
                                    }
                                }
                            }
                            iKeyLength = (this.currentMessage.totalBodyLength() - this.currentMessage.keyLength()) - this.currentMessage.extrasLength();
                            i3 = byteBuf.readableBytes();
                            if (iKeyLength <= 0) {
                                list.add(LastMemcacheContent.EMPTY_LAST_CONTENT);
                            } else {
                                if (i3 == 0) {
                                    return;
                                }
                                i10 = this.chunkSize;
                                if (i3 > i10) {
                                    i3 = i10;
                                }
                                i11 = iKeyLength - this.alreadyReadChunkSize;
                                if (i3 > i11) {
                                    i3 = i11;
                                }
                                retainedSlice = byteBuf.readRetainedSlice(i3);
                                i12 = this.alreadyReadChunkSize + i3;
                                this.alreadyReadChunkSize = i12;
                                if (i12 >= iKeyLength) {
                                    defaultMemcacheContent = new DefaultLastMemcacheContent(retainedSlice);
                                } else {
                                    defaultMemcacheContent = new DefaultMemcacheContent(retainedSlice);
                                }
                                list.add(defaultMemcacheContent);
                                if (this.alreadyReadChunkSize < iKeyLength) {
                                    return;
                                }
                            }
                            resetDecoder();
                            this.state = State.READ_HEADER;
                            return;
                        }
                        sKeyLength = this.currentMessage.keyLength();
                        if (sKeyLength > 0) {
                            if (byteBuf.readableBytes() < sKeyLength) {
                                return;
                            } else {
                                this.currentMessage.setKey(byteBuf.readRetainedSlice(sKeyLength));
                            }
                        }
                        list.add(this.currentMessage.retain());
                        this.state = State.READ_CONTENT;
                        iKeyLength = (this.currentMessage.totalBodyLength() - this.currentMessage.keyLength()) - this.currentMessage.extrasLength();
                        i3 = byteBuf.readableBytes();
                        if (iKeyLength <= 0) {
                            list.add(LastMemcacheContent.EMPTY_LAST_CONTENT);
                        } else {
                            if (i3 == 0) {
                                return;
                            }
                            i10 = this.chunkSize;
                            if (i3 > i10) {
                                i3 = i10;
                            }
                            i11 = iKeyLength - this.alreadyReadChunkSize;
                            if (i3 > i11) {
                                i3 = i11;
                            }
                            retainedSlice = byteBuf.readRetainedSlice(i3);
                            i12 = this.alreadyReadChunkSize + i3;
                            this.alreadyReadChunkSize = i12;
                            if (i12 >= iKeyLength) {
                                defaultMemcacheContent = new DefaultLastMemcacheContent(retainedSlice);
                            } else {
                                defaultMemcacheContent = new DefaultMemcacheContent(retainedSlice);
                            }
                            list.add(defaultMemcacheContent);
                            if (this.alreadyReadChunkSize < iKeyLength) {
                                return;
                            }
                        }
                        resetDecoder();
                        this.state = State.READ_HEADER;
                        return;
                    }
                    try {
                        if (byteBuf.readableBytes() < 24) {
                            return;
                        }
                        resetDecoder();
                        this.currentMessage = (M) decodeHeader(byteBuf);
                        this.state = State.READ_EXTRAS;
                    } catch (Exception e10) {
                        resetDecoder();
                        list.add(invalidMessage(e10));
                        return;
                    }
                    iKeyLength = (this.currentMessage.totalBodyLength() - this.currentMessage.keyLength()) - this.currentMessage.extrasLength();
                    i3 = byteBuf.readableBytes();
                    if (iKeyLength <= 0) {
                        list.add(LastMemcacheContent.EMPTY_LAST_CONTENT);
                    } else {
                        if (i3 == 0) {
                            return;
                        }
                        i10 = this.chunkSize;
                        if (i3 > i10) {
                            i3 = i10;
                        }
                        i11 = iKeyLength - this.alreadyReadChunkSize;
                        if (i3 > i11) {
                            i3 = i11;
                        }
                        retainedSlice = byteBuf.readRetainedSlice(i3);
                        i12 = this.alreadyReadChunkSize + i3;
                        this.alreadyReadChunkSize = i12;
                        if (i12 >= iKeyLength) {
                            defaultMemcacheContent = new DefaultLastMemcacheContent(retainedSlice);
                        } else {
                            defaultMemcacheContent = new DefaultMemcacheContent(retainedSlice);
                        }
                        list.add(defaultMemcacheContent);
                        if (this.alreadyReadChunkSize < iKeyLength) {
                            return;
                        }
                    }
                    resetDecoder();
                    this.state = State.READ_HEADER;
                    return;
                } catch (Exception e11) {
                    resetDecoder();
                    list.add(invalidChunk(e11));
                    return;
                }
                sKeyLength = this.currentMessage.keyLength();
                if (sKeyLength > 0) {
                    if (byteBuf.readableBytes() < sKeyLength) {
                        return;
                    } else {
                        this.currentMessage.setKey(byteBuf.readRetainedSlice(sKeyLength));
                    }
                }
                list.add(this.currentMessage.retain());
                this.state = State.READ_CONTENT;
            } catch (Exception e12) {
                resetDecoder();
                list.add(invalidMessage(e12));
                return;
            }
            byte bExtrasLength = this.currentMessage.extrasLength();
            if (bExtrasLength > 0) {
                if (byteBuf.readableBytes() < bExtrasLength) {
                    return;
                } else {
                    this.currentMessage.setExtras(byteBuf.readRetainedSlice(bExtrasLength));
                }
            }
            this.state = State.READ_KEY;
        } catch (Exception e13) {
            resetDecoder();
            list.add(invalidMessage(e13));
        }
    }

    public abstract M decodeHeader(ByteBuf byteBuf);

    public void resetDecoder() {
        M m2 = this.currentMessage;
        if (m2 != null) {
            m2.release();
            this.currentMessage = null;
        }
        this.alreadyReadChunkSize = 0;
    }

    public AbstractBinaryMemcacheDecoder(int i3) {
        this.state = State.READ_HEADER;
        if (i3 < 0) {
            throw new IllegalArgumentException(B.b(i3, "chunkSize must be a positive integer: "));
        }
        this.chunkSize = i3;
    }
}
