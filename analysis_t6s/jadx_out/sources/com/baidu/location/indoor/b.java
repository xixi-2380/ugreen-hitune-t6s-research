package com.baidu.location.indoor;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f16925a;

    public b(a aVar) {
        this.f16925a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f16925a.f16921t != null) {
            a aVar = this.f16925a;
            aVar.f16918f = aVar.f16921t;
            ExecutorService executorServiceC = com.baidu.location.b.x.a().c();
            if (executorServiceC != null) {
                a aVar2 = this.f16925a;
                aVar2.a(executorServiceC, aVar2.f16915b);
            } else {
                a aVar3 = this.f16925a;
                aVar3.e(aVar3.f16915b);
            }
        }
    }
}
