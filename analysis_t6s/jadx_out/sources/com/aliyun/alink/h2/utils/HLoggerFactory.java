package com.aliyun.alink.h2.utils;

import com.aliyun.alink.h2.b.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class HLoggerFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ILogger f15137a = null;

    public ILogger getInstance(String str) {
        ILogger iLogger = this.f15137a;
        return iLogger != null ? iLogger : new c(str);
    }

    public void setLogger(ILogger iLogger) {
        this.f15137a = iLogger;
    }
}
