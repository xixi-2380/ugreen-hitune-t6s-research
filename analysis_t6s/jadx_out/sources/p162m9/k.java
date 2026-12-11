package p162m9;

import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.common.g;
import com.ugreen.common.l;
import com.ugreen.iot.ui.fragment.datamanager.j;
import kotlin.Lazy;
import kotlin.d;
import kotlinx.coroutines.flow.E0;
import kotlinx.coroutines.flow.U0;
import p051dc.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f35923d = b.f35915a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f35924a = d.b(new j(28));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f35925b;
    public final Lazy c;

    public k() {
        final int i3 = 0;
        this.f35925b = d.b(new a(this) { // from class: m9.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f35914b;

            {
                this.f35914b = this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0064  */
            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v10 java.lang.Object, still in use, count: 2, list:
                  (r2v10 java.lang.Object) from 0x005f: PHI (r2 I:??) = (r2v7 java.lang.Object), (r2v10 java.lang.Object) binds: [B:12:0x005e, B:20:0x005f] A[DONT_GENERATE, DONT_INLINE]
                  (r2v10 java.lang.Object) from 0x0057: CHECK_CAST (m9.j) (r2v10 java.lang.Object)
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
            @Override // p051dc.a
            public final java.lang.Object invoke() {
                /*
                    r5 = this;
                    int r0 = r2
                    m9.k r1 = r5.f35914b
                    switch(r0) {
                        case 0: goto L15;
                        default: goto L7;
                    }
                L7:
                    kotlin.Lazy r0 = r1.f35925b
                    java.lang.Object r0 = r0.getValue()
                    kotlinx.coroutines.flow.E0 r0 = (kotlinx.coroutines.flow.E0) r0
                    kotlinx.coroutines.flow.G0 r1 = new kotlinx.coroutines.flow.G0
                    r1.<init>(r0)
                    return r1
                L15:
                    kotlin.Lazy r0 = r1.f35924a
                    java.lang.Object r0 = r0.getValue()
                    com.tencent.mmkv.MMKV r0 = (com.tencent.mmkv.MMKV) r0
                    java.lang.String r1 = com.ugreen.common.g.f27635O
                    int r0 = r0.g(r1)
                    r1 = 6
                    m9.j[] r1 = new p162m9.j[r1]
                    r2 = 0
                    m9.i r3 = p162m9.i.f35921b
                    r1[r2] = r3
                    m9.g r2 = p162m9.g.f35919b
                    r4 = 1
                    r1[r4] = r2
                    m9.h r2 = p162m9.h.f35920b
                    r4 = 2
                    r1[r4] = r2
                    m9.d r2 = p162m9.d.f35917b
                    r4 = 3
                    r1[r4] = r2
                    m9.e r2 = p162m9.e.f35918b
                    r4 = 4
                    r1[r4] = r2
                    m9.c r2 = p162m9.c.f35916b
                    r4 = 5
                    r1[r4] = r2
                    java.util.List r1 = kotlin.collections.t.b0(r1)
                    java.util.Iterator r1 = r1.iterator()
                L4c:
                    boolean r2 = r1.hasNext()
                    if (r2 == 0) goto L5e
                    java.lang.Object r2 = r1.next()
                    r4 = r2
                    m9.j r4 = (p162m9.j) r4
                    int r4 = r4.f35922a
                    if (r0 != r4) goto L4c
                    goto L5f
                L5e:
                    r2 = 0
                L5f:
                    m9.j r2 = (p162m9.j) r2
                    if (r2 != 0) goto L64
                    goto L65
                L64:
                    r3 = r2
                L65:
                    kotlinx.coroutines.flow.U0 r0 = kotlinx.coroutines.flow.AbstractC2086k.c(r3)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: p162m9.a.invoke():java.lang.Object");
            }
        });
        final int i10 = 1;
        this.c = d.b(new a(this) { // from class: m9.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f35914b;

            {
                this.f35914b = this;
            }

            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v10 java.lang.Object, still in use, count: 2, list:
                  (r2v10 java.lang.Object) from 0x005f: PHI (r2 I:??) = (r2v7 java.lang.Object), (r2v10 java.lang.Object) binds: [B:12:0x005e, B:20:0x005f] A[DONT_GENERATE, DONT_INLINE]
                  (r2v10 java.lang.Object) from 0x0057: CHECK_CAST (m9.j) (r2v10 java.lang.Object)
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
                */
            @Override // p051dc.a
            public final java.lang.Object invoke() {
                /*
                    r5 = this;
                    int r0 = r2
                    m9.k r1 = r5.f35914b
                    switch(r0) {
                        case 0: goto L15;
                        default: goto L7;
                    }
                L7:
                    kotlin.Lazy r0 = r1.f35925b
                    java.lang.Object r0 = r0.getValue()
                    kotlinx.coroutines.flow.E0 r0 = (kotlinx.coroutines.flow.E0) r0
                    kotlinx.coroutines.flow.G0 r1 = new kotlinx.coroutines.flow.G0
                    r1.<init>(r0)
                    return r1
                L15:
                    kotlin.Lazy r0 = r1.f35924a
                    java.lang.Object r0 = r0.getValue()
                    com.tencent.mmkv.MMKV r0 = (com.tencent.mmkv.MMKV) r0
                    java.lang.String r1 = com.ugreen.common.g.f27635O
                    int r0 = r0.g(r1)
                    r1 = 6
                    m9.j[] r1 = new p162m9.j[r1]
                    r2 = 0
                    m9.i r3 = p162m9.i.f35921b
                    r1[r2] = r3
                    m9.g r2 = p162m9.g.f35919b
                    r4 = 1
                    r1[r4] = r2
                    m9.h r2 = p162m9.h.f35920b
                    r4 = 2
                    r1[r4] = r2
                    m9.d r2 = p162m9.d.f35917b
                    r4 = 3
                    r1[r4] = r2
                    m9.e r2 = p162m9.e.f35918b
                    r4 = 4
                    r1[r4] = r2
                    m9.c r2 = p162m9.c.f35916b
                    r4 = 5
                    r1[r4] = r2
                    java.util.List r1 = kotlin.collections.t.b0(r1)
                    java.util.Iterator r1 = r1.iterator()
                L4c:
                    boolean r2 = r1.hasNext()
                    if (r2 == 0) goto L5e
                    java.lang.Object r2 = r1.next()
                    r4 = r2
                    m9.j r4 = (p162m9.j) r4
                    int r4 = r4.f35922a
                    if (r0 != r4) goto L4c
                    goto L5f
                L5e:
                    r2 = 0
                L5f:
                    m9.j r2 = (p162m9.j) r2
                    if (r2 != 0) goto L64
                    goto L65
                L64:
                    r3 = r2
                L65:
                    kotlinx.coroutines.flow.U0 r0 = kotlinx.coroutines.flow.AbstractC2086k.c(r3)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: p162m9.a.invoke():java.lang.Object");
            }
        });
    }

    public final j a() {
        return (j) ((U0) ((E0) this.f35925b.getValue())).getValue();
    }

    public final void b(j jVar) {
        if (jVar.equals(a())) {
            return;
        }
        U0 u3 = (U0) ((E0) this.f35925b.getValue());
        u3.getClass();
        u3.l(null, jVar);
        Lazy lazy = this.f35924a;
        ((MMKV) lazy.getValue()).o(jVar.f35922a, g.f27635O);
        if (jVar instanceof f) {
            MMKV mmkv = (MMKV) lazy.getValue();
            String str = g.f27636P;
            int iG = mmkv.g(str) + 1;
            boolean z10 = l.f27667a;
            Log.e("DMMigr Failed", "count is " + iG);
            ((MMKV) lazy.getValue()).o(iG, str);
        }
    }
}
