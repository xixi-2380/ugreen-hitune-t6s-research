package com.baidu.xclient.gdid;

/* JADX INFO: loaded from: classes.dex */
public class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f19211a;

    public d(c cVar) {
        this.f19211a = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f19211a.g();
            this.f19211a.a(true, true);
        } catch (Throwable th) {
            com.baidu.xclient.gdid.e.d.a(th);
        }
    }
}
