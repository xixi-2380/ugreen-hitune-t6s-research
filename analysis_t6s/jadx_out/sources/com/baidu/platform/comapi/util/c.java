package com.baidu.platform.comapi.util;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class c implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19058a;

    public c(String str) {
        this.f19058a = D0.c.k("BaiduMapSDK-", str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, this.f19058a);
    }
}
