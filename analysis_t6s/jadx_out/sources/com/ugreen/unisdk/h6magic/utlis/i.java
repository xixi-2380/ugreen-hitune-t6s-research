package com.ugreen.unisdk.h6magic.utlis;

import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.webview.refactor.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements p257ua.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29951b;
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte f29952d;

    public i(int i3, String str, int i10, byte b10) {
        this.f29950a = i3;
        this.f29951b = str;
        this.c = i10;
        this.f29952d = b10;
    }

    @Override // p257ua.a
    public final void onError(int i3) {
        String log = "postWallpaper onError: " + i3;
        kotlin.jvm.internal.h.g(log, "log");
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", log);
    }

    @Override // p257ua.a
    public final void onProgress(float f10) {
        if (((byte) this.f29950a) == 0) {
            k kVar = a.f29932b;
            if (kVar != null) {
                kVar.invoke(Integer.valueOf((int) (((double) ((int) f10)) * 0.3d)));
            }
        } else {
            k kVar2 = a.f29932b;
            if (kVar2 != null) {
                kVar2.invoke(Integer.valueOf(((int) (((double) ((int) f10)) * 0.7d)) + 30));
            }
        }
        String log = "postWallpaper onProgress: " + f10;
        kotlin.jvm.internal.h.g(log, "log");
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", log);
    }

    @Override // p257ua.a
    public final void onStart(String str) {
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", "postWallpaper onStart");
    }

    @Override // p257ua.a
    public final void onSuccess() {
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", "postWallpaper onSuccess");
        if (((byte) this.f29950a) == 0) {
            a.f(this.c, 1, this.f29951b);
        } else {
            a.c(this.f29952d);
        }
    }
}
