package com.baidu.mshield.core;

import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.baidu.mshield.c f18388a;

    public b(com.baidu.mshield.c cVar) {
        this.f18388a = cVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.f18388a.a("4.1.4", this.f18388a.a("4.1.4") - 1);
    }
}
