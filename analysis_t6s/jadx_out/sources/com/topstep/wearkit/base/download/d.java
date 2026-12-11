package com.topstep.wearkit.base.download;

import Nb.p;
import com.bumptech.glide.load.resource.bitmap.y;
import java.io.File;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OkHttpClient f26958b;

    public d(File file) {
        super(file);
        Ne.d.f3853a.e("Init OkHttpDownloader", new Object[0]);
        this.f26958b = new OkHttpClient.Builder().connectTimeout(30000L, TimeUnit.MILLISECONDS).build();
    }

    @Override // com.topstep.wearkit.base.download.c
    public final void a(p pVar, File file, String str) {
        Call callNewCall = this.f26958b.newCall(new Request.Builder().url(str).build());
        pVar.setCancellable(new Q8.c(3, str, callNewCall));
        callNewCall.enqueue(new y(pVar, this, file));
    }
}
