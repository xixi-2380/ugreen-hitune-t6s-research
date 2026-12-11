package com.ugreen.db.room.base.dao.datamanager;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC1512j implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.room.A f27941b;
    public final /* synthetic */ C1514l c;

    public /* synthetic */ CallableC1512j(C1514l c1514l, androidx.room.A a2, int i3) {
        this.f27940a = i3;
        this.c = c1514l;
        this.f27941b = a2;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r14v7 java.lang.Object, still in use, count: 2, list:
          (r14v7 java.lang.Object) from 0x00fc: PHI (r14 I:??) = (r14v4 java.lang.Object), (r14v7 java.lang.Object) binds: [B:48:0x00fb, B:47:0x00fa] A[DONT_GENERATE, DONT_INLINE]
          (r14v7 java.lang.Object) from 0x00f4: CHECK_CAST (x9.w) (r14v7 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // java.util.concurrent.Callable
    public final java.lang.Object call() {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.db.room.base.dao.datamanager.CallableC1512j.call():java.lang.Object");
    }

    public void finalize() throws Throwable {
        switch (this.f27940a) {
            case 0:
                this.f27941b.c();
                break;
            default:
                super.finalize();
                break;
        }
    }
}
