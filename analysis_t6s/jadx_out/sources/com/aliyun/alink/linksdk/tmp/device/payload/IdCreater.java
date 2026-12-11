package com.aliyun.alink.linksdk.tmp.device.payload;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class IdCreater {
    private static volatile IdCreater mInstance;
    private AtomicInteger mId = new AtomicInteger(0);

    private IdCreater() {
    }

    public static IdCreater getInstance() {
        if (mInstance == null) {
            synchronized (IdCreater.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new IdCreater();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    public int getNextId() {
        int iIncrementAndGet = this.mId.incrementAndGet();
        if (iIncrementAndGet > 1000000000) {
            this.mId.set(0);
        }
        return iIncrementAndGet;
    }
}
