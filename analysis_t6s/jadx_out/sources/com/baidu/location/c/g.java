package com.baidu.location.c;

import com.baidu.location.b.x;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f.a f16520a;

    public g(f.a aVar) {
        this.f16520a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExecutorService executorServiceC = x.a().c();
        if (executorServiceC != null) {
            this.f16520a.a(executorServiceC, "https://ofloc.map.baidu.com/offline_loc");
        } else {
            this.f16520a.e("https://ofloc.map.baidu.com/offline_loc");
        }
    }
}
