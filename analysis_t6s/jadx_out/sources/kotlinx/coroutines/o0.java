package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o0 extends kotlinx.coroutines.internal.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f35338b;
    public s0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f35339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2057b0 f35340e;

    public o0(j0 j0Var, p0 p0Var, InterfaceC2057b0 interfaceC2057b0) {
        this.f35339d = p0Var;
        this.f35340e = interfaceC2057b0;
        this.f35338b = j0Var;
    }

    @Override // kotlinx.coroutines.internal.b
    public final void b(Object obj, Object obj2) {
        kotlinx.coroutines.internal.i iVar = (kotlinx.coroutines.internal.i) obj;
        boolean z10 = obj2 == null;
        kotlinx.coroutines.internal.i iVar2 = this.f35338b;
        kotlinx.coroutines.internal.i iVar3 = z10 ? iVar2 : this.c;
        if (iVar3 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.i.f35292a;
            while (!atomicReferenceFieldUpdater.compareAndSet(iVar, this, iVar3)) {
                if (atomicReferenceFieldUpdater.get(iVar) != this) {
                    return;
                }
            }
            if (z10) {
                kotlinx.coroutines.internal.i iVar4 = this.c;
                kotlin.jvm.internal.h.d(iVar4);
                iVar2.e(iVar4);
            }
        }
    }

    @Override // kotlinx.coroutines.internal.b
    public final com.ugreen.unisdk.h6magic.custom.ota.e c(Object obj) {
        if (this.f35339d.R() == this.f35340e) {
            return null;
        }
        return kotlinx.coroutines.internal.a.f35275e;
    }
}
