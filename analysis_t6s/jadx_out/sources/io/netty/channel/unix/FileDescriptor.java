package io.netty.channel.unix;

import D0.c;
import com.google.android.exoplayer2.AbstractC1141j;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.ThrowableUtil;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class FileDescriptor {
    private static final Errors.NativeIoException READ_ADDRESS_CONNECTION_RESET_EXCEPTION;
    private static final Errors.NativeIoException READ_CONNECTION_RESET_EXCEPTION;
    private static final int STATE_ALL_MASK = 7;
    private static final int STATE_CLOSED_MASK = 1;
    private static final int STATE_INPUT_SHUTDOWN_MASK = 2;
    private static final int STATE_OUTPUT_SHUTDOWN_MASK = 4;
    private static final Errors.NativeIoException WRITEV_ADDRESSES_CONNECTION_RESET_EXCEPTION;
    private static final Errors.NativeIoException WRITEV_CONNECTION_RESET_EXCEPTION;
    private static final Errors.NativeIoException WRITE_ADDRESS_CONNECTION_RESET_EXCEPTION;
    private static final Errors.NativeIoException WRITE_CONNECTION_RESET_EXCEPTION;
    private static final AtomicIntegerFieldUpdater<FileDescriptor> stateUpdater;

    /* JADX INFO: renamed from: fd, reason: collision with root package name */
    final int f32639fd;
    volatile int state;
    private static final ClosedChannelException WRITE_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException) AbstractC1141j.t(FileDescriptor.class, "write(..)");
    private static final ClosedChannelException WRITE_ADDRESS_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException) AbstractC1141j.t(FileDescriptor.class, "writeAddress(..)");
    private static final ClosedChannelException WRITEV_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException) AbstractC1141j.t(FileDescriptor.class, "writev(..)");
    private static final ClosedChannelException WRITEV_ADDRESSES_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException) AbstractC1141j.t(FileDescriptor.class, "writevAddresses(..)");
    private static final ClosedChannelException READ_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException) AbstractC1141j.t(FileDescriptor.class, "read(..)");
    private static final ClosedChannelException READ_ADDRESS_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException) AbstractC1141j.t(FileDescriptor.class, "readAddress(..)");

    static {
        int i3 = Errors.ERRNO_EPIPE_NEGATIVE;
        WRITE_CONNECTION_RESET_EXCEPTION = (Errors.NativeIoException) ThrowableUtil.unknownStackTrace(Errors.newConnectionResetException("syscall:write", i3), FileDescriptor.class, "write(..)");
        WRITE_ADDRESS_CONNECTION_RESET_EXCEPTION = (Errors.NativeIoException) ThrowableUtil.unknownStackTrace(Errors.newConnectionResetException("syscall:write", i3), FileDescriptor.class, "writeAddress(..)");
        WRITEV_CONNECTION_RESET_EXCEPTION = (Errors.NativeIoException) ThrowableUtil.unknownStackTrace(Errors.newConnectionResetException("syscall:writev", i3), FileDescriptor.class, "writev(..)");
        WRITEV_ADDRESSES_CONNECTION_RESET_EXCEPTION = (Errors.NativeIoException) ThrowableUtil.unknownStackTrace(Errors.newConnectionResetException("syscall:writev", i3), FileDescriptor.class, "writeAddresses(..)");
        int i10 = Errors.ERRNO_ECONNRESET_NEGATIVE;
        READ_CONNECTION_RESET_EXCEPTION = (Errors.NativeIoException) ThrowableUtil.unknownStackTrace(Errors.newConnectionResetException("syscall:read", i10), FileDescriptor.class, "read(..)");
        READ_ADDRESS_CONNECTION_RESET_EXCEPTION = (Errors.NativeIoException) ThrowableUtil.unknownStackTrace(Errors.newConnectionResetException("syscall:read", i10), FileDescriptor.class, "readAddress(..)");
        stateUpdater = AtomicIntegerFieldUpdater.newUpdater(FileDescriptor.class, "state");
    }

    public FileDescriptor(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("fd must be >= 0");
        }
        this.f32639fd = i3;
    }

    private static native int close(int i3);

    public static FileDescriptor from(String str) throws IOException {
        ObjectUtil.checkNotNull(str, "path");
        int iOpen = open(str);
        if (iOpen >= 0) {
            return new FileDescriptor(iOpen);
        }
        throw Errors.newIOException("open", iOpen);
    }

    public static int inputShutdown(int i3) {
        return i3 | 2;
    }

    public static boolean isClosed(int i3) {
        return (i3 & 1) != 0;
    }

    public static boolean isInputShutdown(int i3) {
        return (i3 & 2) != 0;
    }

    public static boolean isOutputShutdown(int i3) {
        return (i3 & 4) != 0;
    }

    private static native long newPipe();

    private static native int open(String str);

    public static int outputShutdown(int i3) {
        return i3 | 4;
    }

    public static FileDescriptor[] pipe() throws IOException {
        long jNewPipe = newPipe();
        if (jNewPipe >= 0) {
            return new FileDescriptor[]{new FileDescriptor((int) (jNewPipe >>> 32)), new FileDescriptor((int) jNewPipe)};
        }
        throw Errors.newIOException("newPipe", (int) jNewPipe);
    }

    private static native int read(int i3, ByteBuffer byteBuffer, int i10, int i11);

    private static native int readAddress(int i3, long j, int i10, int i11);

    private static native int write(int i3, ByteBuffer byteBuffer, int i10, int i11);

    private static native int writeAddress(int i3, long j, int i10, int i11);

    private static native long writev(int i3, ByteBuffer[] byteBufferArr, int i10, int i11, long j);

    private static native long writevAddresses(int i3, long j, int i10);

    public final boolean casState(int i3, int i10) {
        return stateUpdater.compareAndSet(this, i3, i10);
    }

    public void close() throws IOException {
        int i3;
        do {
            i3 = this.state;
            if (isClosed(i3)) {
                return;
            }
        } while (!casState(i3, i3 | 7));
        int iClose = close(this.f32639fd);
        if (iClose < 0) {
            throw Errors.newIOException("close", iClose);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FileDescriptor) && this.f32639fd == ((FileDescriptor) obj).f32639fd;
    }

    public int hashCode() {
        return this.f32639fd;
    }

    public final int intValue() {
        return this.f32639fd;
    }

    public boolean isOpen() {
        return !isClosed(this.state);
    }

    public final int read(ByteBuffer byteBuffer, int i3, int i10) throws IOException {
        int i11 = read(this.f32639fd, byteBuffer, i3, i10);
        if (i11 > 0) {
            return i11;
        }
        if (i11 == 0) {
            return -1;
        }
        return Errors.ioResult("read", i11, READ_CONNECTION_RESET_EXCEPTION, READ_CLOSED_CHANNEL_EXCEPTION);
    }

    public final int readAddress(long j, int i3, int i10) throws IOException {
        int address = readAddress(this.f32639fd, j, i3, i10);
        if (address > 0) {
            return address;
        }
        if (address == 0) {
            return -1;
        }
        return Errors.ioResult("readAddress", address, READ_ADDRESS_CONNECTION_RESET_EXCEPTION, READ_ADDRESS_CLOSED_CHANNEL_EXCEPTION);
    }

    public String toString() {
        return c.m(new StringBuilder("FileDescriptor{fd="), this.f32639fd, '}');
    }

    public final int write(ByteBuffer byteBuffer, int i3, int i10) throws IOException {
        int iWrite = write(this.f32639fd, byteBuffer, i3, i10);
        return iWrite >= 0 ? iWrite : Errors.ioResult("write", iWrite, WRITE_CONNECTION_RESET_EXCEPTION, WRITE_CLOSED_CHANNEL_EXCEPTION);
    }

    public final int writeAddress(long j, int i3, int i10) throws IOException {
        int iWriteAddress = writeAddress(this.f32639fd, j, i3, i10);
        return iWriteAddress >= 0 ? iWriteAddress : Errors.ioResult("writeAddress", iWriteAddress, WRITE_ADDRESS_CONNECTION_RESET_EXCEPTION, WRITE_ADDRESS_CLOSED_CHANNEL_EXCEPTION);
    }

    public final long writev(ByteBuffer[] byteBufferArr, int i3, int i10, long j) throws IOException {
        long jWritev = writev(this.f32639fd, byteBufferArr, i3, Math.min(Limits.IOV_MAX, i10), j);
        return jWritev >= 0 ? jWritev : Errors.ioResult("writev", (int) jWritev, WRITEV_CONNECTION_RESET_EXCEPTION, WRITEV_CLOSED_CHANNEL_EXCEPTION);
    }

    public final long writevAddresses(long j, int i3) throws IOException {
        long jWritevAddresses = writevAddresses(this.f32639fd, j, i3);
        return jWritevAddresses >= 0 ? jWritevAddresses : Errors.ioResult("writevAddresses", (int) jWritevAddresses, WRITEV_ADDRESSES_CONNECTION_RESET_EXCEPTION, WRITEV_ADDRESSES_CLOSED_CHANNEL_EXCEPTION);
    }

    public static FileDescriptor from(File file) throws IOException {
        return from(((File) ObjectUtil.checkNotNull(file, "file")).getPath());
    }
}
