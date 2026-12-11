package io.mimi.sdk.processing.internal.suspension;

import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f31676a;

    public a(List suspendables) {
        h.g(suspendables, "suspendables");
        this.f31676a = suspendables;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0078  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0078 -> B:21:0x007b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(kotlin.jvm.functions.Function2 r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof io.mimi.sdk.processing.internal.suspension.SessionSuspender$perform$1
            if (r0 == 0) goto L13
            r0 = r9
            io.mimi.sdk.processing.internal.suspension.SessionSuspender$perform$1 r0 = (io.mimi.sdk.processing.internal.suspension.SessionSuspender$perform$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.mimi.sdk.processing.internal.suspension.SessionSuspender$perform$1 r0 = new io.mimi.sdk.processing.internal.suspension.SessionSuspender$perform$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            java.lang.Object r8 = r0.L$4
            java.util.Collection r8 = (java.util.Collection) r8
            java.lang.Object r2 = r0.L$3
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r4 = r0.L$2
            java.util.Collection r4 = (java.util.Collection) r4
            java.lang.Object r5 = r0.L$1
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r6 = r0.L$0
            io.mimi.sdk.processing.internal.suspension.a r6 = (io.mimi.sdk.processing.internal.suspension.a) r6
            kotlin.f.b(r9)
            goto L7b
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            kotlin.f.b(r9)
            java.util.ArrayList r9 = new java.util.ArrayList
            java.util.List r2 = r7.f31676a
            int r4 = kotlin.collections.u.h0(r2)
            r9.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
            r6 = r9
            r9 = r8
            r8 = r6
            r6 = r7
        L59:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L83
            java.lang.Object r4 = r2.next()
            io.mimi.sdk.processing.internal.suspension.b r4 = (io.mimi.sdk.processing.internal.suspension.b) r4
            r0.L$0 = r6
            r0.L$1 = r9
            r0.L$2 = r8
            r0.L$3 = r2
            r0.L$4 = r8
            r0.label = r3
            java.lang.Object r4 = r9.invoke(r4, r0)
            if (r4 != r1) goto L78
            return r1
        L78:
            r5 = r9
            r9 = r4
            r4 = r8
        L7b:
            mb.c r9 = (p164mb.c) r9
            r8.add(r9)
            r8 = r4
            r9 = r5
            goto L59
        L83:
            java.util.List r8 = (java.util.List) r8
            java.util.Iterator r8 = r8.iterator()
        L89:
            boolean r9 = r8.hasNext()
            r0 = 0
            if (r9 == 0) goto La4
            java.lang.Object r9 = r8.next()
            mb.c r9 = (p164mb.c) r9
            boolean r1 = r9 instanceof p164mb.a
            if (r1 == 0) goto L9d
            mb.a r9 = (p164mb.a) r9
            goto L9e
        L9d:
            r9 = r0
        L9e:
            if (r9 == 0) goto La2
            java.lang.Exception r0 = r9.f35943a
        La2:
            if (r0 == 0) goto L89
        La4:
            if (r0 == 0) goto Lb0
            mb.a r8 = new mb.a
            boolean r9 = r6.d()
            r8.<init>(r0, r9)
            return r8
        Lb0:
            mb.b r8 = new mb.b
            boolean r9 = r6.d()
            r8.<init>(r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.processing.internal.suspension.a.a(kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // io.mimi.sdk.processing.internal.suspension.b
    public final Object b(ContinuationImpl continuationImpl) {
        return a(new SessionSuspender$resume$2(null), continuationImpl);
    }

    @Override // io.mimi.sdk.processing.internal.suspension.b
    public final Object c(ContinuationImpl continuationImpl) {
        return a(new SessionSuspender$suspend$2(null), continuationImpl);
    }

    @Override // io.mimi.sdk.processing.internal.suspension.b
    public final boolean d() {
        List list = this.f31676a;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((b) it.next()).d()) {
                return true;
            }
        }
        return false;
    }
}
