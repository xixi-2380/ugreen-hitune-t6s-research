package com.baidu.location.b;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
class j extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f16265a;

    public j(h hVar) {
        this.f16265a = hVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.f16265a.a(new File(com.baidu.location.e.o.h() + "/baidu/tempdata", "intime.dat"), "https://itsdata.map.baidu.com/long-conn-gps/sdk.php");
    }
}
