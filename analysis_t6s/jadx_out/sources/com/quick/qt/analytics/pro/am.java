package com.quick.qt.analytics.pro;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static al f23996a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f23997b = false;

    public static synchronized String a(Context context) {
        try {
            if (context == null) {
                throw new RuntimeException("Context is null");
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                throw new IllegalStateException("Cannot be called from the main thread");
            }
            b(context);
            al alVar = f23996a;
            if (alVar != null) {
                try {
                    return alVar.a(context);
                } catch (Exception unused) {
                }
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static void b(Context context) {
        if (f23996a != null || f23997b) {
            return;
        }
        synchronized (am.class) {
            try {
                if (f23996a == null && !f23997b) {
                    f23996a = an.a(context);
                    f23997b = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
