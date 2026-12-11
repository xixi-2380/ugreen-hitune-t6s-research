package com.aliyun.alink.h2.netty;

import com.aliyun.alink.linksdk.tools.BuildConfig;
import com.quick.qt.analytics.pro.j;
import io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder;
import io.netty.handler.codec.http2.Http2ConnectionDecoder;
import io.netty.handler.codec.http2.Http2ConnectionEncoder;
import io.netty.handler.codec.http2.Http2FrameLogger;
import io.netty.handler.codec.http2.Http2Settings;
import io.netty.handler.logging.LogLevel;
import io.netty.util.internal.logging.InternalLoggerFactory;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c extends AbstractHttp2ConnectionHandlerBuilder<b, c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f15057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15058b = BuildConfig.BUILD_TYPE;
    private Map<String, LogLevel> c = new HashMap<String, LogLevel>() { // from class: com.aliyun.alink.h2.netty.NettyHttp2HandlerBuilder$1
        {
            put("trace", LogLevel.TRACE);
            put(BuildConfig.BUILD_TYPE, LogLevel.DEBUG);
            put("info", LogLevel.INFO);
            put("warn", LogLevel.WARN);
            put(j.ai, LogLevel.ERROR);
        }
    };

    public c(long j) {
        this.f15057a = j;
        frameLogger(b());
    }

    private Http2FrameLogger b() {
        LogLevel logLevel = this.c.get(this.f15058b.toLowerCase());
        if (logLevel == null) {
            logLevel = LogLevel.INFO;
        }
        InternalLoggerFactory.setDefaultFactory(new e());
        return new Http2FrameLogger(logLevel, (Class<?>) e.class);
    }

    @Override // io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b build() {
        return (b) super.build();
    }

    @Override // io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder
    public boolean isServer() {
        return false;
    }

    @Override // io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b build(Http2ConnectionDecoder http2ConnectionDecoder, Http2ConnectionEncoder http2ConnectionEncoder, Http2Settings http2Settings) {
        b bVar = new b(http2ConnectionDecoder, http2ConnectionEncoder, http2Settings, this.f15057a);
        frameListener(bVar);
        initialSettings().pushEnabled(true);
        initialSettings().initialWindowSize(Pow2.MAX_POW2);
        initialSettings().maxFrameSize(1048576);
        return bVar;
    }
}
