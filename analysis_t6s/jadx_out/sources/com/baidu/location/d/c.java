package com.baidu.location.d;

/* JADX INFO: loaded from: classes.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b.d f16614a;

    public c(b.d dVar) {
        this.f16614a = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            b.this.m();
        } catch (Exception unused) {
        }
        com.baidu.location.developerextra.b.a().e();
    }
}
