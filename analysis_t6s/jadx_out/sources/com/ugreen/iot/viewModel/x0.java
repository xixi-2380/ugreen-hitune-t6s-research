package com.ugreen.iot.viewModel;

import java.util.ArrayList;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class x0 extends androidx.p011lifecycle.i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.ugreen.iot.repository.q f29279b;
    public final com.ugreen.care.domain.repo.k c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.ugreen.care.repo.device.setup.b f29280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29284h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29285i;
    public final ArrayList j;
    public final ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public kotlinx.coroutines.x0 f29286l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public kotlinx.coroutines.x0 f29287m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f29288n;

    public x0(com.ugreen.iot.repository.q qVar, com.ugreen.care.domain.repo.k kVar, com.ugreen.care.repo.device.setup.b bVar) {
        this.f29279b = qVar;
        this.c = kVar;
        this.f29280d = bVar;
        androidx.p011lifecycle.N n6 = new androidx.p011lifecycle.N();
        this.f29281e = n6;
        this.f29282f = n6;
        this.f29283g = new androidx.p011lifecycle.N(Boolean.FALSE);
        androidx.p011lifecycle.N n8 = new androidx.p011lifecycle.N();
        this.f29284h = n8;
        this.f29285i = n8;
        this.j = new ArrayList();
        this.k = new ArrayList();
        com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0071, code lost:
    
        if (kotlinx.coroutines.flow.AbstractC2086k.n(r6, r2, r1) == r7) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object i(com.ugreen.iot.viewModel.x0 r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            com.ugreen.care.domain.repo.k r0 = r6.c
            boolean r1 = r7 instanceof com.ugreen.iot.viewModel.ScanDevViewModel$ensureProductRepositoryReady$1
            if (r1 == 0) goto L15
            r1 = r7
            com.ugreen.iot.viewModel.ScanDevViewModel$ensureProductRepositoryReady$1 r1 = (com.ugreen.iot.viewModel.ScanDevViewModel$ensureProductRepositoryReady$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.ugreen.iot.viewModel.ScanDevViewModel$ensureProductRepositoryReady$1 r1 = new com.ugreen.iot.viewModel.ScanDevViewModel$ensureProductRepositoryReady$1
            r1.<init>(r6, r7)
        L1a:
            java.lang.Object r6 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r1.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.f.b(r6)
            goto L74
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.f.b(r6)
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r6 = r6.getValue()
            goto L4b
        L3e:
            kotlin.f.b(r6)
            r1.label = r4
            r6 = 0
            java.lang.Object r6 = r0.c(r6, r1)
            if (r6 != r7) goto L4b
            goto L73
        L4b:
            boolean r6 = kotlin.Result.m714isFailureimpl(r6)
            if (r6 == 0) goto L74
            kotlinx.coroutines.flow.U0 r6 = r0.b()
            java.lang.Object r6 = r6.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L74
            kotlinx.coroutines.flow.U0 r6 = r0.b()
            com.ugreen.iot.viewModel.ScanDevViewModel$ensureProductRepositoryReady$2 r2 = new com.ugreen.iot.viewModel.ScanDevViewModel$ensureProductRepositoryReady$2
            r5 = 0
            r2.<init>(r5)
            r1.label = r3
            java.lang.Object r6 = kotlinx.coroutines.flow.AbstractC2086k.n(r6, r2, r1)
            if (r6 != r7) goto L74
        L73:
            return r7
        L74:
            kotlinx.coroutines.flow.T0 r6 = r0.e()
            java.lang.Object r6 = r6.getValue()
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            r6 = r6 ^ r4
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.viewModel.x0.i(com.ugreen.iot.viewModel.x0, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void j(boolean z10, p022b9.g gVar, Function2 function2) {
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new ScanDevViewModel$batchProductResources$1(z10, gVar, this, function2, null), 3);
    }

    public final void k(com.ugreen.iot.base.f fVar, String[] localDevName, String[] localDevImage, String str, String str2, String str3, boolean z10, boolean z11) {
        kotlin.jvm.internal.h.g(localDevName, "localDevName");
        kotlin.jvm.internal.h.g(localDevImage, "localDevImage");
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new ScanDevViewModel$startScanBle$1(z11, fVar, z10, this, str, str3, str2, null), 3);
    }

    public final void l() {
        this.f29288n = false;
        kotlinx.coroutines.x0 x0Var = this.f29286l;
        if (x0Var != null) {
            x0Var.a(null);
        }
        kotlinx.coroutines.x0 x0Var2 = this.f29287m;
        if (x0Var2 != null) {
            x0Var2.a(null);
        }
        this.f29286l = null;
        this.f29287m = null;
        this.f29280d.d();
    }
}
