package com.aliyun.alink.h2.netty;

import io.netty.channel.ChannelInitializer;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.ssl.SslHandler;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d extends ChannelInitializer<SocketChannel> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f15059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15060b;
    private SSLContext c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TrustManager f15061d = new X509TrustManager() { // from class: com.aliyun.alink.h2.netty.d.1
        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateNotYetValidException, CertificateExpiredException {
            for (X509Certificate x509Certificate : x509CertificateArr) {
                x509Certificate.checkValidity();
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }
    };

    public d(c cVar, boolean z10) {
        this.f15060b = false;
        this.f15059a = cVar;
        this.f15060b = z10;
    }

    @Override // io.netty.channel.ChannelInitializer
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void initChannel(SocketChannel socketChannel) throws NoSuchAlgorithmException, KeyManagementException {
        com.aliyun.alink.h2.b.a.b("NettyHttp2Initializer", "init http2 handler. enable SSL : " + this.f15060b);
        if (this.f15060b) {
            if (this.c == null) {
                SSLContext sSLContext = SSLContext.getInstance("TLSv1.2");
                this.c = sSLContext;
                sSLContext.init(null, a(), null);
            }
            SSLEngine sSLEngineCreateSSLEngine = this.c.createSSLEngine();
            sSLEngineCreateSSLEngine.setUseClientMode(true);
            socketChannel.pipeline().addLast(new SslHandler(sSLEngineCreateSSLEngine));
        }
        socketChannel.pipeline().addLast(this.f15059a.build());
    }

    public final TrustManager[] a() {
        return new TrustManager[]{this.f15061d};
    }
}
