package com.baidu.mshield.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f18445b;
    public final /* synthetic */ EngineImpl c;

    public a(EngineImpl engineImpl, int i3, boolean z10) {
        this.c = engineImpl;
        this.f18444a = i3;
        this.f18445b = z10;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.doInit(this.f18444a, this.f18445b);
    }
}
