package com.baidu.location.b;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
class g extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Timer f16223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ e.c f16224b;

    public g(e.c cVar, Timer timer) {
        this.f16224b = cVar;
        this.f16223a = timer;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        e.c cVar = this.f16224b;
        if (!cVar.f16212d) {
            cVar.c();
        }
        this.f16223a.cancel();
        this.f16223a.purge();
    }
}
