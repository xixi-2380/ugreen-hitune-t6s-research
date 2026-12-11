package io.netty.channel.kqueue;

import D0.c;
import io.netty.util.internal.PlatformDependent;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
final class KQueueEventArray {
    private int capacity;
    private long memoryAddress;
    private int size;
    private static final int KQUEUE_EVENT_SIZE = Native.sizeofKEvent();
    private static final int KQUEUE_IDENT_OFFSET = Native.offsetofKEventIdent();
    private static final int KQUEUE_FILTER_OFFSET = Native.offsetofKEventFilter();
    private static final int KQUEUE_FFLAGS_OFFSET = Native.offsetofKEventFFlags();
    private static final int KQUEUE_FLAGS_OFFSET = Native.offsetofKEventFlags();
    private static final int KQUEUE_DATA_OFFSET = Native.offsetofKeventData();

    public KQueueEventArray(int i3) {
        if (i3 < 1) {
            throw new IllegalArgumentException(B.b(i3, "capacity must be >= 1 but was "));
        }
        this.memoryAddress = PlatformDependent.allocateMemory(KQUEUE_EVENT_SIZE * i3);
        this.capacity = i3;
    }

    private void checkSize() {
        if (this.size == this.capacity) {
            realloc(true);
        }
    }

    public static native void deleteGlobalRefs(long j, long j2);

    private static native void evSet(long j, AbstractKQueueChannel abstractKQueueChannel, int i3, short s10, short s11, int i10);

    private static native AbstractKQueueChannel getChannel(long j);

    public int capacity() {
        return this.capacity;
    }

    public AbstractKQueueChannel channel(int i3) {
        return getChannel(getKEventOffset(i3));
    }

    public void clear() {
        this.size = 0;
    }

    public long data(int i3) {
        return PlatformDependent.getLong(getKEventOffset(i3) + ((long) KQUEUE_DATA_OFFSET));
    }

    public void evSet(AbstractKQueueChannel abstractKQueueChannel, short s10, short s11, int i3) {
        checkSize();
        int i10 = this.size;
        this.size = i10 + 1;
        evSet(getKEventOffset(i10), abstractKQueueChannel, abstractKQueueChannel.socket.intValue(), s10, s11, i3);
    }

    public int fd(int i3) {
        return PlatformDependent.getInt(getKEventOffset(i3) + ((long) KQUEUE_IDENT_OFFSET));
    }

    public short fflags(int i3) {
        return PlatformDependent.getShort(getKEventOffset(i3) + ((long) KQUEUE_FFLAGS_OFFSET));
    }

    public short filter(int i3) {
        return PlatformDependent.getShort(getKEventOffset(i3) + ((long) KQUEUE_FILTER_OFFSET));
    }

    public short flags(int i3) {
        return PlatformDependent.getShort(getKEventOffset(i3) + ((long) KQUEUE_FLAGS_OFFSET));
    }

    public void free() {
        PlatformDependent.freeMemory(this.memoryAddress);
        this.capacity = 0;
        this.size = 0;
        this.memoryAddress = 0;
    }

    public long getKEventOffset(int i3) {
        return this.memoryAddress + ((long) (i3 * KQUEUE_EVENT_SIZE));
    }

    public long memoryAddress() {
        return this.memoryAddress;
    }

    public void realloc(boolean z10) {
        int i3 = this.capacity;
        int i10 = i3 <= 65536 ? i3 << 1 : (i3 + i3) >> 1;
        long jReallocateMemory = PlatformDependent.reallocateMemory(this.memoryAddress, KQUEUE_EVENT_SIZE * i10);
        if (jReallocateMemory != 0) {
            this.memoryAddress = jReallocateMemory;
            this.capacity = i10;
        } else if (z10) {
            StringBuilder sbP = c.p(i10, "unable to allocate ", " new bytes! Existing capacity is: ");
            sbP.append(this.capacity);
            throw new OutOfMemoryError(sbP.toString());
        }
    }

    public int size() {
        return this.size;
    }
}
