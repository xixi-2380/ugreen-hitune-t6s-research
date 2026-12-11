package com.realsil.sdk.bbpro.i;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile b f25526d;

    public b(Context context) {
        super(context, "rtk_audio_connect_sdk_preference");
    }

    public static void a(Context context) {
        if (f25526d == null) {
            synchronized (b.class) {
                try {
                    if (f25526d == null) {
                        f25526d = new b(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static b c() {
        return f25526d;
    }
}
