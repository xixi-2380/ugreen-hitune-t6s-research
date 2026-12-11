package Zc;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends Thread {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6804i = AtomicIntegerFieldUpdater.newUpdater(b.class, "workerCtl$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f6805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ref$ObjectRef f6806b;
    public CoroutineScheduler$WorkerState c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f6811h;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public b(c cVar, int i3) {
        this.f6811h = cVar;
        setDaemon(true);
        setContextClassLoader(c.class.getClassLoader());
        this.f6805a = new m();
        this.f6806b = new Ref$ObjectRef();
        this.c = CoroutineScheduler$WorkerState.DORMANT;
        this.nextParkedWorker = c.k;
        int iNanoTime = (int) System.nanoTime();
        this.f6809f = iNanoTime == 0 ? 42 : iNanoTime;
        f(i3);
    }

    public final i a(boolean z10) {
        i iVarE;
        i iVarE2;
        long j;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState = this.c;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = CoroutineScheduler$WorkerState.CPU_ACQUIRED;
        c cVar = this.f6811h;
        i iVar = null;
        m mVar = this.f6805a;
        if (coroutineScheduler$WorkerState != coroutineScheduler$WorkerState2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.f6813i;
            do {
                j = atomicLongFieldUpdater.get(cVar);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    mVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f6832b;
                        i iVar2 = (i) atomicReferenceFieldUpdater.get(mVar);
                        if (iVar2 == null || iVar2.f6824b.f55b != 1) {
                            int i3 = m.f6833d.get(mVar);
                            int i10 = m.c.get(mVar);
                            while (i3 != i10 && m.f6834e.get(mVar) != 0) {
                                i10--;
                                i iVarC = mVar.c(i10, true);
                                if (iVarC != null) {
                                    iVar = iVarC;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(mVar, iVar2, null)) {
                                iVar = iVar2;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(mVar) == iVar2);
                    }
                    if (iVar != null) {
                        return iVar;
                    }
                    i iVar3 = (i) cVar.f6818f.d();
                    return iVar3 == null ? i(1) : iVar3;
                }
            } while (!c.f6813i.compareAndSet(cVar, j, j - 4398046511104L));
            this.c = CoroutineScheduler$WorkerState.CPU_ACQUIRED;
        }
        if (z10) {
            boolean z11 = d(cVar.f6814a * 2) == 0;
            if (z11 && (iVarE2 = e()) != null) {
                return iVarE2;
            }
            mVar.getClass();
            i iVarB = (i) m.f6832b.getAndSet(mVar, null);
            if (iVarB == null) {
                iVarB = mVar.b();
            }
            if (iVarB != null) {
                return iVarB;
            }
            if (!z11 && (iVarE = e()) != null) {
                return iVarE;
            }
        } else {
            i iVarE3 = e();
            if (iVarE3 != null) {
                return iVarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i3) {
        int i10 = this.f6809f;
        int i11 = i10 ^ (i10 << 13);
        int i12 = i11 ^ (i11 >> 17);
        int i13 = i12 ^ (i12 << 5);
        this.f6809f = i13;
        int i14 = i3 - 1;
        return (i14 & i3) == 0 ? i13 & i14 : (i13 & Integer.MAX_VALUE) % i3;
    }

    public final i e() {
        int iD = d(2);
        c cVar = this.f6811h;
        if (iD == 0) {
            i iVar = (i) cVar.f6817e.d();
            return iVar != null ? iVar : (i) cVar.f6818f.d();
        }
        i iVar2 = (i) cVar.f6818f.d();
        return iVar2 != null ? iVar2 : (i) cVar.f6817e.d();
    }

    public final void f(int i3) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f6811h.f6816d);
        sb2.append("-worker-");
        sb2.append(i3 == 0 ? "TERMINATED" : String.valueOf(i3));
        setName(sb2.toString());
        this.indexInArray = i3;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(CoroutineScheduler$WorkerState coroutineScheduler$WorkerState) {
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = this.c;
        boolean z10 = coroutineScheduler$WorkerState2 == CoroutineScheduler$WorkerState.CPU_ACQUIRED;
        if (z10) {
            c.f6813i.addAndGet(this.f6811h, 4398046511104L);
        }
        if (coroutineScheduler$WorkerState2 != coroutineScheduler$WorkerState) {
            this.c = coroutineScheduler$WorkerState;
        }
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [T, Zc.i, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14, types: [Zc.i] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [Zc.i] */
    public final i i(int i3) {
        long j;
        T tC;
        long j2;
        long j3;
        T t3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c.f6813i;
        c cVar = this.f6811h;
        int i10 = (int) (atomicLongFieldUpdater.get(cVar) & 2097151);
        Object obj = null;
        if (i10 < 2) {
            return null;
        }
        int iD = d(i10);
        int i11 = 0;
        long jMin = Long.MAX_VALUE;
        while (i11 < i10) {
            iD++;
            if (iD > i10) {
                iD = 1;
            }
            b bVar = (b) cVar.f6819g.b(iD);
            if (bVar != null && bVar != this) {
                m mVar = bVar.f6805a;
                if (i3 != 3) {
                    mVar.getClass();
                    int i12 = m.f6833d.get(mVar);
                    int i13 = m.c.get(mVar);
                    boolean z10 = i3 == 1;
                    while (true) {
                        if (i12 != i13) {
                            j = 0;
                            if (!z10 || m.f6834e.get(mVar) != 0) {
                                int i14 = i12 + 1;
                                tC = mVar.c(i12, z10);
                                if (tC != 0) {
                                    break;
                                }
                                i12 = i14;
                            }
                        } else {
                            j = 0;
                        }
                        tC = obj;
                        break;
                    }
                } else {
                    tC = mVar.b();
                    j = 0;
                }
                Ref$ObjectRef ref$ObjectRef = this.f6806b;
                if (tC == 0) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f6832b;
                        ?? r14 = (i) atomicReferenceFieldUpdater.get(mVar);
                        if (r14 == 0) {
                            j2 = -1;
                        } else {
                            j2 = -1;
                            if (((r14.f6824b.f55b == 1 ? 1 : 2) & i3) != 0) {
                                k.f6829f.getClass();
                                m mVar2 = mVar;
                                long jNanoTime = System.nanoTime() - r14.f6823a;
                                long j9 = k.f6826b;
                                if (jNanoTime < j9) {
                                    j3 = j9 - jNanoTime;
                                    t3 = 0;
                                    break;
                                }
                                do {
                                    t3 = 0;
                                    if (atomicReferenceFieldUpdater.compareAndSet(mVar2, r14, null)) {
                                        ref$ObjectRef.element = r14;
                                        j3 = -1;
                                        break;
                                    }
                                } while (atomicReferenceFieldUpdater.get(mVar2) == r14);
                                mVar = mVar2;
                                obj = null;
                            }
                        }
                        j3 = -2;
                        t3 = obj;
                        break;
                    }
                } else {
                    ref$ObjectRef.element = tC;
                    t3 = obj;
                    j3 = -1;
                    j2 = -1;
                }
                if (j3 == j2) {
                    i iVar = (i) ref$ObjectRef.element;
                    ref$ObjectRef.element = t3;
                    return iVar;
                }
                if (j3 > j) {
                    jMin = Math.min(jMin, j3);
                }
            }
            i11++;
            obj = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f6808e = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long j;
        loop0: while (true) {
            boolean z10 = false;
            while (true) {
                if (c.j.get(this.f6811h) == 0) {
                    CoroutineScheduler$WorkerState coroutineScheduler$WorkerState = this.c;
                    CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = CoroutineScheduler$WorkerState.TERMINATED;
                    if (coroutineScheduler$WorkerState == coroutineScheduler$WorkerState2) {
                        break loop0;
                    }
                    i iVarA = a(this.f6810g);
                    if (iVarA != null) {
                        this.f6808e = 0L;
                        c cVar = this.f6811h;
                        int i3 = iVarA.f6824b.f55b;
                        this.f6807d = 0L;
                        if (this.c == CoroutineScheduler$WorkerState.PARKING) {
                            this.c = CoroutineScheduler$WorkerState.BLOCKING;
                        }
                        if (i3 != 0 && h(CoroutineScheduler$WorkerState.BLOCKING) && !cVar.n() && !cVar.m(c.f6813i.get(cVar))) {
                            cVar.n();
                        }
                        try {
                            iVarA.run();
                        } catch (Throwable th) {
                            Thread threadCurrentThread = Thread.currentThread();
                            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                        }
                        if (i3 != 0) {
                            c.f6813i.addAndGet(cVar, -2097152L);
                            if (this.c == coroutineScheduler$WorkerState2) {
                                break;
                            }
                            this.c = CoroutineScheduler$WorkerState.DORMANT;
                            break;
                        }
                        break;
                    }
                    this.f6810g = false;
                    if (this.f6808e == 0) {
                        Object obj = this.nextParkedWorker;
                        com.ugreen.unisdk.h6magic.custom.ota.e eVar = c.k;
                        if (obj != eVar) {
                            f6804i.set(this, -1);
                            while (this.nextParkedWorker != c.k) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6804i;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                c cVar2 = this.f6811h;
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = c.j;
                                if (atomicIntegerFieldUpdater2.get(cVar2) != 0) {
                                    break;
                                }
                                CoroutineScheduler$WorkerState coroutineScheduler$WorkerState3 = this.c;
                                CoroutineScheduler$WorkerState coroutineScheduler$WorkerState4 = CoroutineScheduler$WorkerState.TERMINATED;
                                if (coroutineScheduler$WorkerState3 == coroutineScheduler$WorkerState4) {
                                    break;
                                }
                                h(CoroutineScheduler$WorkerState.PARKING);
                                Thread.interrupted();
                                if (this.f6807d == 0) {
                                    j = 2097151;
                                    this.f6807d = System.nanoTime() + this.f6811h.c;
                                } else {
                                    j = 2097151;
                                }
                                LockSupport.parkNanos(this.f6811h.c);
                                if (System.nanoTime() - this.f6807d >= 0) {
                                    this.f6807d = 0L;
                                    c cVar3 = this.f6811h;
                                    synchronized (cVar3.f6819g) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(cVar3) != 0)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = c.f6813i;
                                                if (((int) (atomicLongFieldUpdater.get(cVar3) & j)) > cVar3.f6814a) {
                                                    if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                        int i10 = this.indexInArray;
                                                        f(0);
                                                        cVar3.l(this, i10, 0);
                                                        int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(cVar3) & j);
                                                        if (andDecrement != i10) {
                                                            Object objB = cVar3.f6819g.b(andDecrement);
                                                            kotlin.jvm.internal.h.d(objB);
                                                            b bVar = (b) objB;
                                                            cVar3.f6819g.c(i10, bVar);
                                                            bVar.f(i10);
                                                            cVar3.l(bVar, andDecrement, i10);
                                                        }
                                                        cVar3.f6819g.c(andDecrement, null);
                                                        this.c = coroutineScheduler$WorkerState4;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            }
                        } else {
                            c cVar4 = this.f6811h;
                            if (this.nextParkedWorker == eVar) {
                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = c.f6812h;
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(cVar4);
                                    int i11 = this.indexInArray;
                                    this.nextParkedWorker = cVar4.f6819g.b((int) (j2 & 2097151));
                                    c cVar5 = cVar4;
                                    if (c.f6812h.compareAndSet(cVar5, j2, ((j2 + 2097152) & (-2097152)) | ((long) i11))) {
                                        break;
                                    } else {
                                        cVar4 = cVar5;
                                    }
                                }
                            }
                        }
                    } else {
                        if (z10) {
                            h(CoroutineScheduler$WorkerState.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f6808e);
                            this.f6808e = 0L;
                            break;
                        }
                        z10 = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        h(CoroutineScheduler$WorkerState.TERMINATED);
    }
}
