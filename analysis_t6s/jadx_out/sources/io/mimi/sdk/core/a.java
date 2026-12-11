package io.mimi.sdk.core;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f31327a = Build.MANUFACTURER + '#' + Build.DEVICE + '#' + Build.PRODUCT + '#' + Build.MODEL;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f31328b;

    static {
        String RELEASE = Build.VERSION.RELEASE;
        kotlin.jvm.internal.h.f(RELEASE, "RELEASE");
        f31328b = RELEASE;
    }
}
