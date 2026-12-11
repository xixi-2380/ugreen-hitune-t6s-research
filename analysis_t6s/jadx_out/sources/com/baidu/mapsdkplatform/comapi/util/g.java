package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import androidx.appcompat.widget.d1;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f18329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18330b;
    private final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f18331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f18332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f18333f;

    public g(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null || !externalFilesDir.exists()) {
                this.f18330b = context.getFilesDir().getPath();
            } else {
                this.f18330b = externalFilesDir.getPath();
            }
        } else {
            this.f18330b = Environment.getExternalStorageDirectory().getAbsolutePath();
        }
        this.f18329a = false;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f18330b);
        this.c = d1.p(File.separator, "BaiduMapSDKNew", sb2);
        this.f18331d = context.getCacheDir().getAbsolutePath();
        this.f18332e = "";
        this.f18333f = "";
    }

    public String a() {
        return this.f18330b;
    }

    public String b() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f18330b);
        return d1.p(File.separator, "BaiduMapSDKNew", sb2);
    }

    public String c() {
        return this.f18331d;
    }

    public String d() {
        return this.f18332e;
    }

    public boolean equals(Object obj) {
        if (obj == null || !g.class.isInstance(obj)) {
            return false;
        }
        return this.f18330b.equals(((g) obj).f18330b);
    }
}
