package kotlinx.coroutines.channels;

import androidx.appcompat.widget.d1;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.D;
import kotlinx.coroutines.G0;
import kotlinx.coroutines.InterfaceC2121j;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class c implements f {
    public static final /* synthetic */ AtomicLongFieldUpdater c = AtomicLongFieldUpdater.newUpdater(c.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f35086d = AtomicLongFieldUpdater.newUpdater(c.class, "receivers$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f35087e = AtomicLongFieldUpdater.newUpdater(c.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f35088f = AtomicLongFieldUpdater.newUpdater(c.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35089g = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35090h = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35091i = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "bufferEndSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_closeCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.o f35093b;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public /* synthetic */ c() {
        this(Integer.MAX_VALUE);
    }

    public static void A(c cVar) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f35088f;
        if ((atomicLongFieldUpdater.addAndGet(cVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(cVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static Object K(c cVar, ContinuationImpl continuationImpl) {
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$1;
        k kVar;
        if (continuationImpl instanceof BufferedChannel$receiveCatching$1) {
            bufferedChannel$receiveCatching$1 = (BufferedChannel$receiveCatching$1) continuationImpl;
            int i3 = bufferedChannel$receiveCatching$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatching$1.label = i3 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(cVar, continuationImpl);
            }
        } else {
            bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(cVar, continuationImpl);
        }
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$2 = bufferedChannel$receiveCatching$1;
        Object obj = bufferedChannel$receiveCatching$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = bufferedChannel$receiveCatching$2.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((j) obj).f35116a;
        }
        kotlin.f.b(obj);
        k kVar2 = (k) f35090h.get(cVar);
        while (!cVar.C()) {
            long andIncrement = f35086d.getAndIncrement(cVar);
            long j2 = d.f35095b;
            long j3 = andIncrement / j2;
            int i11 = (int) (andIncrement % j2);
            if (kVar2.c != j3) {
                k kVarU = cVar.u(j3, kVar2);
                if (kVarU == null) {
                    continue;
                } else {
                    kVar = kVarU;
                }
            } else {
                kVar = kVar2;
            }
            c cVar2 = cVar;
            Object objQ = cVar2.Q(kVar, i11, null, andIncrement);
            if (objQ == d.f35103m) {
                throw new IllegalStateException("unexpected");
            }
            if (objQ != d.f35105o) {
                if (objQ != d.f35104n) {
                    kVar.b();
                    return objQ;
                }
                bufferedChannel$receiveCatching$2.label = 1;
                Object objL = cVar2.L(kVar, i11, andIncrement, bufferedChannel$receiveCatching$2);
                return objL == coroutineSingletons ? coroutineSingletons : objL;
            }
            if (andIncrement < cVar2.z()) {
                kVar.b();
            }
            cVar = cVar2;
            kVar2 = kVar;
        }
        return new h(cVar.v());
    }

    public static final k c(c cVar, long j2, k kVar) {
        Object objC;
        c cVar2;
        k kVar2 = d.f35094a;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
        loop0: while (true) {
            objC = kotlinx.coroutines.internal.a.c(kVar, j2, bufferedChannelKt$createSegmentFunction$1);
            if (!kotlinx.coroutines.internal.a.f(objC)) {
                kotlinx.coroutines.internal.r rVarD = kotlinx.coroutines.internal.a.d(objC);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35089g;
                    kotlinx.coroutines.internal.r rVar = (kotlinx.coroutines.internal.r) atomicReferenceFieldUpdater.get(cVar);
                    if (rVar.c >= rVarD.c) {
                        break loop0;
                    }
                    if (!rVarD.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(cVar, rVar, rVarD)) {
                            if (!rVar.f()) {
                                break loop0;
                            }
                            rVar.e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(cVar) == rVar);
                    if (rVarD.f()) {
                        rVarD.e();
                    }
                }
            } else {
                break;
            }
        }
        boolean zF = kotlinx.coroutines.internal.a.f(objC);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f35086d;
        if (zF) {
            cVar.t();
            if (kVar.c * ((long) d.f35095b) < atomicLongFieldUpdater.get(cVar)) {
                kVar.b();
                return null;
            }
        } else {
            k kVar3 = (k) kotlinx.coroutines.internal.a.d(objC);
            long j3 = kVar3.c;
            if (j3 <= j2) {
                return kVar3;
            }
            long j9 = ((long) d.f35095b) * j3;
            while (true) {
                long j10 = c.get(cVar);
                long j11 = 1152921504606846975L & j10;
                if (j11 >= j9) {
                    cVar2 = cVar;
                    break;
                }
                cVar2 = cVar;
                if (c.compareAndSet(cVar2, j10, (((long) ((int) (j10 >> 60))) << 60) + j11)) {
                    break;
                }
                cVar = cVar2;
            }
            if (j3 * ((long) d.f35095b) < atomicLongFieldUpdater.get(cVar2)) {
                kVar3.b();
            }
        }
        return null;
    }

    public static final void d(c cVar, Object obj, C2122k c2122k) {
        c2122k.resumeWith(Result.m708constructorimpl(kotlin.f.a(cVar.y())));
    }

    public static final void e(c cVar, kotlinx.coroutines.selects.f fVar) {
        k kVar;
        Object obj;
        cVar.getClass();
        k kVar2 = (k) f35090h.get(cVar);
        while (!cVar.C()) {
            long andIncrement = f35086d.getAndIncrement(cVar);
            long j2 = d.f35095b;
            long j3 = andIncrement / j2;
            int i3 = (int) (andIncrement % j2);
            if (kVar2.c != j3) {
                k kVarU = cVar.u(j3, kVar2);
                if (kVarU == null) {
                    continue;
                } else {
                    kVar = kVarU;
                }
            } else {
                kVar = kVar2;
            }
            Object objQ = cVar.Q(kVar, i3, fVar, andIncrement);
            kVar2 = kVar;
            if (objQ == d.f35103m) {
                G0 g3 = fVar instanceof G0 ? (G0) obj : null;
                if (g3 == null) {
                    obj = fVar;
                    return;
                }
                obj = fVar;
                cVar.J();
                g3.b(kVar2, i3);
                return;
            }
            if (objQ != d.f35105o) {
                if (objQ == d.f35104n) {
                    throw new IllegalStateException("unexpected");
                }
                kVar2.b();
                fVar.c(objQ);
                return;
            }
            if (andIncrement < cVar.z()) {
                kVar2.b();
            }
            cVar = cVar;
            fVar = fVar;
        }
        fVar.c(d.f35102l);
    }

    public static final int h(c cVar, k kVar, int i3, Object obj, long j2, Object obj2, boolean z10) {
        kVar.n(i3, obj);
        if (z10) {
            return cVar.R(kVar, i3, obj, j2, obj2, z10);
        }
        Object objL = kVar.l(i3);
        if (objL == null) {
            if (cVar.l(j2)) {
                if (kVar.k(i3, null, d.f35096d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (kVar.k(i3, null, obj2)) {
                    return 2;
                }
            }
        } else if (objL instanceof G0) {
            kVar.n(i3, null);
            if (cVar.O(objL, obj)) {
                kVar.o(i3, d.f35101i);
                cVar.I();
                return 0;
            }
            com.ugreen.unisdk.h6magic.custom.ota.e eVar = d.k;
            if (kVar.f35118f.getAndSet((i3 * 2) + 1, eVar) == eVar) {
                return 5;
            }
            kVar.m(i3, true);
            return 5;
        }
        return cVar.R(kVar, i3, obj, j2, obj2, z10);
    }

    public final boolean B(long j2, boolean z10) {
        int i3 = (int) (j2 >> 60);
        if (i3 != 0 && i3 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f35086d;
            if (i3 == 2) {
                n(1152921504606846975L & j2);
                if (z10) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35090h;
                        k kVarU = (k) atomicReferenceFieldUpdater.get(this);
                        long j3 = atomicLongFieldUpdater.get(this);
                        if (z() <= j3) {
                            break;
                        }
                        long j9 = d.f35095b;
                        long j10 = j3 / j9;
                        if (kVarU.c != j10 && (kVarU = u(j10, kVarU)) == null) {
                            if (((k) atomicReferenceFieldUpdater.get(this)).c < j10) {
                                break;
                            }
                        } else {
                            kVarU.b();
                            int i10 = (int) (j3 % j9);
                            while (true) {
                                Object objL = kVarU.l(i10);
                                if (objL != null && objL != d.f35097e) {
                                    if (objL != d.f35096d && (objL == d.j || objL == d.f35102l || objL == d.f35101i || objL == d.f35100h || (objL != d.f35099g && (objL == d.f35098f || j3 != atomicLongFieldUpdater.get(this))))) {
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                    }
                                } else if (kVarU.k(i10, objL, d.f35100h)) {
                                    r();
                                    break;
                                }
                            }
                            f35086d.compareAndSet(this, j3, j3 + 1);
                        }
                    }
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException(B.b(i3, "unexpected close status: ").toString());
                }
                k kVarN = n(1152921504606846975L & j2);
                Object objG = null;
                loop0: do {
                    for (int i11 = d.f35095b - 1; -1 < i11; i11--) {
                        long j11 = (kVarN.c * ((long) d.f35095b)) + ((long) i11);
                        while (true) {
                            Object objL2 = kVarN.l(i11);
                            if (objL2 == d.f35101i) {
                                break loop0;
                            }
                            if (objL2 != d.f35096d) {
                                if (objL2 != d.f35097e && objL2 != null) {
                                    if (!(objL2 instanceof G0) && !(objL2 instanceof u)) {
                                        com.ugreen.unisdk.h6magic.custom.ota.e eVar = d.f35099g;
                                        if (objL2 == eVar || objL2 == d.f35098f) {
                                            break loop0;
                                        }
                                        if (objL2 != eVar) {
                                            break;
                                        }
                                    } else {
                                        if (j11 < atomicLongFieldUpdater.get(this)) {
                                            break loop0;
                                        }
                                        G0 g3 = objL2 instanceof u ? ((u) objL2).f35123a : (G0) objL2;
                                        if (kVarN.k(i11, objL2, d.f35102l)) {
                                            objG = kotlinx.coroutines.internal.a.g(objG, g3);
                                            kVarN.n(i11, null);
                                            kVarN.i();
                                            break;
                                        }
                                    }
                                } else {
                                    if (kVarN.k(i11, objL2, d.f35102l)) {
                                        kVarN.i();
                                        break;
                                    }
                                }
                            } else {
                                if (j11 < atomicLongFieldUpdater.get(this)) {
                                    break loop0;
                                }
                                if (kVarN.k(i11, objL2, d.f35102l)) {
                                    kVarN.n(i11, null);
                                    kVarN.i();
                                    break;
                                }
                            }
                        }
                    }
                    kVarN = (k) ((kotlinx.coroutines.internal.d) kotlinx.coroutines.internal.d.f35279b.get(kVarN));
                } while (kVarN != null);
                if (objG != null) {
                    if (objG instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objG;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            N((G0) arrayList.get(size), false);
                        }
                    } else {
                        N((G0) objG, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean C() {
        return B(c.get(this), true);
    }

    public boolean D() {
        return false;
    }

    public final boolean E() {
        long j2 = f35087e.get(this);
        return j2 == 0 || j2 == Long.MAX_VALUE;
    }

    public final void F(long j2, k kVar) {
        k kVar2;
        k kVar3;
        while (kVar.c < j2 && (kVar3 = (k) kVar.c()) != null) {
            kVar = kVar3;
        }
        while (true) {
            if (!kVar.d() || (kVar2 = (k) kVar.c()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35091i;
                    kotlinx.coroutines.internal.r rVar = (kotlinx.coroutines.internal.r) atomicReferenceFieldUpdater.get(this);
                    if (rVar.c >= kVar.c) {
                        return;
                    }
                    if (!kVar.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, rVar, kVar)) {
                            if (rVar.f()) {
                                rVar.e();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == rVar);
                    if (kVar.f()) {
                        kVar.e();
                    }
                }
            } else {
                kVar = kVar2;
            }
        }
    }

    public final Object H(Object obj, Continuation continuation) {
        C2122k c2122k = new C2122k(1, J.c.J(continuation));
        c2122k.r();
        c2122k.resumeWith(Result.m708constructorimpl(kotlin.f.a(y())));
        Object objQ = c2122k.q();
        return objQ == CoroutineSingletons.COROUTINE_SUSPENDED ? objQ : kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object L(k kVar, int i3, long j2, ContinuationImpl continuationImpl) {
        BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 bufferedChannel$receiveCatchingOnNoWaiterSuspend$1;
        k kVar2;
        if (continuationImpl instanceof BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = (BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) continuationImpl;
            int i10 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label = i10 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, continuationImpl);
            }
        } else {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, continuationImpl);
        }
        Object objQ = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label;
        if (i11 == 0) {
            kotlin.f.b(objQ);
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.L$0 = this;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.L$1 = kVar;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.I$0 = i3;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.J$0 = j2;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label = 1;
            C2122k c2122kT = D.t(J.c.J(bufferedChannel$receiveCatchingOnNoWaiterSuspend$1));
            try {
                q qVar = new q(c2122kT);
                Object objQ2 = Q(kVar, i3, qVar, j2);
                if (objQ2 == d.f35103m) {
                    J();
                    qVar.b(kVar, i3);
                } else if (objQ2 == d.f35105o) {
                    if (j2 < z()) {
                        kVar.b();
                    }
                    k kVar3 = (k) f35090h.get(this);
                    while (true) {
                        if (C()) {
                            c2122kT.resumeWith(Result.m708constructorimpl(new j(new h(v()))));
                            break;
                        }
                        long andIncrement = f35086d.getAndIncrement(this);
                        long j3 = d.f35095b;
                        long j9 = andIncrement / j3;
                        int i12 = (int) (andIncrement % j3);
                        if (kVar3.c != j9) {
                            k kVarU = u(j9, kVar3);
                            if (kVarU != null) {
                                kVar2 = kVarU;
                            }
                        } else {
                            kVar2 = kVar3;
                        }
                        Object objQ3 = Q(kVar2, i12, qVar, andIncrement);
                        k kVar4 = kVar2;
                        if (objQ3 == d.f35103m) {
                            J();
                            qVar.b(kVar4, i12);
                            break;
                        }
                        if (objQ3 != d.f35105o) {
                            if (objQ3 == d.f35104n) {
                                throw new IllegalStateException("unexpected");
                            }
                            kVar4.b();
                            c2122kT.p(null, new j(objQ3));
                            break;
                        }
                        if (andIncrement < z()) {
                            kVar4.b();
                        }
                        kVar3 = kVar4;
                    }
                } else {
                    kVar.b();
                    c2122kT.p(null, new j(objQ2));
                }
                objQ = c2122kT.q();
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objQ == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (Throwable th) {
                c2122kT.A();
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objQ);
        }
        return ((j) objQ).f35116a;
    }

    public void M(kotlinx.coroutines.selects.f fVar, Object obj) {
        k kVar;
        k kVar2 = (k) f35089g.get(this);
        while (true) {
            long andIncrement = c.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zB = B(andIncrement, false);
            int i3 = d.f35095b;
            long j3 = i3;
            long j9 = j2 / j3;
            int i10 = (int) (j2 % j3);
            if (kVar2.c != j9) {
                k kVarC = c(this, j9, kVar2);
                if (kVarC != null) {
                    kVar = kVarC;
                } else if (zB) {
                    fVar.c(d.f35102l);
                    return;
                }
            } else {
                kVar = kVar2;
            }
            kotlinx.coroutines.selects.f fVar2 = fVar;
            Object obj2 = obj;
            int iH = h(this, kVar, i10, obj2, j2, fVar2, zB);
            kVar2 = kVar;
            kotlin.m mVar = kotlin.m.f33901a;
            if (iH == 0) {
                kVar2.b();
                fVar2.c(mVar);
                return;
            }
            if (iH == 1) {
                fVar2.c(mVar);
                return;
            }
            if (iH == 2) {
                if (zB) {
                    kVar2.i();
                    fVar2.c(d.f35102l);
                    return;
                } else {
                    G0 g3 = fVar2 instanceof G0 ? (G0) fVar2 : null;
                    if (g3 != null) {
                        g3.b(kVar2, i10 + i3);
                        return;
                    }
                    return;
                }
            }
            if (iH == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iH == 4) {
                if (j2 < f35086d.get(this)) {
                    kVar2.b();
                }
                fVar2.c(d.f35102l);
                return;
            } else {
                if (iH == 5) {
                    kVar2.b();
                }
                obj = obj2;
                fVar = fVar2;
            }
        }
    }

    public final void N(G0 g3, boolean z10) {
        if (g3 instanceof InterfaceC2121j) {
            ((Continuation) g3).resumeWith(Result.m708constructorimpl(kotlin.f.a(z10 ? x() : y())));
            return;
        }
        if (g3 instanceof q) {
            ((q) g3).f35121a.resumeWith(Result.m708constructorimpl(new j(new h(v()))));
            return;
        }
        if (!(g3 instanceof b)) {
            if (g3 instanceof kotlinx.coroutines.selects.f) {
                ((kotlinx.coroutines.selects.f) g3).e(this, d.f35102l);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + g3).toString());
            }
        }
        b bVar = (b) g3;
        C2122k c2122k = bVar.f35085b;
        kotlin.jvm.internal.h.d(c2122k);
        bVar.f35085b = null;
        bVar.f35084a = d.f35102l;
        Throwable thV = bVar.c.v();
        if (thV == null) {
            c2122k.resumeWith(Result.m708constructorimpl(Boolean.FALSE));
        } else {
            c2122k.resumeWith(Result.m708constructorimpl(kotlin.f.a(thV)));
        }
    }

    public final boolean O(Object obj, Object obj2) {
        if (obj instanceof kotlinx.coroutines.selects.f) {
            return ((kotlinx.coroutines.selects.f) obj).e(this, obj2);
        }
        if (obj instanceof q) {
            return d.a(((q) obj).f35121a, new j(obj2), null);
        }
        if (!(obj instanceof b)) {
            if (obj instanceof InterfaceC2121j) {
                return d.a((InterfaceC2121j) obj, obj2, null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        b bVar = (b) obj;
        C2122k c2122k = bVar.f35085b;
        kotlin.jvm.internal.h.d(c2122k);
        bVar.f35085b = null;
        bVar.f35084a = obj2;
        Boolean bool = Boolean.TRUE;
        bVar.c.getClass();
        return d.a(c2122k, bool, null);
    }

    public final boolean P(Object obj, k kVar, int i3) {
        TrySelectDetailedResult trySelectDetailedResult;
        boolean z10 = obj instanceof InterfaceC2121j;
        kotlin.m mVar = kotlin.m.f33901a;
        if (z10) {
            return d.a((InterfaceC2121j) obj, mVar, null);
        }
        if (!(obj instanceof kotlinx.coroutines.selects.f)) {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        int iL = ((kotlinx.coroutines.selects.e) obj).l(this, mVar);
        p051dc.o oVar = kotlinx.coroutines.selects.h.f35385a;
        if (iL == 0) {
            trySelectDetailedResult = TrySelectDetailedResult.SUCCESSFUL;
        } else if (iL == 1) {
            trySelectDetailedResult = TrySelectDetailedResult.REREGISTER;
        } else if (iL == 2) {
            trySelectDetailedResult = TrySelectDetailedResult.CANCELLED;
        } else {
            if (iL != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + iL).toString());
            }
            trySelectDetailedResult = TrySelectDetailedResult.ALREADY_SELECTED;
        }
        if (trySelectDetailedResult == TrySelectDetailedResult.REREGISTER) {
            kVar.n(i3, null);
        }
        return trySelectDetailedResult == TrySelectDetailedResult.SUCCESSFUL;
    }

    public final Object Q(k kVar, int i3, Object obj, long j2) {
        Object objL = kVar.l(i3);
        AtomicReferenceArray atomicReferenceArray = kVar.f35118f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c;
        if (objL == null) {
            if (j2 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return d.f35104n;
                }
                if (kVar.k(i3, objL, obj)) {
                    r();
                    return d.f35103m;
                }
            }
        } else if (objL == d.f35096d && kVar.k(i3, objL, d.f35101i)) {
            r();
            Object obj2 = atomicReferenceArray.get(i3 * 2);
            kVar.n(i3, null);
            return obj2;
        }
        while (true) {
            Object objL2 = kVar.l(i3);
            if (objL2 == null || objL2 == d.f35097e) {
                if (j2 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (kVar.k(i3, objL2, d.f35100h)) {
                        r();
                        return d.f35105o;
                    }
                } else {
                    if (obj == null) {
                        return d.f35104n;
                    }
                    if (kVar.k(i3, objL2, obj)) {
                        r();
                        return d.f35103m;
                    }
                }
            } else if (objL2 != d.f35096d) {
                com.ugreen.unisdk.h6magic.custom.ota.e eVar = d.j;
                if (objL2 == eVar) {
                    return d.f35105o;
                }
                if (objL2 == d.f35100h) {
                    return d.f35105o;
                }
                if (objL2 == d.f35102l) {
                    r();
                    return d.f35105o;
                }
                if (objL2 != d.f35099g && kVar.k(i3, objL2, d.f35098f)) {
                    boolean z10 = objL2 instanceof u;
                    if (z10) {
                        objL2 = ((u) objL2).f35123a;
                    }
                    if (P(objL2, kVar, i3)) {
                        kVar.o(i3, d.f35101i);
                        r();
                        Object obj3 = atomicReferenceArray.get(i3 * 2);
                        kVar.n(i3, null);
                        return obj3;
                    }
                    kVar.o(i3, eVar);
                    kVar.i();
                    if (z10) {
                        r();
                    }
                    return d.f35105o;
                }
            } else if (kVar.k(i3, objL2, d.f35101i)) {
                r();
                Object obj4 = atomicReferenceArray.get(i3 * 2);
                kVar.n(i3, null);
                return obj4;
            }
        }
    }

    public final int R(k kVar, int i3, Object obj, long j2, Object obj2, boolean z10) {
        while (true) {
            Object objL = kVar.l(i3);
            if (objL == null) {
                if (!l(j2) || z10) {
                    if (z10) {
                        if (kVar.k(i3, null, d.j)) {
                            kVar.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (kVar.k(i3, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (kVar.k(i3, null, d.f35096d)) {
                    break;
                }
            } else {
                if (objL != d.f35097e) {
                    com.ugreen.unisdk.h6magic.custom.ota.e eVar = d.k;
                    if (objL == eVar) {
                        kVar.n(i3, null);
                        return 5;
                    }
                    if (objL == d.f35100h) {
                        kVar.n(i3, null);
                        return 5;
                    }
                    if (objL == d.f35102l) {
                        kVar.n(i3, null);
                        t();
                        return 4;
                    }
                    kVar.n(i3, null);
                    if (objL instanceof u) {
                        objL = ((u) objL).f35123a;
                    }
                    if (O(objL, obj)) {
                        kVar.o(i3, d.f35101i);
                        I();
                        return 0;
                    }
                    if (kVar.f35118f.getAndSet((i3 * 2) + 1, eVar) != eVar) {
                        kVar.m(i3, true);
                    }
                    return 5;
                }
                if (kVar.k(i3, objL, d.f35096d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void S(long j2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        c cVar = this;
        if (cVar.E()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = f35087e;
            if (atomicLongFieldUpdater.get(cVar) > j2) {
                break;
            } else {
                cVar = this;
            }
        }
        int i3 = d.c;
        int i10 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f35088f;
            if (i10 < i3) {
                long j3 = atomicLongFieldUpdater.get(cVar);
                if (j3 == (4611686018427387903L & atomicLongFieldUpdater2.get(cVar)) && j3 == atomicLongFieldUpdater.get(cVar)) {
                    return;
                } else {
                    i10++;
                }
            } else {
                while (true) {
                    long j9 = atomicLongFieldUpdater2.get(cVar);
                    if (atomicLongFieldUpdater2.compareAndSet(cVar, j9, (j9 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        cVar = this;
                    }
                }
                while (true) {
                    long j10 = atomicLongFieldUpdater.get(cVar);
                    long j11 = atomicLongFieldUpdater2.get(cVar);
                    long j12 = j11 & 4611686018427387903L;
                    boolean z10 = (j11 & 4611686018427387904L) != 0;
                    if (j10 == j12 && j10 == atomicLongFieldUpdater.get(cVar)) {
                        break;
                    }
                    if (z10) {
                        cVar = this;
                    } else {
                        cVar = this;
                        atomicLongFieldUpdater2.compareAndSet(cVar, j11, 4611686018427387904L + j12);
                    }
                }
                while (true) {
                    long j13 = atomicLongFieldUpdater2.get(cVar);
                    if (atomicLongFieldUpdater2.compareAndSet(cVar, j13, j13 & 4611686018427387903L)) {
                        return;
                    } else {
                        cVar = this;
                    }
                }
            }
        }
    }

    @Override // kotlinx.coroutines.channels.r
    public final void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        m(cancellationException, true);
    }

    @Override // kotlinx.coroutines.channels.r
    public final Object b(ContinuationImpl continuationImpl) {
        return K(this, continuationImpl);
    }

    @Override // kotlinx.coroutines.channels.s
    public final void f(Function1 function1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = k;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, function1)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            com.ugreen.unisdk.h6magic.custom.ota.e eVar = d.f35107q;
            if (obj != eVar) {
                if (obj == d.f35108r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            com.ugreen.unisdk.h6magic.custom.ota.e eVar2 = d.f35108r;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, eVar, eVar2)) {
                    function1.invoke(v());
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == eVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:24:0x006d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    /* JADX WARN: Code duplicated, block: B:40:0x009c  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0057 A[SYNTHETIC] */
    @Override // kotlinx.coroutines.channels.s
    public Object g(Object obj) {
        int iH;
        kotlin.m mVar;
        G0 g3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c;
        long j2 = atomicLongFieldUpdater.get(this);
        long j3 = 1152921504606846975L;
        boolean z10 = B(j2, false) ? false : !l(j2 & 1152921504606846975L);
        i iVar = j.f35115b;
        if (z10) {
            return iVar;
        }
        p070f1.a aVar = d.j;
        k kVar = (k) f35089g.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j9 = andIncrement & j3;
            boolean zB = B(andIncrement, false);
            int i3 = d.f35095b;
            long j10 = j9 / ((long) i3);
            int i10 = (int) (j9 % ((long) i3));
            if (kVar.c == j10) {
                iH = h(this, kVar, i10, obj, j9, aVar, zB);
                mVar = kotlin.m.f33901a;
                if (iH != 0) {
                    kVar.b();
                    return mVar;
                }
                if (iH != 1) {
                    return mVar;
                }
                if (iH != 2) {
                    if (zB) {
                        kVar.i();
                        return new h(y());
                    }
                    if (aVar instanceof G0) {
                        g3 = (G0) aVar;
                    } else {
                        g3 = null;
                    }
                    if (g3 != null) {
                        g3.b(kVar, i10 + d.f35095b);
                    }
                    kVar.i();
                    return iVar;
                }
                if (iH != 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iH != 4) {
                    if (j9 < f35086d.get(this)) {
                        kVar.b();
                    }
                    return new h(y());
                }
                if (iH != 5) {
                    kVar.b();
                }
            } else {
                k kVarC = c(this, j10, kVar);
                if (kVarC != null) {
                    kVar = kVarC;
                    iH = h(this, kVar, i10, obj, j9, aVar, zB);
                    mVar = kotlin.m.f33901a;
                    if (iH != 0) {
                        kVar.b();
                        return mVar;
                    }
                    if (iH != 1) {
                        return mVar;
                    }
                    if (iH != 2) {
                        if (zB) {
                            kVar.i();
                            return new h(y());
                        }
                        if (aVar instanceof G0) {
                            g3 = (G0) aVar;
                        } else {
                            g3 = null;
                        }
                        if (g3 != null) {
                            g3.b(kVar, i10 + d.f35095b);
                        }
                        kVar.i();
                        return iVar;
                    }
                    if (iH != 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iH != 4) {
                        if (j9 < f35086d.get(this)) {
                            kVar.b();
                        }
                        return new h(y());
                    }
                    if (iH != 5) {
                        kVar.b();
                    }
                } else if (zB) {
                    return new h(y());
                }
            }
            j3 = 1152921504606846975L;
        }
    }

    @Override // kotlinx.coroutines.channels.r
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i i() {
        BufferedChannel$onReceive$1 bufferedChannel$onReceive$1 = BufferedChannel$onReceive$1.INSTANCE;
        kotlin.jvm.internal.h.e(bufferedChannel$onReceive$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        kotlin.jvm.internal.n.e(3, bufferedChannel$onReceive$1);
        BufferedChannel$onReceive$2 bufferedChannel$onReceive$2 = BufferedChannel$onReceive$2.INSTANCE;
        kotlin.jvm.internal.h.e(bufferedChannel$onReceive$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        kotlin.jvm.internal.n.e(3, bufferedChannel$onReceive$2);
        return new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i(this, bufferedChannel$onReceive$1, bufferedChannel$onReceive$2, this.f35093b);
    }

    @Override // kotlinx.coroutines.channels.r
    public final b iterator() {
        return new b(this);
    }

    @Override // kotlinx.coroutines.channels.r
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i j() {
        BufferedChannel$onReceiveCatching$1 bufferedChannel$onReceiveCatching$1 = BufferedChannel$onReceiveCatching$1.INSTANCE;
        kotlin.jvm.internal.h.e(bufferedChannel$onReceiveCatching$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        kotlin.jvm.internal.n.e(3, bufferedChannel$onReceiveCatching$1);
        BufferedChannel$onReceiveCatching$2 bufferedChannel$onReceiveCatching$2 = BufferedChannel$onReceiveCatching$2.INSTANCE;
        kotlin.jvm.internal.h.e(bufferedChannel$onReceiveCatching$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        kotlin.jvm.internal.n.e(3, bufferedChannel$onReceiveCatching$2);
        return new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i(this, bufferedChannel$onReceiveCatching$1, bufferedChannel$onReceiveCatching$2, this.f35093b);
    }

    @Override // kotlinx.coroutines.channels.r
    public final Object k() {
        k kVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f35086d;
        long j2 = atomicLongFieldUpdater.get(this);
        long j3 = c.get(this);
        if (B(j3, true)) {
            return new h(v());
        }
        long j9 = j3 & 1152921504606846975L;
        i iVar = j.f35115b;
        if (j2 >= j9) {
            return iVar;
        }
        Object obj = d.k;
        k kVar2 = (k) f35090h.get(this);
        while (!C()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j10 = d.f35095b;
            long j11 = andIncrement / j10;
            int i3 = (int) (andIncrement % j10);
            if (kVar2.c != j11) {
                k kVarU = u(j11, kVar2);
                if (kVarU == null) {
                    continue;
                } else {
                    kVar = kVarU;
                }
            } else {
                kVar = kVar2;
            }
            Object objQ = Q(kVar, i3, obj, andIncrement);
            k kVar3 = kVar;
            if (objQ == d.f35103m) {
                G0 g3 = obj instanceof G0 ? (G0) obj : null;
                if (g3 != null) {
                    J();
                    g3.b(kVar3, i3);
                }
                S(andIncrement);
                kVar3.i();
                return iVar;
            }
            if (objQ != d.f35105o) {
                if (objQ == d.f35104n) {
                    throw new IllegalStateException("unexpected");
                }
                kVar3.b();
                return objQ;
            }
            if (andIncrement < z()) {
                kVar3.b();
            }
            kVar2 = kVar3;
        }
        return new h(v());
    }

    public final boolean l(long j2) {
        return j2 < f35087e.get(this) || j2 < f35086d.get(this) + ((long) this.f35092a);
    }

    public final boolean m(Throwable th, boolean z10) {
        c cVar;
        boolean z11;
        long j2;
        long j3;
        long j9;
        Object obj;
        long j10;
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c;
        if (!z10) {
            cVar = this;
            break;
        }
        do {
            j11 = atomicLongFieldUpdater.get(this);
            if (((int) (j11 >> 60)) != 0) {
                cVar = this;
                break;
            }
            k kVar = d.f35094a;
            cVar = this;
        } while (!atomicLongFieldUpdater.compareAndSet(cVar, j11, (j11 & 1152921504606846975L) + (((long) 1) << 60)));
        com.ugreen.unisdk.h6magic.custom.ota.e eVar = d.f35109s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
            if (atomicReferenceFieldUpdater.compareAndSet(this, eVar, th)) {
                z11 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != eVar) {
                z11 = false;
                break;
            }
        }
        if (z10) {
            do {
                j10 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(cVar, j10, (((long) 3) << 60) + (j10 & 1152921504606846975L)));
        } else {
            do {
                j2 = atomicLongFieldUpdater.get(this);
                int i3 = (int) (j2 >> 60);
                if (i3 == 0) {
                    j3 = j2 & 1152921504606846975L;
                    j9 = 2;
                } else {
                    if (i3 != 1) {
                        break;
                    }
                    j3 = j2 & 1152921504606846975L;
                    j9 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(cVar, j2, (j9 << 60) + j3));
        }
        t();
        G();
        if (z11) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = k;
                obj = atomicReferenceFieldUpdater2.get(this);
                com.ugreen.unisdk.h6magic.custom.ota.e eVar2 = obj == null ? d.f35107q : d.f35108r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, eVar2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj);
            }
            if (obj != null) {
                kotlin.jvm.internal.n.e(1, obj);
                ((Function1) obj).invoke(v());
                return z11;
            }
        }
        return z11;
    }

    public final k n(long j2) {
        Object objG;
        long j3;
        Object obj = f35091i.get(this);
        k kVar = (k) f35089g.get(this);
        if (kVar.c > ((k) obj).c) {
            obj = kVar;
        }
        k kVar2 = (k) f35090h.get(this);
        if (kVar2.c > ((k) obj).c) {
            obj = kVar2;
        }
        kotlinx.coroutines.internal.d dVar = (kotlinx.coroutines.internal.d) obj;
        loop0: while (true) {
            dVar.getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.d.f35278a;
            Object obj2 = atomicReferenceFieldUpdater.get(dVar);
            com.ugreen.unisdk.h6magic.custom.ota.e eVar = kotlinx.coroutines.internal.a.f35273b;
            objG = null;
            if (obj2 == eVar) {
                break;
            }
            kotlinx.coroutines.internal.d dVar2 = (kotlinx.coroutines.internal.d) obj2;
            if (dVar2 == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(dVar, null, eVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(dVar) == null);
            } else {
                dVar = dVar2;
            }
        }
        k kVar3 = (k) dVar;
        if (D()) {
            k kVar4 = kVar3;
            loop2: while (true) {
                int i3 = d.f35095b - 1;
                while (true) {
                    if (-1 < i3) {
                        j3 = (kVar4.c * ((long) d.f35095b)) + ((long) i3);
                        if (j3 >= f35086d.get(this)) {
                            while (true) {
                                Object objL = kVar4.l(i3);
                                if (objL != null && objL != d.f35097e) {
                                    if (objL != d.f35096d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (kVar4.k(i3, objL, d.f35102l)) {
                                    kVar4.i();
                                    break;
                                }
                            }
                            i3--;
                        }
                    } else {
                        kVar4 = (k) ((kotlinx.coroutines.internal.d) kotlinx.coroutines.internal.d.f35279b.get(kVar4));
                        if (kVar4 == null) {
                        }
                    }
                    j3 = -1;
                    break;
                }
            }
            if (j3 != -1) {
                p(j3);
            }
        }
        loop5: for (k kVar5 = kVar3; kVar5 != null; kVar5 = (k) ((kotlinx.coroutines.internal.d) kotlinx.coroutines.internal.d.f35279b.get(kVar5))) {
            for (int i10 = d.f35095b - 1; -1 < i10; i10--) {
                if ((kVar5.c * ((long) d.f35095b)) + ((long) i10) < j2) {
                    break loop5;
                }
                while (true) {
                    Object objL2 = kVar5.l(i10);
                    if (objL2 != null && objL2 != d.f35097e) {
                        if (!(objL2 instanceof u)) {
                            if (!(objL2 instanceof G0)) {
                                break;
                            }
                            if (kVar5.k(i10, objL2, d.f35102l)) {
                                objG = kotlinx.coroutines.internal.a.g(objG, objL2);
                                kVar5.m(i10, true);
                                break;
                            }
                        } else {
                            if (kVar5.k(i10, objL2, d.f35102l)) {
                                objG = kotlinx.coroutines.internal.a.g(objG, ((u) objL2).f35123a);
                                kVar5.m(i10, true);
                                break;
                            }
                        }
                    } else {
                        if (kVar5.k(i10, objL2, d.f35102l)) {
                            kVar5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (objG != null) {
            if (!(objG instanceof ArrayList)) {
                N((G0) objG, true);
                return kVar3;
            }
            ArrayList arrayList = (ArrayList) objG;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                N((G0) arrayList.get(size), true);
            }
        }
        return kVar3;
    }

    @Override // kotlinx.coroutines.channels.r
    public final Object o(Continuation continuation) throws Throwable {
        k kVarU;
        k kVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35090h;
        k kVar2 = (k) atomicReferenceFieldUpdater.get(this);
        while (!C()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f35086d;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = d.f35095b;
            long j3 = andIncrement / j2;
            int i3 = (int) (andIncrement % j2);
            if (kVar2.c != j3) {
                kVarU = u(j3, kVar2);
                if (kVarU == null) {
                    continue;
                }
            } else {
                kVarU = kVar2;
            }
            Object objQ = Q(kVarU, i3, null, andIncrement);
            com.ugreen.unisdk.h6magic.custom.ota.e eVar = d.f35103m;
            if (objQ == eVar) {
                throw new IllegalStateException("unexpected");
            }
            com.ugreen.unisdk.h6magic.custom.ota.e eVar2 = d.f35105o;
            if (objQ == eVar2) {
                if (andIncrement < z()) {
                    kVarU.b();
                }
                kVar2 = kVarU;
            } else {
                if (objQ != d.f35104n) {
                    kVarU.b();
                    return objQ;
                }
                C2122k c2122kT = D.t(J.c.J(continuation));
                c cVar = this;
                try {
                    Object objQ2 = cVar.Q(kVarU, i3, c2122kT, andIncrement);
                    if (objQ2 != eVar) {
                        if (objQ2 == eVar2) {
                            if (andIncrement < z()) {
                                kVarU.b();
                            }
                            k kVar3 = (k) atomicReferenceFieldUpdater.get(this);
                            while (true) {
                                if (C()) {
                                    c2122kT.resumeWith(Result.m708constructorimpl(kotlin.f.a(x())));
                                    break;
                                }
                                long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                long j9 = d.f35095b;
                                long j10 = andIncrement2 / j9;
                                int i10 = (int) (andIncrement2 % j9);
                                try {
                                    if (kVar3.c != j10) {
                                        k kVarU2 = u(j10, kVar3);
                                        if (kVarU2 == null) {
                                            continue;
                                        } else {
                                            kVar = kVarU2;
                                        }
                                    } else {
                                        kVar = kVar3;
                                    }
                                    objQ2 = cVar.Q(kVar, i10, c2122kT, andIncrement2);
                                    k kVar4 = kVar;
                                    c2122kT = c2122kT;
                                    if (objQ2 == d.f35103m) {
                                        J();
                                        c2122kT.b(kVar4, i10);
                                        break;
                                    }
                                    if (objQ2 == d.f35105o) {
                                        if (andIncrement2 < z()) {
                                            kVar4.b();
                                        }
                                        cVar = this;
                                        kVar3 = kVar4;
                                    } else {
                                        if (objQ2 == d.f35104n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        kVar4.b();
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    c2122kT = c2122kT;
                                    Throwable th2 = th;
                                    c2122kT.A();
                                    throw th2;
                                }
                            }
                        } else {
                            kVarU.b();
                        }
                        c2122kT.p(null, objQ2);
                        break;
                    }
                    J();
                    c2122kT.b(kVarU, i3);
                    Object objQ3 = c2122kT.q();
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    return objQ3;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }
        Throwable thX = x();
        int i11 = kotlinx.coroutines.internal.s.f35306a;
        throw thX;
    }

    public void onNext(Object obj) {
        g(obj);
    }

    public final void p(long j2) {
        k kVar = (k) f35090h.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f35086d;
            long j3 = atomicLongFieldUpdater.get(this);
            if (j2 < Math.max(((long) this.f35092a) + j3, f35087e.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j3, 1 + j3)) {
                long j9 = d.f35095b;
                long j10 = j3 / j9;
                int i3 = (int) (j3 % j9);
                if (kVar.c != j10) {
                    k kVarU = u(j10, kVar);
                    if (kVarU != null) {
                        kVar = kVarU;
                    }
                }
                k kVar2 = kVar;
                if (Q(kVar2, i3, null, j3) != d.f35105o || j3 < z()) {
                    kVar2.b();
                }
                kVar = kVar2;
            }
        }
    }

    @Override // kotlinx.coroutines.channels.s
    public final boolean q(Throwable th) {
        return m(th, false);
    }

    public final void r() {
        Object objC;
        if (E()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35091i;
        k kVar = (k) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = f35087e.getAndIncrement(this);
            long j2 = andIncrement / ((long) d.f35095b);
            if (z() <= andIncrement) {
                if (kVar.c < j2 && kVar.c() != null) {
                    F(j2, kVar);
                }
                A(this);
                return;
            }
            if (kVar.c != j2) {
                BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
                while (true) {
                    objC = kotlinx.coroutines.internal.a.c(kVar, j2, bufferedChannelKt$createSegmentFunction$1);
                    if (!kotlinx.coroutines.internal.a.f(objC)) {
                        kotlinx.coroutines.internal.r rVarD = kotlinx.coroutines.internal.a.d(objC);
                        while (true) {
                            kotlinx.coroutines.internal.r rVar = (kotlinx.coroutines.internal.r) atomicReferenceFieldUpdater.get(this);
                            if (rVar.c >= rVarD.c) {
                                break;
                            }
                            if (!rVarD.j()) {
                                break;
                            }
                            do {
                                if (atomicReferenceFieldUpdater.compareAndSet(this, rVar, rVarD)) {
                                    if (!rVar.f()) {
                                        break;
                                    }
                                    rVar.e();
                                    break;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == rVar);
                            if (rVarD.f()) {
                                rVarD.e();
                            }
                        }
                    } else {
                        break;
                    }
                }
                k kVar2 = null;
                if (kotlinx.coroutines.internal.a.f(objC)) {
                    t();
                    F(j2, kVar);
                    A(this);
                } else {
                    k kVar3 = (k) kotlinx.coroutines.internal.a.d(objC);
                    long j3 = kVar3.c;
                    if (j3 > j2) {
                        long j9 = j3 * ((long) d.f35095b);
                        if (f35087e.compareAndSet(this, 1 + andIncrement, j9)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f35088f;
                            if ((atomicLongFieldUpdater.addAndGet(this, j9 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            A(this);
                        }
                    } else {
                        kVar2 = kVar3;
                    }
                }
                if (kVar2 == null) {
                    continue;
                } else {
                    kVar = kVar2;
                }
            }
            int i3 = (int) (andIncrement % ((long) d.f35095b));
            Object objL = kVar.l(i3);
            boolean z10 = objL instanceof G0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f35086d;
            if (!z10 || andIncrement < atomicLongFieldUpdater2.get(this) || !kVar.k(i3, objL, d.f35099g)) {
                while (true) {
                    Object objL2 = kVar.l(i3);
                    if (objL2 instanceof G0) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (kVar.k(i3, objL2, new u((G0) objL2))) {
                                A(this);
                                return;
                            }
                        } else if (kVar.k(i3, objL2, d.f35099g)) {
                            if (!P(objL2, kVar, i3)) {
                                kVar.o(i3, d.j);
                                kVar.i();
                                break;
                            } else {
                                kVar.o(i3, d.f35096d);
                                A(this);
                                return;
                            }
                        }
                    } else {
                        if (objL2 == d.j) {
                            break;
                        }
                        if (objL2 == null) {
                            if (kVar.k(i3, objL2, d.f35097e)) {
                                A(this);
                                return;
                            }
                        } else if (objL2 == d.f35096d || objL2 == d.f35100h || objL2 == d.f35101i || objL2 == d.k || objL2 == d.f35102l) {
                            A(this);
                            return;
                        } else if (objL2 != d.f35098f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objL2).toString());
                        }
                    }
                }
                A(this);
            } else if (P(objL, kVar, i3)) {
                kVar.o(i3, d.f35096d);
                A(this);
                return;
            } else {
                kVar.o(i3, d.j);
                kVar.i();
                A(this);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:93:0x0175  */
    /* JADX WARN: Code duplicated, block: B:95:0x0178 A[RETURN] */
    @Override // kotlinx.coroutines.channels.s
    public Object s(Object obj, Continuation continuation) throws Throwable {
        kotlin.m mVar;
        Object objM708constructorimpl;
        Object objQ;
        CoroutineSingletons coroutineSingletons;
        Object obj2;
        c cVar;
        k kVar;
        boolean z10;
        c cVar2 = this;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35089g;
        k kVar2 = (k) atomicReferenceFieldUpdater.get(cVar2);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(cVar2);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zB = cVar2.B(andIncrement, false);
            int i3 = d.f35095b;
            long j3 = i3;
            long j9 = j2 / j3;
            int i10 = (int) (j2 % j3);
            long j10 = kVar2.c;
            mVar = kotlin.m.f33901a;
            if (j10 != j9) {
                k kVarC = c(cVar2, j9, kVar2);
                if (kVarC != null) {
                    kVar2 = kVarC;
                } else if (zB) {
                    Object objH = H(obj, continuation);
                    if (objH != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return objH;
                }
            }
            int iH = h(cVar2, kVar2, i10, obj, j2, null, zB);
            if (iH == 0) {
                kVar2.b();
                return mVar;
            }
            if (iH == 1) {
                break;
            }
            if (iH != 2) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f35086d;
                if (iH == 3) {
                    C2122k c2122kT = D.t(J.c.J(continuation));
                    Object obj3 = obj;
                    try {
                        int iH2 = h(cVar2, kVar2, i10, obj3, j2, c2122kT, false);
                        try {
                            if (iH2 != 0) {
                                if (iH2 == 1) {
                                    objM708constructorimpl = Result.m708constructorimpl(mVar);
                                    c2122kT.resumeWith(objM708constructorimpl);
                                } else if (iH2 != 2) {
                                    if (iH2 != 4) {
                                        String str = "unexpected";
                                        if (iH2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        kVar2.b();
                                        k kVar3 = (k) atomicReferenceFieldUpdater.get(cVar2);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(cVar2);
                                            long j11 = andIncrement2 & 1152921504606846975L;
                                            boolean zB2 = cVar2.B(andIncrement2, false);
                                            int i11 = d.f35095b;
                                            atomicLongFieldUpdater = atomicLongFieldUpdater;
                                            long j12 = i11;
                                            str = str;
                                            long j13 = j11 / j12;
                                            int i12 = (int) (j11 % j12);
                                            atomicLongFieldUpdater2 = atomicLongFieldUpdater2;
                                            if (kVar3.c != j13) {
                                                k kVarC2 = c(cVar2, j13, kVar3);
                                                if (kVarC2 != null) {
                                                    z10 = zB2;
                                                    kVar = kVarC2;
                                                } else if (zB2) {
                                                    d(cVar2, obj3, c2122kT);
                                                }
                                            } else {
                                                kVar = kVar3;
                                                z10 = zB2;
                                            }
                                            int iH3 = h(cVar2, kVar, i12, obj3, j11, c2122kT, z10);
                                            Object obj4 = obj3;
                                            cVar = cVar2;
                                            k kVar4 = kVar;
                                            obj2 = obj4;
                                            if (iH3 == 0) {
                                                kVar4.b();
                                            } else if (iH3 != 1) {
                                                if (iH3 != 2) {
                                                    if (iH3 == 3) {
                                                        throw new IllegalStateException(str);
                                                    }
                                                    if (iH3 != 4) {
                                                        if (iH3 == 5) {
                                                            kVar4.b();
                                                        }
                                                        kVar3 = kVar4;
                                                        cVar2 = cVar;
                                                        obj3 = obj2;
                                                    } else if (j11 < atomicLongFieldUpdater2.get(cVar)) {
                                                        kVar4.b();
                                                    }
                                                } else if (z10) {
                                                    kVar4.i();
                                                } else {
                                                    c2122kT.b(kVar4, i12 + i11);
                                                }
                                            }
                                        }
                                        c2122kT.A();
                                        throw th;
                                    }
                                    obj2 = obj3;
                                    cVar = cVar2;
                                    if (j2 < atomicLongFieldUpdater2.get(cVar)) {
                                        kVar2.b();
                                    }
                                    d(cVar, obj2, c2122kT);
                                } else {
                                    c2122kT.b(kVar2, i10 + i3);
                                }
                                objQ = c2122kT.q();
                                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (objQ != coroutineSingletons) {
                                    objQ = mVar;
                                }
                                if (objQ == coroutineSingletons) {
                                    return objQ;
                                }
                            } else {
                                kVar2.b();
                            }
                            objM708constructorimpl = Result.m708constructorimpl(mVar);
                            c2122kT.resumeWith(objM708constructorimpl);
                            objQ = c2122kT.q();
                            coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            if (objQ != coroutineSingletons) {
                                objQ = mVar;
                            }
                            if (objQ == coroutineSingletons) {
                                return objQ;
                            }
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (iH == 4) {
                        if (j2 < atomicLongFieldUpdater2.get(cVar2)) {
                            kVar2.b();
                        }
                        Object objH2 = H(obj, continuation);
                        if (objH2 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                            break;
                        }
                        return objH2;
                    }
                    if (iH == 5) {
                        kVar2.b();
                    }
                }
            } else if (zB) {
                kVar2.i();
                Object objH3 = H(obj, continuation);
                if (objH3 == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return objH3;
                }
            }
            return mVar;
        }
        return mVar;
    }

    @Override // kotlinx.coroutines.channels.s
    public boolean t() {
        return B(c.get(this), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        int i3 = (int) (c.get(this) >> 60);
        if (i3 == 2) {
            sb2.append("closed,");
        } else if (i3 == 3) {
            sb2.append("cancelled,");
        }
        sb2.append("capacity=" + this.f35092a + StringUtil.COMMA);
        sb2.append("data=[");
        int i10 = 0;
        boolean z10 = true;
        List listB0 = kotlin.collections.t.b0(f35090h.get(this), f35089g.get(this), f35091i.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB0) {
            if (((k) obj) != d.f35094a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((k) next).c;
            do {
                Object next2 = it.next();
                long j3 = ((k) next2).c;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        k kVar = (k) next;
        long j9 = f35086d.get(this);
        long jZ = z();
        loop2: while (true) {
            int i11 = d.f35095b;
            int i12 = i10;
            while (i12 < i11) {
                long j10 = (kVar.c * ((long) d.f35095b)) + ((long) i12);
                if (j10 >= jZ && j10 >= j9) {
                    break loop2;
                }
                Object objL = kVar.l(i12);
                boolean z11 = z10;
                Object obj2 = kVar.f35118f.get(i12 * 2);
                if (objL instanceof InterfaceC2121j) {
                    string = (j10 >= j9 || j10 < jZ) ? (j10 >= jZ || j10 < j9) ? "cont" : "send" : "receive";
                } else if (objL instanceof kotlinx.coroutines.selects.f) {
                    string = (j10 >= j9 || j10 < jZ) ? (j10 >= jZ || j10 < j9) ? "select" : "onSend" : "onReceive";
                } else if (objL instanceof q) {
                    string = "receiveCatching";
                } else if (objL instanceof u) {
                    string = "EB(" + objL + ')';
                } else if (kotlin.jvm.internal.h.b(objL, d.f35098f) ? z11 : kotlin.jvm.internal.h.b(objL, d.f35099g)) {
                    string = "resuming_sender";
                } else {
                    if (!(objL == null ? z11 : objL.equals(d.f35097e) ? z11 : kotlin.jvm.internal.h.b(objL, d.f35101i) ? z11 : kotlin.jvm.internal.h.b(objL, d.f35100h) ? z11 : kotlin.jvm.internal.h.b(objL, d.k) ? z11 : kotlin.jvm.internal.h.b(objL, d.j) ? z11 : kotlin.jvm.internal.h.b(objL, d.f35102l))) {
                        string = objL.toString();
                    }
                    i12++;
                    z10 = z11;
                }
                if (obj2 != null) {
                    sb2.append("(" + string + StringUtil.COMMA + obj2 + "),");
                } else {
                    sb2.append(string + StringUtil.COMMA);
                }
                i12++;
                z10 = z11;
            }
            boolean z12 = z10;
            kVar = (k) kVar.c();
            if (kVar == null) {
                break;
            }
            z10 = z12;
            i10 = 0;
        }
        if (kotlin.text.q.O0(sb2) == ',') {
            kotlin.jvm.internal.h.f(sb2.deleteCharAt(sb2.length() - 1), "deleteCharAt(...)");
        }
        sb2.append("]");
        return sb2.toString();
    }

    public final k u(long j2, k kVar) {
        Object objC;
        long j3;
        k kVar2 = d.f35094a;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
        loop0: while (true) {
            objC = kotlinx.coroutines.internal.a.c(kVar, j2, bufferedChannelKt$createSegmentFunction$1);
            if (!kotlinx.coroutines.internal.a.f(objC)) {
                kotlinx.coroutines.internal.r rVarD = kotlinx.coroutines.internal.a.d(objC);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35090h;
                    kotlinx.coroutines.internal.r rVar = (kotlinx.coroutines.internal.r) atomicReferenceFieldUpdater.get(this);
                    if (rVar.c >= rVarD.c) {
                        break loop0;
                    }
                    if (!rVarD.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, rVar, rVarD)) {
                            if (!rVar.f()) {
                                break loop0;
                            }
                            rVar.e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == rVar);
                    if (rVarD.f()) {
                        rVarD.e();
                    }
                }
            } else {
                break;
            }
        }
        if (kotlinx.coroutines.internal.a.f(objC)) {
            t();
            if (kVar.c * ((long) d.f35095b) < z()) {
                kVar.b();
                return null;
            }
        } else {
            k kVar3 = (k) kotlinx.coroutines.internal.a.d(objC);
            long j9 = kVar3.c;
            if (!E() && j2 <= f35087e.get(this) / ((long) d.f35095b)) {
                loop3: while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f35091i;
                    kotlinx.coroutines.internal.r rVar2 = (kotlinx.coroutines.internal.r) atomicReferenceFieldUpdater2.get(this);
                    if (rVar2.c >= j9 || !kVar3.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, rVar2, kVar3)) {
                            if (!rVar2.f()) {
                                break loop3;
                            }
                            rVar2.e();
                            break loop3;
                        }
                    } while (atomicReferenceFieldUpdater2.get(this) == rVar2);
                    if (kVar3.f()) {
                        kVar3.e();
                    }
                }
            }
            if (j9 <= j2) {
                return kVar3;
            }
            long j10 = j9 * ((long) d.f35095b);
            do {
                j3 = f35086d.get(this);
                if (j3 >= j10) {
                    break;
                }
            } while (!f35086d.compareAndSet(this, j3, j10));
            if (j9 * ((long) d.f35095b) < z()) {
                kVar3.b();
            }
        }
        return null;
    }

    public final Throwable v() {
        return (Throwable) j.get(this);
    }

    public final Throwable x() {
        Throwable thV = v();
        return thV == null ? new ClosedReceiveChannelException("Channel was closed") : thV;
    }

    public final Throwable y() {
        Throwable thV = v();
        return thV == null ? new ClosedSendChannelException("Channel was closed") : thV;
    }

    public final long z() {
        return c.get(this) & 1152921504606846975L;
    }

    public c(int i3) {
        this.f35092a = i3;
        if (i3 < 0) {
            throw new IllegalArgumentException(d1.m(i3, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        k kVar = d.f35094a;
        this.bufferEnd$volatile = i3 != 0 ? i3 != Integer.MAX_VALUE ? i3 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f35087e.get(this);
        k kVar2 = new k(0L, null, this, 3);
        this.sendSegment$volatile = kVar2;
        this.receiveSegment$volatile = kVar2;
        if (E()) {
            kVar2 = d.f35094a;
            kotlin.jvm.internal.h.e(kVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = kVar2;
        this.f35093b = null;
        this._closeCause$volatile = d.f35109s;
    }

    public void G() {
    }

    public void I() {
    }

    public void J() {
    }
}
