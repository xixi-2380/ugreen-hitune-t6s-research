package com.baidu.location;

import com.baidu.location.e.o;

/* JADX INFO: loaded from: classes.dex */
class c extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ LocationClient f16445a;

    public c(LocationClient locationClient) {
        this.f16445a = locationClient;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            if (this.f16445a.f16091H != null) {
                if (o.h(this.f16445a.f16100f) > 0) {
                    this.f16445a.f16091H.a();
                }
                this.f16445a.f16091H.c();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
