package com.quick.qt.commonsdk.internal;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f24803b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24804a;
    private c c;

    private b(Context context) {
        this.f24804a = context;
        this.c = new c(context);
    }

    public static synchronized b a(Context context) {
        try {
            if (f24803b == null) {
                f24803b = new b(context.getApplicationContext());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f24803b;
    }

    public c a() {
        return this.c;
    }
}
