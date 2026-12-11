package com.baidu.platform.comapi.util.a;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.baidu.vi.VIContext;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19051b;
    private String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f19052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f19053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f19054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f19055g;

    public void a(Context context) {
        this.f19050a = context.getFilesDir().getAbsolutePath();
        String absolutePath = context.getCacheDir().getAbsolutePath();
        this.f19052d = absolutePath;
        this.f19053e = absolutePath;
        this.f19051b = Environment.getExternalStorageDirectory().getPath();
        this.c = Environment.getExternalStorageDirectory().getPath();
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            this.f19054f = externalFilesDir.getAbsolutePath();
        }
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            this.f19055g = externalCacheDir.getAbsolutePath();
        }
    }

    public String b() {
        if (TextUtils.isEmpty(this.f19051b)) {
            a(VIContext.getContext());
        }
        return this.f19051b;
    }

    public String c() {
        if (TextUtils.isEmpty(this.c)) {
            a(VIContext.getContext());
        }
        return this.c;
    }

    public String d() {
        if (TextUtils.isEmpty(this.f19052d)) {
            a(VIContext.getContext());
        }
        return this.f19052d;
    }

    public String e() {
        if (TextUtils.isEmpty(this.f19054f)) {
            a(VIContext.getContext());
        }
        return this.f19054f;
    }

    public String a() {
        if (TextUtils.isEmpty(this.f19050a)) {
            a(VIContext.getContext());
        }
        return this.f19050a;
    }
}
