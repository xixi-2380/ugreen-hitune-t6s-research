package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Contract;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o implements Gc.f {
    @Override // Gc.f
    public final ExternalOverridabilityCondition$Contract a() {
        return ExternalOverridabilityCondition$Contract.CONFLICTS_ONLY;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0044  */
    /* JADX WARN: Code duplicated, block: B:16:0x004f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0082 A[ADDED_TO_REGION] */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a5, code lost:
    
        if (r0.equals(com.th3rdwave.safeareacontext.g.l(r1, 2)) != false) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Gc.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Result b(kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b r6, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b r7, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e r8) {
        /*
            r5 = this;
            java.lang.String r0 = "superDescriptor"
            kotlin.jvm.internal.h.g(r6, r0)
            java.lang.String r0 = "subDescriptor"
            kotlin.jvm.internal.h.g(r7, r0)
            boolean r0 = r6 instanceof kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c
            if (r0 == 0) goto Lab
            boolean r0 = r7 instanceof kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s
            if (r0 == 0) goto Lab
            boolean r0 = p152lc.i.y(r7)
            if (r0 == 0) goto L1a
            goto Lab
        L1a:
            int r0 = kotlin.reflect.jvm.internal.impl.load.java.d.f34159l
            r0 = r7
            kotlin.reflect.jvm.internal.impl.descriptors.s r0 = (kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s) r0
            r1 = r0
            pc.m r1 = (p201pc.AbstractC2180m) r1
            kotlin.reflect.jvm.internal.impl.name.h r2 = r1.getName()
            java.lang.String r3 = "getName(...)"
            kotlin.jvm.internal.h.f(r2, r3)
            boolean r2 = kotlin.reflect.jvm.internal.impl.load.java.d.b(r2)
            if (r2 != 0) goto L44
            java.util.ArrayList r2 = kotlin.reflect.jvm.internal.impl.load.java.C.f34141a
            kotlin.reflect.jvm.internal.impl.name.h r1 = r1.getName()
            kotlin.jvm.internal.h.f(r1, r3)
            java.util.HashSet r2 = kotlin.reflect.jvm.internal.impl.load.java.C.j
            boolean r1 = r2.contains(r1)
            if (r1 != 0) goto L44
            goto Lab
        L44:
            r1 = r6
            kotlin.reflect.jvm.internal.impl.descriptors.c r1 = (kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c) r1
            kotlin.reflect.jvm.internal.impl.descriptors.c r1 = J.c.F(r1)
            boolean r2 = r6 instanceof kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s
            if (r2 == 0) goto L53
            r3 = r6
            kotlin.reflect.jvm.internal.impl.descriptors.s r3 = (kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s) r3
            goto L54
        L53:
            r3 = 0
        L54:
            if (r3 == 0) goto L61
            boolean r4 = r0.H0()
            boolean r3 = r3.H0()
            if (r4 != r3) goto L61
            goto L6a
        L61:
            if (r1 == 0) goto La8
            boolean r3 = r0.H0()
            if (r3 != 0) goto L6a
            goto La8
        L6a:
            boolean r3 = r8 instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
            if (r3 == 0) goto Lab
            kotlin.reflect.jvm.internal.impl.descriptors.s r3 = r0.y0()
            if (r3 == 0) goto L75
            goto Lab
        L75:
            if (r1 == 0) goto Lab
            boolean r8 = J.c.I(r8, r1)
            if (r8 == 0) goto L7e
            goto Lab
        L7e:
            boolean r8 = r1 instanceof kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s
            if (r8 == 0) goto La8
            if (r2 == 0) goto La8
            kotlin.reflect.jvm.internal.impl.descriptors.s r1 = (kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s) r1
            kotlin.reflect.jvm.internal.impl.descriptors.s r8 = kotlin.reflect.jvm.internal.impl.load.java.d.a(r1)
            if (r8 == 0) goto La8
            r8 = 2
            java.lang.String r0 = com.th3rdwave.safeareacontext.g.l(r0, r8)
            r1 = r6
            kotlin.reflect.jvm.internal.impl.descriptors.s r1 = (kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s) r1
            kotlin.reflect.jvm.internal.impl.descriptors.s r1 = r1.a()
            java.lang.String r2 = "getOriginal(...)"
            kotlin.jvm.internal.h.f(r1, r2)
            java.lang.String r8 = com.th3rdwave.safeareacontext.g.l(r1, r8)
            boolean r8 = r0.equals(r8)
            if (r8 == 0) goto La8
            goto Lab
        La8:
            kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Result r6 = kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Result.INCOMPATIBLE
            return r6
        Lab:
            boolean r6 = F0.a.x(r6, r7)
            if (r6 == 0) goto Lb4
            kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Result r6 = kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Result.INCOMPATIBLE
            return r6
        Lb4:
            kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Result r6 = kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Result.UNKNOWN
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.o.b(kotlin.reflect.jvm.internal.impl.descriptors.b, kotlin.reflect.jvm.internal.impl.descriptors.b, kotlin.reflect.jvm.internal.impl.descriptors.e):kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Result");
    }
}
