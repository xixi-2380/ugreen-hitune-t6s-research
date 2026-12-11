package io.netty.channel.epoll;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
final class NativeStaticallyReferencedJniMethods {
    private NativeStaticallyReferencedJniMethods() {
    }

    public static native int epollerr();

    public static native int epollet();

    public static native int epollin();

    public static native int epollout();

    public static native int epollrdhup();

    public static native int iovMax();

    public static native boolean isSupportingSendmmsg();

    public static native boolean isSupportingTcpFastopen();

    public static native String kernelVersion();

    public static native long ssizeMax();

    public static native int tcpMd5SigMaxKeyLen();

    public static native int uioMaxIov();
}
