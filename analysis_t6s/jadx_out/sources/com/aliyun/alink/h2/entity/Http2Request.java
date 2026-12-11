package com.aliyun.alink.h2.entity;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class Http2Request extends BaseHttpEntity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f15052a = true;

    public boolean isEndOfStream() {
        return this.f15052a;
    }

    public void setEndOfStream(boolean z10) {
        this.f15052a = z10;
    }
}
