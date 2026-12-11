package com.facebook.datasource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f19917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f19918b;
    public final /* synthetic */ boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f19919d;

    public a(b bVar, boolean z10, f fVar, boolean z11) {
        this.f19919d = bVar;
        this.f19917a = z10;
        this.f19918b = fVar;
        this.c = z11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10 = this.f19917a;
        b bVar = this.f19919d;
        f fVar = this.f19918b;
        if (z10) {
            fVar.onFailure(bVar);
        } else if (this.c) {
            fVar.onCancellation(bVar);
        } else {
            fVar.onNewResult(bVar);
        }
    }
}
