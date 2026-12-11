package io.netty.channel.unix;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class IovArray implements ChannelOutboundBuffer.MessageProcessor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int ADDRESS_SIZE;
    private static final int CAPACITY;
    private static final int IOV_SIZE;
    private int count;
    private long maxBytes = Limits.SSIZE_MAX;
    private final long memoryAddress = PlatformDependent.allocateMemory(CAPACITY);
    private long size;

    static {
        int iAddressSize = PlatformDependent.addressSize();
        ADDRESS_SIZE = iAddressSize;
        int i3 = iAddressSize * 2;
        IOV_SIZE = i3;
        CAPACITY = Limits.IOV_MAX * i3;
    }

    public boolean add(ByteBuf byteBuf) {
        if (this.count == Limits.IOV_MAX) {
            return false;
        }
        if (byteBuf.hasMemoryAddress() && byteBuf.nioBufferCount() == 1) {
            int i3 = byteBuf.readableBytes();
            return i3 == 0 || add(byteBuf.memoryAddress(), byteBuf.readerIndex(), i3);
        }
        for (ByteBuffer byteBuffer : byteBuf.nioBuffers()) {
            int iRemaining = byteBuffer.remaining();
            if (iRemaining != 0 && (!add(PlatformDependent.directBufferAddress(byteBuffer), byteBuffer.position(), iRemaining) || this.count == Limits.IOV_MAX)) {
                return false;
            }
        }
        return true;
    }

    public void clear() {
        this.count = 0;
        this.size = 0L;
    }

    public int count() {
        return this.count;
    }

    public void maxBytes(long j) {
        this.maxBytes = Math.min(Limits.SSIZE_MAX, ObjectUtil.checkPositive(j, "maxBytes"));
    }

    public long memoryAddress(int i3) {
        return this.memoryAddress + ((long) (IOV_SIZE * i3));
    }

    @Override // io.netty.channel.ChannelOutboundBuffer.MessageProcessor
    public boolean processMessage(Object obj) throws Exception {
        return (obj instanceof ByteBuf) && add((ByteBuf) obj);
    }

    public void release() {
        PlatformDependent.freeMemory(this.memoryAddress);
    }

    public long size() {
        return this.size;
    }

    public long maxBytes() {
        return this.maxBytes;
    }

    private boolean add(long j, int i3, int i10) {
        long jMemoryAddress = memoryAddress(this.count);
        int i11 = ADDRESS_SIZE;
        long j2 = ((long) i11) + jMemoryAddress;
        long j3 = i10;
        long j9 = this.maxBytes - j3;
        long j10 = this.size;
        if (j9 < j10 && this.count > 0) {
            return false;
        }
        this.size = j10 + j3;
        this.count++;
        if (i11 == 8) {
            PlatformDependent.putLong(jMemoryAddress, j + ((long) i3));
            PlatformDependent.putLong(j2, j3);
        } else {
            PlatformDependent.putInt(jMemoryAddress, ((int) j) + i3);
            PlatformDependent.putInt(j2, i10);
        }
        return true;
    }
}
