package com.baidu.mshield.x6.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f18552a;

    public g(f fVar) {
        this.f18552a = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            f fVar = this.f18552a;
            fVar.b(fVar.f18551b);
        } catch (Throwable th) {
            com.baidu.mshield.x6.e.f.a(th);
        }
    }
}
