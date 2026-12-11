package io.mimi.sdk.testflow.shared.interruption;

import androidx.p011lifecycle.C;
import androidx.p011lifecycle.InterfaceC0949g;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements InterfaceC0949g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f32171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f32172b;

    public e(f interruptionProducer, a aVar) {
        kotlin.jvm.internal.h.g(interruptionProducer, "interruptionProducer");
        this.f32171a = interruptionProducer;
        this.f32172b = aVar;
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void a(C owner) {
        kotlin.jvm.internal.h.g(owner, "owner");
        this.f32171a.start();
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void c(C owner) {
        kotlin.jvm.internal.h.g(owner, "owner");
        this.f32171a.resume();
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void d(C c) {
        this.f32171a.pause();
        x0 x0Var = this.f32172b.f32168d;
        if (x0Var != null) {
            x0Var.a(null);
        }
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void onDestroy(C c) {
        this.f32171a.stop();
        this.f32172b.f32167b.c().dismiss();
    }
}
