package io.netty.channel.kqueue;

import D0.c;
import io.netty.channel.unix.Limits;
import io.netty.util.internal.PlatformDependent;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
final class NativeLongArray {
    private int capacity;
    private long memoryAddress;
    private int size;

    public NativeLongArray(int i3) {
        if (i3 < 1) {
            throw new IllegalArgumentException(B.b(i3, "capacity must be >= 1 but was "));
        }
        this.memoryAddress = PlatformDependent.allocateMemory(Limits.SIZEOF_JLONG * i3);
        this.capacity = i3;
    }

    private void checkSize() {
        if (this.size == this.capacity) {
            realloc();
        }
    }

    private long memoryOffset(int i3) {
        return this.memoryAddress + ((long) (i3 * Limits.SIZEOF_JLONG));
    }

    private void realloc() {
        int i3 = this.capacity;
        int i10 = i3 <= 65536 ? i3 << 1 : (i3 + i3) >> 1;
        long jReallocateMemory = PlatformDependent.reallocateMemory(this.memoryAddress, Limits.SIZEOF_JLONG * i10);
        if (jReallocateMemory != 0) {
            this.memoryAddress = jReallocateMemory;
            this.capacity = i10;
        } else {
            StringBuilder sbP = c.p(i10, "unable to allocate ", " new bytes! Existing capacity is: ");
            sbP.append(this.capacity);
            throw new OutOfMemoryError(sbP.toString());
        }
    }

    public void add(long j) {
        checkSize();
        int i3 = this.size;
        this.size = i3 + 1;
        PlatformDependent.putLong(memoryOffset(i3), j);
    }

    public void clear() {
        this.size = 0;
    }

    public void free() {
        PlatformDependent.freeMemory(this.memoryAddress);
        this.memoryAddress = 0L;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public long memoryAddress() {
        return this.memoryAddress;
    }

    public long memoryAddressEnd() {
        return memoryOffset(this.size);
    }

    public String toString() {
        return "memoryAddress: " + this.memoryAddress + " capacity: " + this.capacity + " size: " + this.size;
    }
}
