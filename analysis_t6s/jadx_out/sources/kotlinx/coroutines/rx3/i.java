package kotlinx.coroutines.rx3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.AbstractC2054a;
import kotlinx.coroutines.channels.p;
import kotlinx.coroutines.channels.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends AbstractC2054a implements p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f35362d = AtomicIntegerFieldUpdater.newUpdater(i.class, "_signal$volatile");
    private volatile /* synthetic */ int _signal$volatile;

    @Override // kotlinx.coroutines.channels.s
    public final void f(Function1 function1) {
        throw new UnsupportedOperationException("RxObservableCoroutine doesn't support invokeOnClose");
    }

    @Override // kotlinx.coroutines.channels.s
    public final Object g(Object obj) {
        throw null;
    }

    @Override // kotlinx.coroutines.AbstractC2054a
    public final void k0(Throwable th, boolean z10) {
        if (f35362d.compareAndSet(this, 0, -1)) {
            throw null;
        }
    }

    @Override // kotlinx.coroutines.AbstractC2054a
    public final void l0(Object obj) {
        if (f35362d.compareAndSet(this, 0, -1)) {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:?, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:?, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:?, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.IllegalStateException m0() {
        /*
            r6 = this;
            boolean r0 = r6.isActive()
            if (r0 != 0) goto La1
            java.lang.Object r0 = r6.R()
            boolean r1 = r0 instanceof kotlinx.coroutines.m0
            java.lang.String r2 = "Job is still new or active: "
            if (r1 == 0) goto L2f
            kotlinx.coroutines.m0 r0 = (kotlinx.coroutines.m0) r0
            java.lang.Throwable r0 = r0.b()
            if (r0 == 0) goto L19
            goto L3d
        L19:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L2f:
            boolean r1 = r0 instanceof kotlinx.coroutines.InterfaceC2057b0
            if (r1 != 0) goto L8b
            boolean r1 = r0 instanceof kotlinx.coroutines.C2130t
            if (r1 == 0) goto L3c
            kotlinx.coroutines.t r0 = (kotlinx.coroutines.C2130t) r0
            java.lang.Throwable r0 = r0.f35411a
            goto L3d
        L3c:
            r0 = 0
        L3d:
            java.lang.Object r1 = r6.R()
            boolean r2 = r1 instanceof kotlinx.coroutines.C2130t
            if (r2 == 0) goto L51
            kotlinx.coroutines.t r1 = (kotlinx.coroutines.C2130t) r1
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = kotlinx.coroutines.C2130t.f35410b
            int r1 = r2.get(r1)
            if (r1 == 0) goto L51
            r1 = 1
            goto L52
        L51:
            r1 = 0
        L52:
            r2 = 0
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = kotlinx.coroutines.rx3.i.f35362d     // Catch: java.lang.Throwable -> L8a
            int r4 = r3.get(r6)     // Catch: java.lang.Throwable -> L8a
            r5 = -2
            if (r4 == r5) goto L89
            r3.set(r6, r5)     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L63
            r3 = r0
            goto L64
        L63:
            r3 = r2
        L64:
            kotlin.coroutines.h r4 = r6.c
            if (r3 == 0) goto L83
            boolean r5 = r3 instanceof io.reactivex.rxjava3.exceptions.UndeliverableException     // Catch: java.lang.Throwable -> L8a
            if (r5 == 0) goto L73
            if (r1 == 0) goto L6f
            goto L73
        L6f:
            kotlinx.coroutines.rx3.f.e(r0, r4)     // Catch: java.lang.Throwable -> L8a
            goto L88
        L73:
            java.util.concurrent.CancellationException r1 = r6.n()     // Catch: java.lang.Throwable -> L8a
            if (r3 != r1) goto L7a
            throw r2     // Catch: java.lang.Throwable -> L8a
        L7a:
            throw r2     // Catch: java.lang.Exception -> L7b java.lang.Throwable -> L8a
        L7b:
            r1 = move-exception
            kotlin.d.a(r0, r1)     // Catch: java.lang.Throwable -> L8a
            kotlinx.coroutines.rx3.f.e(r0, r4)     // Catch: java.lang.Throwable -> L8a
            goto L88
        L83:
            throw r2     // Catch: java.lang.Exception -> L84 java.lang.Throwable -> L8a
        L84:
            r0 = move-exception
            kotlinx.coroutines.rx3.f.e(r0, r4)     // Catch: java.lang.Throwable -> L8a
        L88:
            throw r2
        L89:
            throw r2
        L8a:
            throw r2
        L8b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        La1:
            r0 = 0
            throw r0     // Catch: java.lang.Throwable -> La3
        La3:
            r1 = move-exception
            io.reactivex.rxjava3.exceptions.UndeliverableException r2 = new io.reactivex.rxjava3.exceptions.UndeliverableException
            r2.<init>(r1)
            r6.D(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.rx3.i.m0():java.lang.IllegalStateException");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.channels.s
    public final Object s(Object obj, Continuation continuation) {
        RxObservableCoroutine$send$1 rxObservableCoroutine$send$1;
        if (continuation instanceof RxObservableCoroutine$send$1) {
            rxObservableCoroutine$send$1 = (RxObservableCoroutine$send$1) continuation;
            int i3 = rxObservableCoroutine$send$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rxObservableCoroutine$send$1.label = i3 - Integer.MIN_VALUE;
            } else {
                rxObservableCoroutine$send$1 = new RxObservableCoroutine$send$1(this, continuation);
            }
        } else {
            rxObservableCoroutine$send$1 = new RxObservableCoroutine$send$1(this, continuation);
        }
        Object obj2 = rxObservableCoroutine$send$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = rxObservableCoroutine$send$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            rxObservableCoroutine$send$1.L$0 = this;
            rxObservableCoroutine$send$1.L$1 = obj;
            rxObservableCoroutine$send$1.label = 1;
            throw null;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i iVar = (i) rxObservableCoroutine$send$1.L$0;
        kotlin.f.b(obj2);
        iVar.m0();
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
