package com.baidu.location.d;

import com.baidu.location.b.aa;
import com.baidu.location.b.p;
import com.baidu.location.b.v;

/* JADX INFO: loaded from: classes.dex */
class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f16725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m.a f16726b;

    public n(m.a aVar, boolean z10) {
        this.f16726b = aVar;
        this.f16725a = z10;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!m.this.k) {
            m.this.k = this.f16725a;
        }
        m.this.t();
        p.c().j();
        if (com.baidu.location.indoor.n.a().e()) {
            com.baidu.location.indoor.n.a().f17100a.obtainMessage(41).sendToTarget();
        }
        if (System.currentTimeMillis() - v.b() <= 5000) {
            aa.a().c();
        }
    }
}
