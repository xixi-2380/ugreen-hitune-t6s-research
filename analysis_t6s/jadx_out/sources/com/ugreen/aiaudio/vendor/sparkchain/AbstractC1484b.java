package com.ugreen.aiaudio.vendor.sparkchain;

import com.ugreen.aiaudio.contract.AiOperationCommand;
import com.ugreen.aiaudio.contract.AiOperationResourceOwner;
import com.ugreen.aiaudio.contract.C1469t;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.ugreen.aiaudio.vendor.sparkchain.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1484b implements com.ugreen.aiaudio.core.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.ugreen.aiaudio.core.u f27405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27406b;
    public final q c;

    public AbstractC1484b(com.ugreen.aiaudio.core.u uVar) {
        this.f27405a = uVar;
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        this.f27406b = string;
        q qVar = new q();
        qVar.f27434a = new AtomicReference();
        this.c = qVar;
    }

    @Override // com.ugreen.aiaudio.core.e
    public final Object a(ContinuationImpl continuationImpl) {
        return i(SparkChainTerminalOwner.RELEASE, null, continuationImpl);
    }

    @Override // com.ugreen.aiaudio.core.e
    public final Object b(Continuation continuation) {
        return i(SparkChainTerminalOwner.FORCE_STOP, null, continuation);
    }

    @Override // com.ugreen.aiaudio.core.e
    public final Object c(Continuation continuation) {
        return i(SparkChainTerminalOwner.CANCEL, null, continuation);
    }

    public final boolean d() {
        if (((AtomicReference) this.c.f27434a).get() != null) {
            return false;
        }
        com.ugreen.aiaudio.core.u uVar = this.f27405a;
        return uVar.f27163G.n(uVar.f27164a);
    }

    @Override // com.ugreen.aiaudio.core.e
    public final Object e(AiOperationCommand aiOperationCommand, Continuation continuation) {
        int i3 = AbstractC1483a.f27404a[aiOperationCommand.ordinal()];
        if (i3 == 1) {
            return i(SparkChainTerminalOwner.STOP, null, continuation);
        }
        if (i3 == 2 || i3 == 3) {
            return new com.ugreen.aiaudio.contract.E(new C1469t(aiOperationCommand.name()));
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.ugreen.aiaudio.core.e
    public final String f() {
        return this.f27406b;
    }

    public abstract Object g(SparkChainTerminalOwner sparkChainTerminalOwner, InterfaceC1473v interfaceC1473v, Continuation continuation);

    public final void h(String str) {
        com.ugreen.aiaudio.core.u uVar = this.f27405a;
        com.ugreen.aiaudio.core.o oVar = uVar.f27165b;
        com.th3rdwave.safeareacontext.g.n(str);
        oVar.d(new com.ugreen.aiaudio.core.v(str, AiOperationResourceOwner.SESSION, uVar.f27164a, new BaseSparkChainSession$registerSessionResources$1(this, null), new BaseSparkChainSession$registerSessionResources$2(this, null), new BaseSparkChainSession$registerSessionResources$3(this, null)));
    }

    public final Object i(SparkChainTerminalOwner candidate, InterfaceC1473v interfaceC1473v, Continuation continuation) {
        q qVar = this.c;
        qVar.getClass();
        kotlin.jvm.internal.h.g(candidate, "candidate");
        AtomicReference atomicReference = (AtomicReference) qVar.f27434a;
        while (!atomicReference.compareAndSet(null, candidate)) {
            if (atomicReference.get() != null) {
                return new com.ugreen.aiaudio.contract.F(kotlin.m.f33901a);
            }
        }
        return g(candidate, interfaceC1473v, continuation);
    }
}
