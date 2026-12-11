package com.ugreen.aiaudio.vendor.joygem;

import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.AiOperationCommand;
import com.ugreen.aiaudio.contract.AiOperationResourceOwner;
import com.ugreen.aiaudio.contract.C1469t;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.G;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f implements com.ugreen.aiaudio.core.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f27293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f27294b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.ugreen.aiaudio.core.u f27295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f27296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p056e1.h f27297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f27298g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f27299h;

    public f(w runtime, long j, String str, com.ugreen.aiaudio.core.u uVar) {
        kotlin.jvm.internal.h.g(runtime, "runtime");
        this.f27293a = runtime;
        this.f27294b = j;
        this.c = str;
        this.f27295d = uVar;
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        this.f27296e = string;
        this.f27297f = new p056e1.h(23);
        this.f27298g = new kotlinx.coroutines.sync.d();
        this.f27299h = new AtomicBoolean(false);
        com.ugreen.aiaudio.core.o oVar = uVar.f27165b;
        com.th3rdwave.safeareacontext.g.n("joygem_generation");
        oVar.d(new com.ugreen.aiaudio.core.v(AiOperationResourceOwner.SESSION, uVar.f27164a, new BaseJoyGemSession$1(this, null)));
    }

    @Override // com.ugreen.aiaudio.core.e
    public Object e(AiOperationCommand aiOperationCommand, Continuation continuation) {
        return e.f27292a[aiOperationCommand.ordinal()] == 1 ? k((ContinuationImpl) continuation) : new E(new C1469t(aiOperationCommand.name()));
    }

    @Override // com.ugreen.aiaudio.core.e
    public final String f() {
        return this.f27296e;
    }

    public final boolean g() {
        w wVar = this.f27293a;
        if (wVar.f27357p.get()) {
            return false;
        }
        long j = wVar.f27359r.get();
        long j2 = this.f27294b;
        if (j != j2 || !wVar.f27360s.containsKey(Long.valueOf(j2)) || this.f27299h.get()) {
            return false;
        }
        com.ugreen.aiaudio.core.u uVar = this.f27295d;
        return uVar.f27163G.n(uVar.f27164a);
    }

    public abstract G h();

    public final void i(AiDiagnosticLevel level, String detail, String str) {
        kotlin.jvm.internal.h.g(level, "level");
        kotlin.jvm.internal.h.g(detail, "detail");
        this.f27293a.d(level, "JOYGEM_SESSION_LIFECYCLE", detail, this.c, str);
    }

    public final void j() {
        w wVar = this.f27293a;
        ConcurrentHashMap concurrentHashMap = wVar.f27360s;
        long j = this.f27294b;
        concurrentHashMap.remove(Long.valueOf(j), this);
        wVar.f27359r.compareAndSet(j, -1L);
    }

    public abstract Object k(ContinuationImpl continuationImpl);
}
