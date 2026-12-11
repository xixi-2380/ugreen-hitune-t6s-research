package androidx.compose.foundation.relocation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f9161a = new androidx.compose.runtime.collection.d(new g[16]);

    /* JADX WARN: Code duplicated, block: B:31:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
    
        if (r12 >= r2) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
    
        if (r6 != r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(F.d r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1
            if (r0 == 0) goto L13
            r0 = r13
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1 r0 = (androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1 r0 = new androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            kotlin.m r3 = kotlin.m.f33901a
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 != r4) goto L36
            int r12 = r0.I$1
            int r2 = r0.I$0
            java.lang.Object r5 = r0.L$1
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            java.lang.Object r6 = r0.L$0
            F.d r6 = (F.d) r6
            kotlin.f.b(r13)
            r13 = r6
            goto L8b
        L36:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3e:
            kotlin.f.b(r13)
            androidx.compose.runtime.collection.d r13 = r11.f9161a
            int r2 = r13.c
            if (r2 <= 0) goto L8e
            java.lang.Object[] r13 = r13.f10719a
            r5 = 0
            r10 = r13
            r13 = r12
            r12 = r5
            r5 = r10
        L4e:
            r6 = r5[r12]
            androidx.compose.foundation.relocation.g r6 = (androidx.compose.foundation.relocation.g) r6
            r0.L$0 = r13
            r0.L$1 = r5
            r0.I$0 = r2
            r0.I$1 = r12
            r0.label = r4
            r6.getClass()
            androidx.compose.ui.modifier.h r7 = androidx.compose.foundation.relocation.b.f9160a
            java.lang.Object r7 = r6.a(r7)
            androidx.compose.foundation.relocation.c r7 = (androidx.compose.foundation.relocation.c) r7
            if (r7 != 0) goto L6b
            androidx.compose.foundation.relocation.i r7 = r6.f9158n
        L6b:
            androidx.compose.ui.layout.p r8 = r6.f9159o
            if (r8 == 0) goto L76
            boolean r9 = r8.j()
            if (r9 == 0) goto L76
            goto L77
        L76:
            r8 = 0
        L77:
            if (r8 != 0) goto L7b
        L79:
            r6 = r3
            goto L88
        L7b:
            androidx.compose.foundation.relocation.BringIntoViewRequesterNode$bringIntoView$2 r9 = new androidx.compose.foundation.relocation.BringIntoViewRequesterNode$bringIntoView$2
            r9.<init>()
            java.lang.Object r6 = r7.N(r8, r9, r0)
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r6 != r7) goto L79
        L88:
            if (r6 != r1) goto L8b
            return r1
        L8b:
            int r12 = r12 + r4
            if (r12 < r2) goto L4e
        L8e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.relocation.e.a(F.d, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
