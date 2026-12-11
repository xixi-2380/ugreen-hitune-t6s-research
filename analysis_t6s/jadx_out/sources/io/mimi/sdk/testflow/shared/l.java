package io.mimi.sdk.testflow.shared;

import android.content.Context;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.InterfaceC0949g;
import io.mimi.sdk.testflow.flowfactory.MutableInterruptionData;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements InterfaceC0949g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f32214b;
    public final e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f32215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableInterruptionData f32216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f32217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k f32218g;

    public l(Context context, C c, e eVar, i iVar, MutableInterruptionData mutableInterruptionData, n nVar) {
        this.f32213a = context;
        this.f32214b = c;
        this.c = eVar;
        this.f32215d = iVar;
        this.f32216e = mutableInterruptionData;
        this.f32217f = nVar;
        c.getLifecycle().a(this);
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void a(C owner) throws Throwable {
        kotlin.jvm.internal.h.g(owner, "owner");
        k kVar = new k(this.f32213a, this.f32214b, this.c, new io.mimi.sdk.testflow.shared.environmentmeter.f(), null, this.f32215d, this.f32216e, this.f32217f);
        this.f32218g = kVar;
        kVar.i();
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void c(C owner) throws Throwable {
        kotlin.jvm.internal.h.g(owner, "owner");
        k kVar = this.f32218g;
        if (kVar != null) {
            kVar.h();
        } else {
            kotlin.jvm.internal.h.n("interruptionManager");
            throw null;
        }
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void d(C c) {
        k kVar = this.f32218g;
        if (kVar != null) {
            kVar.f();
        } else {
            kotlin.jvm.internal.h.n("interruptionManager");
            throw null;
        }
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void onDestroy(C c) {
        k kVar = this.f32218g;
        if (kVar != null) {
            kVar.l();
        } else {
            kotlin.jvm.internal.h.n("interruptionManager");
            throw null;
        }
    }
}
