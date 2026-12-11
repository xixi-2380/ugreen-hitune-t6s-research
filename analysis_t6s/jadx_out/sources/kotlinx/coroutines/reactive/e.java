package kotlinx.coroutines.reactive;

import androidx.compose.foundation.text.o;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.AbstractC2054a;
import kotlinx.coroutines.channels.p;
import kotlinx.coroutines.channels.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends AbstractC2054a implements p, Ae.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f35348d = AtomicLongFieldUpdater.newUpdater(e.class, "_nRequested$volatile");
    private volatile /* synthetic */ long _nRequested$volatile;
    private volatile boolean cancelled;

    @Override // Ae.d
    public final void cancel() {
        this.cancelled = true;
        a(null);
    }

    @Override // kotlinx.coroutines.channels.s
    public final void f(Function1 function1) {
        throw new UnsupportedOperationException("PublisherCoroutine doesn't support invokeOnClose");
    }

    @Override // kotlinx.coroutines.channels.s
    public final Object g(Object obj) {
        throw null;
    }

    @Override // kotlinx.coroutines.AbstractC2054a
    public final void k0(Throwable th, boolean z10) {
        n0(th, z10);
    }

    @Override // kotlinx.coroutines.AbstractC2054a
    public final void l0(Object obj) {
        n0(null, false);
    }

    public final Throwable m0(Object obj) {
        obj.getClass();
        if (!isActive()) {
            throw null;
        }
        try {
            throw null;
        } catch (Throwable th) {
            this.cancelled = true;
            D(th);
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:?, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n0(java.lang.Throwable r8, boolean r9) {
        /*
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.reactive.e.f35348d
            long r2 = r0.get(r7)
            r4 = -2
            int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r1 != 0) goto Ld
            return
        Ld:
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto L56
            r4 = -1
            r1 = r7
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L0
            if (r6 != 0) goto L54
            r2 = 0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.reactive.e.f35348d     // Catch: java.lang.Throwable -> L53
            long r3 = r0.get(r7)     // Catch: java.lang.Throwable -> L53
            r5 = -2
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L52
            r0.set(r7, r5)     // Catch: java.lang.Throwable -> L53
            boolean r0 = r1.cancelled     // Catch: java.lang.Throwable -> L53
            if (r0 == 0) goto L39
            if (r8 == 0) goto L38
            if (r9 == 0) goto L37
            goto L38
        L37:
            throw r2     // Catch: java.lang.Throwable -> L53
        L38:
            throw r2
        L39:
            if (r8 != 0) goto L44
            throw r2     // Catch: java.lang.Throwable -> L3c
        L3c:
            r0 = move-exception
            r8 = r0
            kotlin.coroutines.h r9 = r1.c     // Catch: java.lang.Throwable -> L53
            kotlinx.coroutines.D.u(r8, r9)     // Catch: java.lang.Throwable -> L53
            goto L51
        L44:
            throw r2     // Catch: java.lang.Throwable -> L45
        L45:
            r0 = move-exception
            r9 = r0
            if (r9 == r8) goto L4c
            kotlin.d.a(r8, r9)     // Catch: java.lang.Throwable -> L53
        L4c:
            kotlin.coroutines.h r9 = r1.c     // Catch: java.lang.Throwable -> L53
            kotlinx.coroutines.D.u(r8, r9)     // Catch: java.lang.Throwable -> L53
        L51:
            throw r2
        L52:
            throw r2
        L53:
            throw r2
        L54:
            r8 = 0
            throw r8
        L56:
            r1 = r7
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Check failed."
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.reactive.e.n0(java.lang.Throwable, boolean):void");
    }

    @Override // Ae.d
    public final void request(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        long j3;
        if (j <= 0) {
            D(new IllegalArgumentException(o.i(j, "non-positive subscription request ")));
            return;
        }
        do {
            atomicLongFieldUpdater = f35348d;
            j2 = atomicLongFieldUpdater.get(this);
            if (j2 < 0) {
                return;
            }
            j3 = j2 + j;
            if (j3 < 0 || j == Long.MAX_VALUE) {
                j3 = Long.MAX_VALUE;
            }
            if (j2 == j3) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, j3));
        if (j2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.channels.s
    public final Object s(Object obj, Continuation continuation) {
        PublisherCoroutine$send$1 publisherCoroutine$send$1;
        if (continuation instanceof PublisherCoroutine$send$1) {
            publisherCoroutine$send$1 = (PublisherCoroutine$send$1) continuation;
            int i3 = publisherCoroutine$send$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                publisherCoroutine$send$1.label = i3 - Integer.MIN_VALUE;
            } else {
                publisherCoroutine$send$1 = new PublisherCoroutine$send$1(this, continuation);
            }
        } else {
            publisherCoroutine$send$1 = new PublisherCoroutine$send$1(this, continuation);
        }
        Object obj2 = publisherCoroutine$send$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = publisherCoroutine$send$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            publisherCoroutine$send$1.L$0 = this;
            publisherCoroutine$send$1.L$1 = obj;
            publisherCoroutine$send$1.label = 1;
            throw null;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj3 = publisherCoroutine$send$1.L$1;
        e eVar = (e) publisherCoroutine$send$1.L$0;
        kotlin.f.b(obj2);
        eVar.m0(obj3);
        throw null;
    }

    @Override // kotlinx.coroutines.channels.s
    public final boolean t() {
        return !isActive();
    }

    @Override // kotlinx.coroutines.channels.p
    public final s w() {
        return this;
    }
}
