package com.tencent.bugly.proguard;

import io.reactivex.rxjava3.internal.operators.observable.k0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f26706b;
    public final Object c;

    public /* synthetic */ e0(long j, int i3, Object obj) {
        this.f26705a = i3;
        this.c = obj;
        this.f26706b = j;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [io.reactivex.rxjava3.internal.operators.flowable.D, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v7, types: [io.reactivex.rxjava3.internal.operators.observable.k0, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f26705a) {
            case 0:
                r rVar = (r) this.c;
                rVar.b();
                rVar.a(this.f26706b);
                break;
            case 1:
                ((Ae.d) this.c).request(this.f26706b);
                break;
            case 2:
                ((Number) this.c).onTimeout(this.f26706b);
                break;
            default:
                this.c.onTimeout(this.f26706b);
                break;
        }
    }

    public e0(long j, k0 k0Var) {
        this.f26705a = 3;
        this.f26706b = j;
        this.c = k0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e0(long j, io.reactivex.rxjava3.internal.operators.flowable.D d10) {
        this.f26705a = 2;
        this.f26706b = j;
        this.c = (Number) d10;
    }
}
