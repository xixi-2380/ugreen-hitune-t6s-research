package com.baidu.mshield.x0;

import java.util.Timer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b extends com.baidu.mshield.x0.b.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EngineImpl f18453a;

    public b(EngineImpl engineImpl) {
        this.f18453a = engineImpl;
    }

    @Override // com.baidu.mshield.x0.b.a.b
    public void a() {
        try {
            com.baidu.mshield.b.c.a.b("setAliveDate");
            com.baidu.mshield.x0.b.d.g(EngineImpl.mContext);
            com.baidu.mshield.x0.b.d.a(EngineImpl.mContext.getApplicationContext(), d.f18481d, d.f18479a, EngineImpl.sLoadVersion, "1001003", "1001002");
            if (this.f18453a.pref.c("1001003").equals("")) {
                new Timer().schedule(new c(this), 60000L);
            } else {
                com.baidu.mshield.x0.b.d.k(EngineImpl.mContext);
            }
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
    }
}
