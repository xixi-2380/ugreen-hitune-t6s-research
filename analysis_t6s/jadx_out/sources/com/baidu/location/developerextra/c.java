package com.baidu.location.developerextra;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class c extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f16755a;

    public c(b bVar) {
        this.f16755a = bVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i3 = message.what;
        try {
            if (i3 == 1) {
                this.f16755a.f();
            } else {
                if (i3 != 2) {
                    return;
                }
                this.f16755a.g();
            }
        } catch (Exception unused) {
        }
    }
}
