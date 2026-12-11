package com.aliyun.alink.linksdk.tmp.utils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class SingleInstance<T> {
    protected volatile T mInstance;

    public abstract T create();

    public final T getInstance() {
        if (this.mInstance == null) {
            synchronized (this) {
                try {
                    if (this.mInstance == null) {
                        this.mInstance = create();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.mInstance;
    }
}
