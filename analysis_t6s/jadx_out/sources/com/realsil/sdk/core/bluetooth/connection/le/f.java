package com.realsil.sdk.core.bluetooth.connection.le;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends p220r6.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static f f25842q;

    public static synchronized void o(Context context) {
        if (f25842q == null) {
            synchronized (f.class) {
                try {
                    if (f25842q == null) {
                        f25842q = new f(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
