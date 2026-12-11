package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f26701b;

    public /* synthetic */ d0(r rVar, int i3) {
        this.f26700a = i3;
        this.f26701b = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f26700a) {
            case 0:
                try {
                    this.f26701b.a(false);
                } catch (Throwable th) {
                    al.a(th);
                    return;
                }
                break;
            default:
                long jCurrentTimeMillis = System.currentTimeMillis();
                r rVar = this.f26701b;
                if (jCurrentTimeMillis >= rVar.f26742b) {
                    rVar.a(3, false);
                    rVar.a();
                } else {
                    ak.a().a(new d0(rVar, 1), (rVar.f26742b - jCurrentTimeMillis) + 5000);
                }
                break;
        }
    }
}
