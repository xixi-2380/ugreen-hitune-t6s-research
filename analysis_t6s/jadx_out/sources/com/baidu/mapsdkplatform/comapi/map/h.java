package com.baidu.mapsdkplatform.comapi.map;

import android.content.Context;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.http.HttpClient;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class h implements com.baidu.mapsdkplatform.comapi.commonutils.a.c.InterfaceC0098c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f18220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f18221b;
    final /* synthetic */ f.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f18222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f18223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ f f18224f;

    public h(f fVar, Context context, String str, f.a aVar, String str2, String str3) {
        this.f18224f = fVar;
        this.f18220a = context;
        this.f18221b = str;
        this.c = aVar;
        this.f18222d = str2;
        this.f18223e = str3;
    }

    @Override // com.baidu.mapsdkplatform.comapi.commonutils.a.c.InterfaceC0098c
    public void a(File file) throws Throwable {
        boolean zA = this.f18224f.a(this.f18220a, file, this.f18221b);
        if (OpenLogUtil.isMapLogEnable()) {
            com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("CustomMap loadStyleFile success ret = " + zA);
        }
        if (zA) {
            this.f18224f.a(this.f18220a, this.f18221b, this.f18222d);
            if (this.c != null) {
                this.c.a(true, this.f18224f.a(this.f18223e) ? this.f18223e : null);
                return;
            }
            return;
        }
        f.a aVar = this.c;
        if (aVar != null) {
            aVar.a(HttpClient.HttpStateError.INNER_ERROR.ordinal(), "UnZipStyleFile onFailed", null);
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.commonutils.a.c.InterfaceC0098c
    public void a() {
        f.a aVar = this.c;
        if (aVar != null) {
            aVar.a(HttpClient.HttpStateError.INNER_ERROR.ordinal(), "loadStyleFile onFailed", null);
        }
        if (OpenLogUtil.isMapLogEnable()) {
            com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("CustomMap loadStyleFile failed");
        }
    }
}
