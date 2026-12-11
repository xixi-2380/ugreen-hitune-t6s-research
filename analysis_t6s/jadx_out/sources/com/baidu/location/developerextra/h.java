package com.baidu.location.developerextra;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class h extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f16786a;

    public h(g gVar) {
        this.f16786a = gVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        this.f16786a.d();
    }
}
