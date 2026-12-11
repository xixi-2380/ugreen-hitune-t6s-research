package com.baidu.location.d;

import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
class f extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f16623a;

    public f(e eVar) {
        this.f16623a = eVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.f16623a.c();
    }
}
