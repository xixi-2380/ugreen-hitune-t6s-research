package io.netty.channel.unix;

import D0.c;
import com.google.android.exoplayer2.AbstractC1141j;
import io.netty.channel.ChannelException;
import io.netty.util.CharsetUtil;
import io.netty.util.NetUtil;
import io.netty.util.internal.ThrowableUtil;
import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PortUnreachableException;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class Socket extends FileDescriptor {
    private static final Errors.NativeIoException CONNECTION_RESET_EXCEPTION_SENDMSG;
    private static final Errors.NativeIoException CONNECTION_RESET_SHUTDOWN_EXCEPTION;
    private static final Errors.NativeConnectException CONNECT_REFUSED_EXCEPTION;
    private static final Errors.NativeConnectException FINISH_CONNECT_REFUSED_EXCEPTION;
    private static final AtomicBoolean INITIALIZED;
    private static final Errors.NativeIoException SEND_TO_ADDRESS_CONNECTION_RESET_EXCEPTION;
    private static final Errors.NativeIoException SEND_TO_CONNECTION_RESET_EXCEPTION;
    public static final int UDS_SUN_PATH_SIZE;
    private static final ClosedChannelException SHUTDOWN_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException) AbstractC1141j.t(Socket.class, "shutdown(..)");
    private static final ClosedChannelException SEND_TO_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException) AbstractC1141j.t(Socket.class, "sendTo(..)");
    private static final ClosedChannelException SEND_TO_ADDRESS_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException) AbstractC1141j.t(Socket.class, "sendToAddress(..)");
    private static final ClosedChannelException SEND_TO_ADDRESSES_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException) AbstractC1141j.t(Socket.class, "sendToAddresses(..)");

    static {
        int i3 = Errors.ERRNO_EPIPE_NEGATIVE;
        SEND_TO_CONNECTION_RESET_EXCEPTION = (Errors.NativeIoException) ThrowableUtil.unknownStackTrace(Errors.newConnectionResetException("syscall:sendto", i3), Socket.class, "sendTo(..)");
        SEND_TO_ADDRESS_CONNECTION_RESET_EXCEPTION = (Errors.NativeIoException) ThrowableUtil.unknownStackTrace(Errors.newConnectionResetException("syscall:sendto", i3), Socket.class, "sendToAddress");
        CONNECTION_RESET_EXCEPTION_SENDMSG = (Errors.NativeIoException) ThrowableUtil.unknownStackTrace(Errors.newConnectionResetException("syscall:sendmsg", i3), Socket.class, "sendToAddresses(..)");
        CONNECTION_RESET_SHUTDOWN_EXCEPTION = (Errors.NativeIoException) ThrowableUtil.unknownStackTrace(Errors.newConnectionResetException("syscall:shutdown", Errors.ERRNO_ECONNRESET_NEGATIVE), Socket.class, "shutdown");
        int i10 = Errors.ERROR_ECONNREFUSED_NEGATIVE;
        FINISH_CONNECT_REFUSED_EXCEPTION = (Errors.NativeConnectException) ThrowableUtil.unknownStackTrace(new Errors.NativeConnectException("syscall:getsockopt", i10), Socket.class, "finishConnect(..)");
        CONNECT_REFUSED_EXCEPTION = (Errors.NativeConnectException) ThrowableUtil.unknownStackTrace(new Errors.NativeConnectException("syscall:connect", i10), Socket.class, "connect(..)");
        UDS_SUN_PATH_SIZE = LimitsStaticallyReferencedJniMethods.udsSunPathSize();
        INITIALIZED = new AtomicBoolean();
    }

    public Socket(int i3) {
        super(i3);
    }

    private static native int accept(int i3, byte[] bArr);

    private static native int bind(int i3, byte[] bArr, int i10, int i11);

    private static native int bindDomainSocket(int i3, byte[] bArr);

    private static native int connect(int i3, byte[] bArr, int i10, int i11);

    private static native int connectDomainSocket(int i3, byte[] bArr);

    private static native int disconnect(int i3);

    private static native int finishConnect(int i3);

    private static native int getReceiveBufferSize(int i3) throws IOException;

    private static native int getSendBufferSize(int i3) throws IOException;

    private static native int getSoError(int i3) throws IOException;

    private static native int getSoLinger(int i3) throws IOException;

    private static native int getTrafficClass(int i3) throws IOException;

    public static void initialize() {
        if (INITIALIZED.compareAndSet(false, true)) {
            initialize(NetUtil.isIpV4StackPreferred());
        }
    }

    private static native void initialize(boolean z10);

    private static native int isBroadcast(int i3) throws IOException;

    private static native int isKeepAlive(int i3) throws IOException;

    private static native int isReuseAddress(int i3) throws IOException;

    private static native int isReusePort(int i3) throws IOException;

    private static native int isTcpNoDelay(int i3) throws IOException;

    private static native int listen(int i3, int i10);

    private static native byte[] localAddress(int i3);

    public static Socket newSocketDgram() {
        return new Socket(newSocketDgram0());
    }

    public static int newSocketDgram0() {
        int iNewSocketDgramFd = newSocketDgramFd();
        if (iNewSocketDgramFd >= 0) {
            return iNewSocketDgramFd;
        }
        throw new ChannelException(Errors.newIOException("newSocketDgram", iNewSocketDgramFd));
    }

    private static native int newSocketDgramFd();

    public static Socket newSocketDomain() {
        return new Socket(newSocketDomain0());
    }

    public static int newSocketDomain0() {
        int iNewSocketDomainFd = newSocketDomainFd();
        if (iNewSocketDomainFd >= 0) {
            return iNewSocketDomainFd;
        }
        throw new ChannelException(Errors.newIOException("newSocketDomain", iNewSocketDomainFd));
    }

    private static native int newSocketDomainFd();

    public static Socket newSocketStream() {
        return new Socket(newSocketStream0());
    }

    public static int newSocketStream0() {
        int iNewSocketStreamFd = newSocketStreamFd();
        if (iNewSocketStreamFd >= 0) {
            return iNewSocketStreamFd;
        }
        throw new ChannelException(Errors.newIOException("newSocketStream", iNewSocketStreamFd));
    }

    private static native int newSocketStreamFd();

    private static native int recvFd(int i3);

    private static native DatagramSocketAddress recvFrom(int i3, ByteBuffer byteBuffer, int i10, int i11) throws IOException;

    private static native DatagramSocketAddress recvFromAddress(int i3, long j, int i10, int i11) throws IOException;

    private static native byte[] remoteAddress(int i3);

    private static native int sendFd(int i3, int i10);

    private static native int sendTo(int i3, ByteBuffer byteBuffer, int i10, int i11, byte[] bArr, int i12, int i13);

    private static native int sendToAddress(int i3, long j, int i10, int i11, byte[] bArr, int i12, int i13);

    private static native int sendToAddresses(int i3, long j, int i10, byte[] bArr, int i11, int i12);

    private static native void setBroadcast(int i3, int i10) throws IOException;

    private static native void setKeepAlive(int i3, int i10) throws IOException;

    private static native void setReceiveBufferSize(int i3, int i10) throws IOException;

    private static native void setReuseAddress(int i3, int i10) throws IOException;

    private static native void setReusePort(int i3, int i10) throws IOException;

    private static native void setSendBufferSize(int i3, int i10) throws IOException;

    private static native void setSoLinger(int i3, int i10) throws IOException;

    private static native void setTcpNoDelay(int i3, int i10) throws IOException;

    private static native void setTrafficClass(int i3, int i10) throws IOException;

    private static native int shutdown(int i3, boolean z10, boolean z11);

    public final int accept(byte[] bArr) throws IOException {
        int iAccept = accept(this.f32639fd, bArr);
        if (iAccept >= 0) {
            return iAccept;
        }
        if (iAccept == Errors.ERRNO_EAGAIN_NEGATIVE || iAccept == Errors.ERRNO_EWOULDBLOCK_NEGATIVE) {
            return -1;
        }
        throw Errors.newIOException("accept", iAccept);
    }

    public final void bind(SocketAddress socketAddress) throws IOException {
        if (socketAddress instanceof InetSocketAddress) {
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddress;
            NativeInetAddress nativeInetAddressNewInstance = NativeInetAddress.newInstance(inetSocketAddress.getAddress());
            int iBind = bind(this.f32639fd, nativeInetAddressNewInstance.address, nativeInetAddressNewInstance.scopeId, inetSocketAddress.getPort());
            if (iBind < 0) {
                throw Errors.newIOException("bind", iBind);
            }
            return;
        }
        if (!(socketAddress instanceof DomainSocketAddress)) {
            throw new Error("Unexpected SocketAddress implementation " + socketAddress);
        }
        int iBindDomainSocket = bindDomainSocket(this.f32639fd, ((DomainSocketAddress) socketAddress).path().getBytes(CharsetUtil.UTF_8));
        if (iBindDomainSocket < 0) {
            throw Errors.newIOException("bind", iBindDomainSocket);
        }
    }

    public final boolean connect(SocketAddress socketAddress) throws IOException {
        int iConnectDomainSocket;
        if (socketAddress instanceof InetSocketAddress) {
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddress;
            NativeInetAddress nativeInetAddressNewInstance = NativeInetAddress.newInstance(inetSocketAddress.getAddress());
            iConnectDomainSocket = connect(this.f32639fd, nativeInetAddressNewInstance.address, nativeInetAddressNewInstance.scopeId, inetSocketAddress.getPort());
        } else {
            if (!(socketAddress instanceof DomainSocketAddress)) {
                throw new Error("Unexpected SocketAddress implementation " + socketAddress);
            }
            iConnectDomainSocket = connectDomainSocket(this.f32639fd, ((DomainSocketAddress) socketAddress).path().getBytes(CharsetUtil.UTF_8));
        }
        if (iConnectDomainSocket >= 0) {
            return true;
        }
        if (iConnectDomainSocket == Errors.ERRNO_EINPROGRESS_NEGATIVE) {
            return false;
        }
        Errors.throwConnectException("connect", CONNECT_REFUSED_EXCEPTION, iConnectDomainSocket);
        return true;
    }

    public final void disconnect() throws IOException {
        int iDisconnect = disconnect(this.f32639fd);
        if (iDisconnect < 0) {
            Errors.throwConnectException("disconnect", FINISH_CONNECT_REFUSED_EXCEPTION, iDisconnect);
        }
    }

    public final boolean finishConnect() throws IOException {
        int iFinishConnect = finishConnect(this.f32639fd);
        if (iFinishConnect >= 0) {
            return true;
        }
        if (iFinishConnect == Errors.ERRNO_EINPROGRESS_NEGATIVE) {
            return false;
        }
        Errors.throwConnectException("finishConnect", FINISH_CONNECT_REFUSED_EXCEPTION, iFinishConnect);
        return true;
    }

    public final int getReceiveBufferSize() throws IOException {
        return getReceiveBufferSize(this.f32639fd);
    }

    public final int getSendBufferSize() throws IOException {
        return getSendBufferSize(this.f32639fd);
    }

    public final int getSoError() throws IOException {
        return getSoError(this.f32639fd);
    }

    public final int getSoLinger() throws IOException {
        return getSoLinger(this.f32639fd);
    }

    public final int getTrafficClass() throws IOException {
        return getTrafficClass(this.f32639fd);
    }

    public final boolean isBroadcast() throws IOException {
        return isBroadcast(this.f32639fd) != 0;
    }

    public final boolean isInputShutdown() {
        return FileDescriptor.isInputShutdown(this.state);
    }

    public final boolean isKeepAlive() throws IOException {
        return isKeepAlive(this.f32639fd) != 0;
    }

    public final boolean isOutputShutdown() {
        return FileDescriptor.isOutputShutdown(this.state);
    }

    public final boolean isReuseAddress() throws IOException {
        return isReuseAddress(this.f32639fd) != 0;
    }

    public final boolean isReusePort() throws IOException {
        return isReusePort(this.f32639fd) != 0;
    }

    public final boolean isShutdown() {
        int i3 = this.state;
        return FileDescriptor.isInputShutdown(i3) && FileDescriptor.isOutputShutdown(i3);
    }

    public final boolean isTcpNoDelay() throws IOException {
        return isTcpNoDelay(this.f32639fd) != 0;
    }

    public final void listen(int i3) throws IOException {
        int iListen = listen(this.f32639fd, i3);
        if (iListen < 0) {
            throw Errors.newIOException("listen", iListen);
        }
    }

    public final InetSocketAddress localAddress() {
        byte[] bArrLocalAddress = localAddress(this.f32639fd);
        if (bArrLocalAddress == null) {
            return null;
        }
        return NativeInetAddress.address(bArrLocalAddress, 0, bArrLocalAddress.length);
    }

    public final int recvFd() throws IOException {
        int iRecvFd = recvFd(this.f32639fd);
        if (iRecvFd > 0) {
            return iRecvFd;
        }
        if (iRecvFd == 0) {
            return -1;
        }
        if (iRecvFd == Errors.ERRNO_EAGAIN_NEGATIVE || iRecvFd == Errors.ERRNO_EWOULDBLOCK_NEGATIVE) {
            return 0;
        }
        throw Errors.newIOException("recvFd", iRecvFd);
    }

    public final DatagramSocketAddress recvFrom(ByteBuffer byteBuffer, int i3, int i10) throws IOException {
        return recvFrom(this.f32639fd, byteBuffer, i3, i10);
    }

    public final DatagramSocketAddress recvFromAddress(long j, int i3, int i10) throws IOException {
        return recvFromAddress(this.f32639fd, j, i3, i10);
    }

    public final InetSocketAddress remoteAddress() {
        byte[] bArrRemoteAddress = remoteAddress(this.f32639fd);
        if (bArrRemoteAddress == null) {
            return null;
        }
        return NativeInetAddress.address(bArrRemoteAddress, 0, bArrRemoteAddress.length);
    }

    public final int sendFd(int i3) throws IOException {
        int iSendFd = sendFd(this.f32639fd, i3);
        if (iSendFd >= 0) {
            return iSendFd;
        }
        if (iSendFd == Errors.ERRNO_EAGAIN_NEGATIVE || iSendFd == Errors.ERRNO_EWOULDBLOCK_NEGATIVE) {
            return -1;
        }
        throw Errors.newIOException("sendFd", iSendFd);
    }

    public final int sendTo(ByteBuffer byteBuffer, int i3, int i10, InetAddress inetAddress, int i11) throws IOException {
        byte[] bArrIpv4MappedIpv6Address;
        int scopeId;
        if (inetAddress instanceof Inet6Address) {
            bArrIpv4MappedIpv6Address = inetAddress.getAddress();
            scopeId = ((Inet6Address) inetAddress).getScopeId();
        } else {
            bArrIpv4MappedIpv6Address = NativeInetAddress.ipv4MappedIpv6Address(inetAddress.getAddress());
            scopeId = 0;
        }
        int iSendTo = sendTo(this.f32639fd, byteBuffer, i3, i10, bArrIpv4MappedIpv6Address, scopeId, i11);
        if (iSendTo >= 0) {
            return iSendTo;
        }
        if (iSendTo != Errors.ERROR_ECONNREFUSED_NEGATIVE) {
            return Errors.ioResult("sendTo", iSendTo, SEND_TO_CONNECTION_RESET_EXCEPTION, SEND_TO_CLOSED_CHANNEL_EXCEPTION);
        }
        throw new PortUnreachableException("sendTo failed");
    }

    public final int sendToAddress(long j, int i3, int i10, InetAddress inetAddress, int i11) throws IOException {
        byte[] bArrIpv4MappedIpv6Address;
        int scopeId;
        if (inetAddress instanceof Inet6Address) {
            bArrIpv4MappedIpv6Address = inetAddress.getAddress();
            scopeId = ((Inet6Address) inetAddress).getScopeId();
        } else {
            bArrIpv4MappedIpv6Address = NativeInetAddress.ipv4MappedIpv6Address(inetAddress.getAddress());
            scopeId = 0;
        }
        int iSendToAddress = sendToAddress(this.f32639fd, j, i3, i10, bArrIpv4MappedIpv6Address, scopeId, i11);
        if (iSendToAddress >= 0) {
            return iSendToAddress;
        }
        if (iSendToAddress != Errors.ERROR_ECONNREFUSED_NEGATIVE) {
            return Errors.ioResult("sendToAddress", iSendToAddress, SEND_TO_ADDRESS_CONNECTION_RESET_EXCEPTION, SEND_TO_ADDRESS_CLOSED_CHANNEL_EXCEPTION);
        }
        throw new PortUnreachableException("sendToAddress failed");
    }

    public final int sendToAddresses(long j, int i3, InetAddress inetAddress, int i10) throws IOException {
        byte[] bArrIpv4MappedIpv6Address;
        int scopeId;
        if (inetAddress instanceof Inet6Address) {
            bArrIpv4MappedIpv6Address = inetAddress.getAddress();
            scopeId = ((Inet6Address) inetAddress).getScopeId();
        } else {
            bArrIpv4MappedIpv6Address = NativeInetAddress.ipv4MappedIpv6Address(inetAddress.getAddress());
            scopeId = 0;
        }
        int iSendToAddresses = sendToAddresses(this.f32639fd, j, i3, bArrIpv4MappedIpv6Address, scopeId, i10);
        if (iSendToAddresses >= 0) {
            return iSendToAddresses;
        }
        if (iSendToAddresses != Errors.ERROR_ECONNREFUSED_NEGATIVE) {
            return Errors.ioResult("sendToAddresses", iSendToAddresses, CONNECTION_RESET_EXCEPTION_SENDMSG, SEND_TO_ADDRESSES_CLOSED_CHANNEL_EXCEPTION);
        }
        throw new PortUnreachableException("sendToAddresses failed");
    }

    public final void setBroadcast(boolean z10) throws IOException {
        setBroadcast(this.f32639fd, z10 ? 1 : 0);
    }

    public final void setKeepAlive(boolean z10) throws IOException {
        setKeepAlive(this.f32639fd, z10 ? 1 : 0);
    }

    public final void setReceiveBufferSize(int i3) throws IOException {
        setReceiveBufferSize(this.f32639fd, i3);
    }

    public final void setReuseAddress(boolean z10) throws IOException {
        setReuseAddress(this.f32639fd, z10 ? 1 : 0);
    }

    public final void setReusePort(boolean z10) throws IOException {
        setReusePort(this.f32639fd, z10 ? 1 : 0);
    }

    public final void setSendBufferSize(int i3) throws IOException {
        setSendBufferSize(this.f32639fd, i3);
    }

    public final void setSoLinger(int i3) throws IOException {
        setSoLinger(this.f32639fd, i3);
    }

    public final void setTcpNoDelay(boolean z10) throws IOException {
        setTcpNoDelay(this.f32639fd, z10 ? 1 : 0);
    }

    public final void setTrafficClass(int i3) throws IOException {
        setTrafficClass(this.f32639fd, i3);
    }

    public final void shutdown() throws IOException {
        shutdown(true, true);
    }

    @Override // io.netty.channel.unix.FileDescriptor
    public String toString() {
        return c.m(new StringBuilder("Socket{fd="), this.f32639fd, '}');
    }

    public final void shutdown(boolean z10, boolean z11) throws IOException {
        int i3;
        int iInputShutdown;
        do {
            i3 = this.state;
            if (FileDescriptor.isClosed(i3)) {
                throw new ClosedChannelException();
            }
            iInputShutdown = (!z10 || FileDescriptor.isInputShutdown(i3)) ? i3 : FileDescriptor.inputShutdown(i3);
            if (z11 && !FileDescriptor.isOutputShutdown(iInputShutdown)) {
                iInputShutdown = FileDescriptor.outputShutdown(iInputShutdown);
            }
            if (iInputShutdown == i3) {
                return;
            }
        } while (!casState(i3, iInputShutdown));
        int iShutdown = shutdown(this.f32639fd, z10, z11);
        if (iShutdown < 0) {
            Errors.ioResult("shutdown", iShutdown, CONNECTION_RESET_SHUTDOWN_EXCEPTION, SHUTDOWN_CLOSED_CHANNEL_EXCEPTION);
        }
    }
}
