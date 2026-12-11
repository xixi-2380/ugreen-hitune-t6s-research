package io.netty.channel.epoll;

import com.google.android.exoplayer2.AbstractC1141j;
import io.netty.channel.DefaultFileRegion;
import io.netty.channel.unix.Errors;
import io.netty.channel.unix.NativeInetAddress;
import io.netty.channel.unix.PeerCredentials;
import io.netty.channel.unix.Socket;
import java.io.IOException;
import java.net.InetAddress;
import java.nio.channels.ClosedChannelException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
final class LinuxSocket extends Socket {
    private static final long MAX_UINT32_T = 4294967295L;
    private static final Errors.NativeIoException SENDFILE_CONNECTION_RESET_EXCEPTION = Errors.newConnectionResetException("syscall:sendfile(...)", Errors.ERRNO_EPIPE_NEGATIVE);
    private static final ClosedChannelException SENDFILE_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException) AbstractC1141j.t(Native.class, "sendfile(...)");

    public LinuxSocket(int i3) {
        super(i3);
    }

    private static native PeerCredentials getPeerCredentials(int i3) throws IOException;

    private static native int getTcpDeferAccept(int i3) throws IOException;

    private static native void getTcpInfo(int i3, long[] jArr) throws IOException;

    private static native int getTcpKeepCnt(int i3) throws IOException;

    private static native int getTcpKeepIdle(int i3) throws IOException;

    private static native int getTcpKeepIntvl(int i3) throws IOException;

    private static native int getTcpNotSentLowAt(int i3) throws IOException;

    private static native int getTcpUserTimeout(int i3) throws IOException;

    private static native int isIpFreeBind(int i3) throws IOException;

    private static native int isIpTransparent(int i3) throws IOException;

    private static native int isTcpCork(int i3) throws IOException;

    private static native int isTcpFastOpenConnect(int i3) throws IOException;

    private static native int isTcpQuickAck(int i3) throws IOException;

    public static LinuxSocket newSocketDgram() {
        return new LinuxSocket(Socket.newSocketDgram0());
    }

    public static LinuxSocket newSocketDomain() {
        return new LinuxSocket(Socket.newSocketDomain0());
    }

    public static LinuxSocket newSocketStream() {
        return new LinuxSocket(Socket.newSocketStream0());
    }

    private static native long sendFile(int i3, DefaultFileRegion defaultFileRegion, long j, long j2, long j3) throws IOException;

    private static native void setIpFreeBind(int i3, int i10) throws IOException;

    private static native void setIpTransparent(int i3, int i10) throws IOException;

    private static native void setTcpCork(int i3, int i10) throws IOException;

    private static native void setTcpDeferAccept(int i3, int i10) throws IOException;

    private static native void setTcpFastOpen(int i3, int i10) throws IOException;

    private static native void setTcpFastOpenConnect(int i3, int i10) throws IOException;

    private static native void setTcpKeepCnt(int i3, int i10) throws IOException;

    private static native void setTcpKeepIdle(int i3, int i10) throws IOException;

    private static native void setTcpKeepIntvl(int i3, int i10) throws IOException;

    private static native void setTcpMd5Sig(int i3, byte[] bArr, int i10, byte[] bArr2) throws IOException;

    private static native void setTcpNotSentLowAt(int i3, int i10) throws IOException;

    private static native void setTcpQuickAck(int i3, int i10) throws IOException;

    private static native void setTcpUserTimeout(int i3, int i10) throws IOException;

    public PeerCredentials getPeerCredentials() throws IOException {
        return getPeerCredentials(intValue());
    }

    public int getTcpDeferAccept() throws IOException {
        return getTcpDeferAccept(intValue());
    }

    public void getTcpInfo(EpollTcpInfo epollTcpInfo) throws IOException {
        getTcpInfo(intValue(), epollTcpInfo.info);
    }

    public int getTcpKeepCnt() throws IOException {
        return getTcpKeepCnt(intValue());
    }

    public int getTcpKeepIdle() throws IOException {
        return getTcpKeepIdle(intValue());
    }

    public int getTcpKeepIntvl() throws IOException {
        return getTcpKeepIntvl(intValue());
    }

    public long getTcpNotSentLowAt() throws IOException {
        return ((long) getTcpNotSentLowAt(intValue())) & 4294967295L;
    }

    public int getTcpUserTimeout() throws IOException {
        return getTcpUserTimeout(intValue());
    }

    public boolean isIpFreeBind() throws IOException {
        return isIpFreeBind(intValue()) != 0;
    }

    public boolean isIpTransparent() throws IOException {
        return isIpTransparent(intValue()) != 0;
    }

    public boolean isTcpCork() throws IOException {
        return isTcpCork(intValue()) != 0;
    }

    public boolean isTcpFastOpenConnect() throws IOException {
        return isTcpFastOpenConnect(intValue()) != 0;
    }

    public boolean isTcpQuickAck() throws IOException {
        return isTcpQuickAck(intValue()) != 0;
    }

    public long sendFile(DefaultFileRegion defaultFileRegion, long j, long j2, long j3) throws IOException {
        defaultFileRegion.open();
        long jSendFile = sendFile(intValue(), defaultFileRegion, j, j2, j3);
        return jSendFile >= 0 ? jSendFile : Errors.ioResult("sendfile", (int) jSendFile, SENDFILE_CONNECTION_RESET_EXCEPTION, SENDFILE_CLOSED_CHANNEL_EXCEPTION);
    }

    public void setIpFreeBind(boolean z10) throws IOException {
        setIpFreeBind(intValue(), z10 ? 1 : 0);
    }

    public void setIpTransparent(boolean z10) throws IOException {
        setIpTransparent(intValue(), z10 ? 1 : 0);
    }

    public void setTcpCork(boolean z10) throws IOException {
        setTcpCork(intValue(), z10 ? 1 : 0);
    }

    public void setTcpDeferAccept(int i3) throws IOException {
        setTcpDeferAccept(intValue(), i3);
    }

    public void setTcpFastOpen(int i3) throws IOException {
        setTcpFastOpen(intValue(), i3);
    }

    public void setTcpFastOpenConnect(boolean z10) throws IOException {
        setTcpFastOpenConnect(intValue(), z10 ? 1 : 0);
    }

    public void setTcpKeepCnt(int i3) throws IOException {
        setTcpKeepCnt(intValue(), i3);
    }

    public void setTcpKeepIdle(int i3) throws IOException {
        setTcpKeepIdle(intValue(), i3);
    }

    public void setTcpKeepIntvl(int i3) throws IOException {
        setTcpKeepIntvl(intValue(), i3);
    }

    public void setTcpMd5Sig(InetAddress inetAddress, byte[] bArr) throws IOException {
        NativeInetAddress nativeInetAddressNewInstance = NativeInetAddress.newInstance(inetAddress);
        setTcpMd5Sig(intValue(), nativeInetAddressNewInstance.address(), nativeInetAddressNewInstance.scopeId(), bArr);
    }

    public void setTcpNotSentLowAt(long j) throws IOException {
        if (j < 0 || j > 4294967295L) {
            throw new IllegalArgumentException("tcpNotSentLowAt must be a uint32_t");
        }
        setTcpNotSentLowAt(intValue(), (int) j);
    }

    public void setTcpQuickAck(boolean z10) throws IOException {
        setTcpQuickAck(intValue(), z10 ? 1 : 0);
    }

    public void setTcpUserTimeout(int i3) throws IOException {
        setTcpUserTimeout(intValue(), i3);
    }
}
