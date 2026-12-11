package io.mimi.sdk.ux.flow;

import androidx.p011lifecycle.C;
import androidx.p011lifecycle.InterfaceC0966y;
import androidx.p011lifecycle.Lifecycle$Event;
import androidx.p011lifecycle.Lifecycle$State;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements InterfaceC0966y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f32564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f32565b;
    public final /* synthetic */ p082g1.a c;

    public b(p082g1.a aVar, C c, c cVar) {
        this.c = aVar;
        this.f32564a = c;
        this.f32565b = cVar;
    }

    @Override // androidx.p011lifecycle.InterfaceC0966y
    public final void onStateChanged(C c, Lifecycle$Event lifecycle$Event) {
        C c10 = this.f32564a;
        if (c10.getLifecycle().b() == Lifecycle$State.DESTROYED) {
            p082g1.a aVar = this.c;
            aVar.getClass();
            c10.getLifecycle().c(this);
            ((p189p.f) aVar.f30455b).d(this.f32565b);
        }
    }
}
