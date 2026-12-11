package com.aliyun.alink.h2.netty;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class e extends InternalLoggerFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final NettyHttp2Logger f15063a = new NettyHttp2Logger("NettyLog");

    @Override // io.netty.util.internal.logging.InternalLoggerFactory
    public InternalLogger newInstance(String str) {
        return f15063a;
    }
}
