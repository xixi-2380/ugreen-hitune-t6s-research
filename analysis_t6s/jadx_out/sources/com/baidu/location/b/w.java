package com.baidu.location.b;

import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HandlerThread f16405a;

    public static synchronized HandlerThread a() {
        try {
            if (f16405a == null) {
                try {
                    HandlerThread handlerThread = new HandlerThread("ServiceStartArguments", 10);
                    f16405a = handlerThread;
                    handlerThread.start();
                } catch (Throwable th) {
                    th.printStackTrace();
                    f16405a = null;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f16405a;
    }
}
