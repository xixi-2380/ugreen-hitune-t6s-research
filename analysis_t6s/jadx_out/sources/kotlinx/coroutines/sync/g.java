package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlinx.coroutines.G0;
import kotlinx.coroutines.InterfaceC2121j;
import kotlinx.coroutines.internal.r;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class g implements f {
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f35398d = AtomicLongFieldUpdater.newUpdater(g.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35399e = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f35400f = AtomicLongFieldUpdater.newUpdater(g.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f35401g = AtomicIntegerFieldUpdater.newUpdater(g.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f35403b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public g(int i3) {
        this.f35402a = i3;
        if (i3 <= 0) {
            throw new IllegalArgumentException(B.b(i3, "Semaphore should have at least 1 permit, but had ").toString());
        }
        if (i3 < 0) {
            throw new IllegalArgumentException(B.b(i3, "The number of acquired permits should be in 0..").toString());
        }
        i iVar = new i(0L, null, 2);
        this.head$volatile = iVar;
        this.tail$volatile = iVar;
        this._availablePermits$volatile = i3;
        this.f35403b = new Function1() { // from class: kotlinx.coroutines.sync.SemaphoreImpl$onCancellationRelease$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return m.f33901a;
            }

            public final void invoke(Throwable th) {
                this.this$0.b();
            }
        };
    }

    public final boolean a(G0 g3) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35399e;
        i iVar = (i) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f35400f.getAndIncrement(this);
        SemaphoreImpl$addAcquireToQueue$createNewSegment$1 semaphoreImpl$addAcquireToQueue$createNewSegment$1 = SemaphoreImpl$addAcquireToQueue$createNewSegment$1.INSTANCE;
        long j = andIncrement / ((long) h.f35408f);
        loop0: while (true) {
            objC = kotlinx.coroutines.internal.a.c(iVar, j, semaphoreImpl$addAcquireToQueue$createNewSegment$1);
            if (!kotlinx.coroutines.internal.a.f(objC)) {
                r rVarD = kotlinx.coroutines.internal.a.d(objC);
                while (true) {
                    r rVar = (r) atomicReferenceFieldUpdater.get(this);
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
        i iVar2 = (i) kotlinx.coroutines.internal.a.d(objC);
        AtomicReferenceArray atomicReferenceArray = iVar2.f35409e;
        int i3 = (int) (andIncrement % ((long) h.f35408f));
        while (!atomicReferenceArray.compareAndSet(i3, null, g3)) {
            if (atomicReferenceArray.get(i3) != null) {
                com.ugreen.unisdk.h6magic.custom.ota.e eVar = h.f35405b;
                com.ugreen.unisdk.h6magic.custom.ota.e eVar2 = h.c;
                while (!atomicReferenceArray.compareAndSet(i3, eVar, eVar2)) {
                    if (atomicReferenceArray.get(i3) != eVar) {
                        return false;
                    }
                }
                boolean z10 = g3 instanceof InterfaceC2121j;
                m mVar = m.f33901a;
                if (z10) {
                    ((InterfaceC2121j) g3).p(this.f35403b, mVar);
                    return true;
                }
                if (g3 instanceof kotlinx.coroutines.selects.f) {
                    ((kotlinx.coroutines.selects.f) g3).c(mVar);
                    return true;
                }
                throw new IllegalStateException(("unexpected: " + g3).toString());
            }
        }
        g3.b(iVar2, i3);
        return true;
    }

    public final void b() {
        int i3;
        Object objC;
        boolean zE;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f35401g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i10 = this.f35402a;
            if (andIncrement >= i10) {
                do {
                    i3 = atomicIntegerFieldUpdater.get(this);
                    if (i3 <= i10) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, i10));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i10).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            i iVar = (i) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f35398d.getAndIncrement(this);
            long j = andIncrement2 / ((long) h.f35408f);
            SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 semaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 = SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1.INSTANCE;
            while (true) {
                objC = kotlinx.coroutines.internal.a.c(iVar, j, semaphoreImpl$tryResumeNextFromQueue$createNewSegment$1);
                if (!kotlinx.coroutines.internal.a.f(objC)) {
                    r rVarD = kotlinx.coroutines.internal.a.d(objC);
                    while (true) {
                        r rVar = (r) atomicReferenceFieldUpdater.get(this);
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
            i iVar2 = (i) kotlinx.coroutines.internal.a.d(objC);
            AtomicReferenceArray atomicReferenceArray = iVar2.f35409e;
            iVar2.b();
            zE = false;
            if (iVar2.c <= j) {
                int i11 = (int) (andIncrement2 % ((long) h.f35408f));
                Object andSet = atomicReferenceArray.getAndSet(i11, h.f35405b);
                if (andSet == null) {
                    int i12 = h.f35404a;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= i12) {
                            com.ugreen.unisdk.h6magic.custom.ota.e eVar = h.f35405b;
                            com.ugreen.unisdk.h6magic.custom.ota.e eVar2 = h.f35406d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i11, eVar, eVar2)) {
                                    zE = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i11) == eVar);
                            zE = !zE;
                            break;
                        }
                        if (atomicReferenceArray.get(i11) == h.c) {
                            zE = true;
                            break;
                        }
                        i13++;
                    }
                } else if (andSet != h.f35407e) {
                    boolean z10 = andSet instanceof InterfaceC2121j;
                    m mVar = m.f33901a;
                    if (z10) {
                        InterfaceC2121j interfaceC2121j = (InterfaceC2121j) andSet;
                        com.ugreen.unisdk.h6magic.custom.ota.e eVarE = interfaceC2121j.e(this.f35403b, mVar);
                        if (eVarE != null) {
                            interfaceC2121j.u(eVarE);
                            zE = true;
                            break;
                            break;
                        }
                    } else {
                        if (!(andSet instanceof kotlinx.coroutines.selects.f)) {
                            throw new IllegalStateException(("unexpected: " + andSet).toString());
                        }
                        zE = ((kotlinx.coroutines.selects.f) andSet).e(this, mVar);
                    }
                }
            }
        } while (!zE);
    }
}
