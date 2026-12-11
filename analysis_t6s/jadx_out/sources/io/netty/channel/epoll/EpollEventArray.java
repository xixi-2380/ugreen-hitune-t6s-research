package io.netty.channel.epoll;

import io.netty.util.internal.PlatformDependent;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
final class EpollEventArray {
    private int length;
    private long memoryAddress;
    private static final int EPOLL_EVENT_SIZE = Native.sizeofEpollEvent();
    private static final int EPOLL_DATA_OFFSET = Native.offsetofEpollData();

    public EpollEventArray(int i3) {
        if (i3 < 1) {
            throw new IllegalArgumentException(B.b(i3, "length must be >= 1 but was "));
        }
        this.length = i3;
        this.memoryAddress = allocate(i3);
    }

    private static long allocate(int i3) {
        return PlatformDependent.allocateMemory(i3 * EPOLL_EVENT_SIZE);
    }

    public int events(int i3) {
        return PlatformDependent.getInt(this.memoryAddress + ((long) (i3 * EPOLL_EVENT_SIZE)));
    }

    public int fd(int i3) {
        return PlatformDependent.getInt(this.memoryAddress + ((long) (i3 * EPOLL_EVENT_SIZE)) + ((long) EPOLL_DATA_OFFSET));
    }

    public void free() {
        PlatformDependent.freeMemory(this.memoryAddress);
    }

    public void increase() {
        this.length <<= 1;
        free();
        this.memoryAddress = allocate(this.length);
    }

    public int length() {
        return this.length;
    }

    public long memoryAddress() {
        return this.memoryAddress;
    }
}
