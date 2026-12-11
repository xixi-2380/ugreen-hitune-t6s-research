package com.ugreen.unisdk.h6magic.jl.operate;

import android.content.Context;
import android.os.Handler;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f29912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f29913b;
    public final /* synthetic */ p185oa.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte f29914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f29915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f29916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f29917g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p257ua.a f29918h;

    public /* synthetic */ d(byte b10, int i3, int i10, Context context, c cVar, String str, p185oa.b bVar, p257ua.a aVar) {
        this.f29912a = context;
        this.f29913b = cVar;
        this.c = bVar;
        this.f29914d = b10;
        this.f29915e = str;
        this.f29916f = i3;
        this.f29917g = i10;
        this.f29918h = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        long j = iIntValue != 0 ? OkHttpUtils.DEFAULT_MILLISECONDS : 0L;
        Handler handler = g.f29931a;
        final byte b10 = this.f29914d;
        final int i3 = this.f29916f;
        final int i10 = this.f29917g;
        final Context context = this.f29912a;
        final c cVar = this.f29913b;
        final String str = this.f29915e;
        final p185oa.b bVar = this.c;
        final p257ua.a aVar = this.f29918h;
        handler.postDelayed(new Runnable(b10, i3, i10, context, cVar, str, bVar, aVar) { // from class: com.ugreen.unisdk.h6magic.jl.operate.e

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ c f29919a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p185oa.b f29920b;
            public final /* synthetic */ byte c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ String f29921d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ int f29922e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ int f29923f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ p257ua.a f29924g;

            {
                this.f29919a = cVar;
                this.f29920b = bVar;
                this.f29921d = str;
                this.f29924g = aVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                g.b(this.f29919a, this.f29920b, this.c, this.f29921d, this.f29922e, this.f29923f, this.f29924g);
            }
        }, j);
        g.c("设置壁纸序号：成功 type: " + iIntValue + ", time: " + j);
        return m.f33901a;
    }
}
