package com.ugreen.db.room.base.dao.languagepack;

import androidx.room.A;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f28114b;
    public final /* synthetic */ z c;

    public /* synthetic */ y(z zVar, A a2, int i3) {
        this.f28113a = i3;
        this.c = zVar;
        this.f28114b = a2;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x036c  */
    /* JADX WARN: Code duplicated, block: B:128:0x036f A[PHI: r16
  0x036f: PHI (r16v8 java.lang.Object) = (r16v0 java.lang.Object), (r16v11 java.lang.Object) binds: [B:118:0x032e, B:126:0x036a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:159:0x0438  */
    /* JADX WARN: Code duplicated, block: B:163:0x0443 A[Catch: all -> 0x0462, TryCatch #0 {all -> 0x0462, blocks: (B:144:0x03af, B:146:0x03d9, B:151:0x03fc, B:152:0x0421, B:154:0x0427, B:157:0x0434, B:163:0x0443, B:167:0x0452, B:170:0x0464, B:171:0x0469, B:149:0x03f2), top: B:176:0x03af }] */
    /* JADX WARN: Code duplicated, block: B:165:0x044d  */
    /* JADX WARN: Code duplicated, block: B:166:0x0450  */
    /* JADX WARN: Code duplicated, block: B:170:0x0464 A[Catch: all -> 0x0462, TryCatch #0 {all -> 0x0462, blocks: (B:144:0x03af, B:146:0x03d9, B:151:0x03fc, B:152:0x0421, B:154:0x0427, B:157:0x0434, B:163:0x0443, B:167:0x0452, B:170:0x0464, B:171:0x0469, B:149:0x03f2), top: B:176:0x03af }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00c8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1, types: [x9.l] */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r29v3 */
    /* JADX WARN: Type inference failed for: r29v4, types: [x9.l] */
    /* JADX WARN: Type inference failed for: r29v5 */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r29v25 java.lang.Object, still in use, count: 2, list:
          (r29v25 java.lang.Object) from 0x00c4: PHI (r29 I:??) = (r29v21 java.lang.Object), (r29v25 java.lang.Object) binds: [B:20:0x00c2, B:18:0x00bf] A[DONT_GENERATE, DONT_INLINE]
          (r29v25 java.lang.Object) from 0x00b9: CHECK_CAST (x9.l) (r29v25 java.lang.Object)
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
            Method dump skipped, instruction units count: 1156
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.db.room.base.dao.languagepack.y.call():java.lang.Object");
    }

    public void finalize() throws Throwable {
        switch (this.f28113a) {
            case 3:
                this.f28114b.c();
                break;
            default:
                super.finalize();
                break;
        }
    }
}
