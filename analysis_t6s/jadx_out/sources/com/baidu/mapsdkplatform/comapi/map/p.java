package com.baidu.mapsdkplatform.comapi.map;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class p extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o f18247a;

    public p(o oVar) {
        this.f18247a = oVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        if (o.c != null) {
            this.f18247a.f18245d.a(message);
        }
    }
}
