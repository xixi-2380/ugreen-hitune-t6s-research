package com.ugreen.unisdk.h6magic.utlis;

import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.webview.refactor.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements p257ua.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ byte f29949a;

    public h(byte b10) {
        this.f29949a = b10;
    }

    @Override // p257ua.a
    public final void onError(int i3) {
        String log = "sendGifWallPaper onError: " + i3;
        kotlin.jvm.internal.h.g(log, "log");
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", log);
    }

    @Override // p257ua.a
    public final void onProgress(float f10) {
        String log = "sendGifWallPaper onProgress: " + f10;
        kotlin.jvm.internal.h.g(log, "log");
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", log);
        k kVar = a.f29932b;
        if (kVar != null) {
            kVar.invoke(Integer.valueOf(((int) (((double) ((int) f10)) * 0.7d)) + 30));
        }
    }

    @Override // p257ua.a
    public final void onStart(String str) {
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", "sendGifWallPaper onStart");
    }

    @Override // p257ua.a
    public final void onSuccess() {
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", "sendGifWallPaper onSuccess");
        a.c(this.f29949a);
    }
}
