package com.baidu.vi;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class VIContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Context f19189a;

    public static Context getContext() {
        return f19189a;
    }

    public static void init(Context context) {
        f19189a = context;
    }
}
