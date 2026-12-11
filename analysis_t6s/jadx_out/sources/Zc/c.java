package Zc;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.D;
import kotlinx.coroutines.internal.p;
import kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Executor, Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f6812h = AtomicLongFieldUpdater.newUpdater(c.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f6813i = AtomicLongFieldUpdater.newUpdater(c.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater j = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isTerminated$volatile");
    public static final com.ugreen.unisdk.h6magic.custom.ota.e k = new com.ugreen.unisdk.h6magic.custom.ota.e("NOT_IN_STACK", 17);
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6815b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f6817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f6818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f6819g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public c(int i3, int i10, String str, long j2) {
        this.f6814a = i3;
        this.f6815b = i10;
        this.c = j2;
        this.f6816d = str;
        if (i3 < 1) {
            throw new IllegalArgumentException(d1.m(i3, "Core pool size ", " should be at least 1").toString());
        }
        if (i10 < i3) {
            throw new IllegalArgumentException(d1.k(i10, i3, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        if (i10 > 2097150) {
            throw new IllegalArgumentException(d1.m(i10, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j2 <= 0) {
            throw new IllegalArgumentException(o.j(j2, "Idle worker keep alive time ", " must be positive").toString());
        }
        this.f6817e = new f();
        this.f6818f = new f();
        this.f6819g = new p((i3 + 1) * 2);
        this.controlState$volatile = ((long) i3) << 42;
        this._isTerminated$volatile = 0;
    }

    public static /* synthetic */ void d(c cVar, Runnable runnable, int i3) {
        cVar.c(runnable, k.f6830g, (i3 & 4) == 0);
    }

    public final int a() {
        synchronized (this.f6819g) {
            try {
                if (j.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f6813i;
                long j2 = atomicLongFieldUpdater.get(this);
                int i3 = (int) (j2 & 2097151);
                int i10 = i3 - ((int) ((j2 & 4398044413952L) >> 21));
                if (i10 < 0) {
                    i10 = 0;
                }
                if (i10 >= this.f6814a) {
                    return 0;
                }
                if (i3 >= this.f6815b) {
                    return 0;
                }
                int i11 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i11 <= 0 || this.f6819g.b(i11) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                b bVar = new b(this, i11);
                this.f6819g.c(i11, bVar);
                if (i11 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i12 = i10 + 1;
                bVar.start();
                return i12;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Runnable runnable, A3.e eVar, boolean z10) {
        i jVar;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState;
        k.f6829f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof i) {
            jVar = (i) runnable;
            jVar.f6823a = jNanoTime;
            jVar.f6824b = eVar;
        } else {
            jVar = new j(runnable, jNanoTime, eVar);
        }
        boolean z11 = false;
        boolean z12 = jVar.f6824b.f55b == 1;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6813i;
        long jAddAndGet = z12 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        b bVar = threadCurrentThread instanceof b ? (b) threadCurrentThread : null;
        if (bVar == null || !kotlin.jvm.internal.h.b(bVar.f6811h, this)) {
            bVar = null;
        }
        if (bVar != null && (coroutineScheduler$WorkerState = bVar.c) != CoroutineScheduler$WorkerState.TERMINATED && (jVar.f6824b.f55b != 0 || coroutineScheduler$WorkerState != CoroutineScheduler$WorkerState.BLOCKING)) {
            bVar.f6810g = true;
            m mVar = bVar.f6805a;
            if (z10) {
                jVar = mVar.a(jVar);
            } else {
                mVar.getClass();
                i iVar = (i) m.f6832b.getAndSet(mVar, jVar);
                jVar = iVar == null ? null : mVar.a(iVar);
            }
        }
        if (jVar != null) {
            if (!(jVar.f6824b.f55b == 1 ? this.f6818f.a(jVar) : this.f6817e.a(jVar))) {
                throw new RejectedExecutionException(d1.p(this.f6816d, " was terminated", new StringBuilder()));
            }
        }
        if (z10 && bVar != null) {
            z11 = true;
        }
        if (z12) {
            if (z11 || n() || m(jAddAndGet)) {
                return;
            }
            n();
            return;
        }
        if (z11 || n() || m(atomicLongFieldUpdater.get(this))) {
            return;
        }
        n();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008a  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i3;
        i iVarA;
        if (j.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            b bVar = threadCurrentThread instanceof b ? (b) threadCurrentThread : null;
            if (bVar == null || !kotlin.jvm.internal.h.b(bVar.f6811h, this)) {
                bVar = null;
            }
            synchronized (this.f6819g) {
                i3 = (int) (f6813i.get(this) & 2097151);
            }
            if (1 <= i3) {
                int i10 = 1;
                while (true) {
                    Object objB = this.f6819g.b(i10);
                    kotlin.jvm.internal.h.d(objB);
                    b bVar2 = (b) objB;
                    if (bVar2 != bVar) {
                        while (bVar2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(bVar2);
                            bVar2.join(OkHttpUtils.DEFAULT_MILLISECONDS);
                        }
                        m mVar = bVar2.f6805a;
                        f fVar = this.f6818f;
                        mVar.getClass();
                        i iVar = (i) m.f6832b.getAndSet(mVar, null);
                        if (iVar != null) {
                            fVar.a(iVar);
                        }
                        while (true) {
                            i iVarB = mVar.b();
                            if (iVarB == null) {
                                break;
                            } else {
                                fVar.a(iVarB);
                            }
                        }
                    }
                    if (i10 == i3) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            this.f6818f.b();
            this.f6817e.b();
            while (true) {
                if (bVar != null) {
                    iVarA = bVar.a(true);
                    if (iVarA == null) {
                        iVarA = (i) this.f6817e.d();
                        if (iVarA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    iVarA = (i) this.f6817e.d();
                    if (iVarA == null && (iVarA = (i) this.f6818f.d()) == null) {
                        break;
                    }
                }
                try {
                    iVarA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (bVar != null) {
                bVar.h(CoroutineScheduler$WorkerState.TERMINATED);
            }
            f6812h.set(this, 0L);
            f6813i.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        d(this, runnable, 6);
    }

    public final void l(b bVar, int i3, int i10) {
        while (true) {
            long j2 = f6812h.get(this);
            int i11 = (int) (2097151 & j2);
            long j3 = (2097152 + j2) & (-2097152);
            if (i11 == i3) {
                if (i10 == 0) {
                    Object objC = bVar.c();
                    while (true) {
                        if (objC == k) {
                            i11 = -1;
                            break;
                        }
                        if (objC == null) {
                            i11 = 0;
                            break;
                        }
                        b bVar2 = (b) objC;
                        int iB = bVar2.b();
                        if (iB != 0) {
                            i11 = iB;
                            break;
                        }
                        objC = bVar2.c();
                    }
                } else {
                    i11 = i10;
                }
            }
            if (i11 >= 0) {
                if (f6812h.compareAndSet(this, j2, ((long) i11) | j3)) {
                    return;
                }
            }
        }
    }

    public final boolean m(long j2) {
        int i3 = ((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21));
        if (i3 < 0) {
            i3 = 0;
        }
        int i10 = this.f6814a;
        if (i3 < i10) {
            int iA = a();
            if (iA == 1 && i10 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean n() {
        com.ugreen.unisdk.h6magic.custom.ota.e eVar;
        int iB;
        while (true) {
            long j2 = f6812h.get(this);
            b bVar = (b) this.f6819g.b((int) (2097151 & j2));
            if (bVar == null) {
                bVar = null;
            } else {
                long j3 = (2097152 + j2) & (-2097152);
                Object objC = bVar.c();
                while (true) {
                    eVar = k;
                    if (objC == eVar) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    b bVar2 = (b) objC;
                    iB = bVar2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = bVar2.c();
                }
                if (iB >= 0) {
                    if (f6812h.compareAndSet(this, j2, ((long) iB) | j3)) {
                        bVar.g(eVar);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (bVar == null) {
                return false;
            }
            if (b.f6804i.compareAndSet(bVar, -1, 0)) {
                LockSupport.unpark(bVar);
                return true;
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        p pVar = this.f6819g;
        int iA = pVar.a();
        int i3 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 1; i14 < iA; i14++) {
            b bVar = (b) pVar.b(i14);
            if (bVar != null) {
                m mVar = bVar.f6805a;
                mVar.getClass();
                int i15 = m.f6832b.get(mVar) != null ? (m.c.get(mVar) - m.f6833d.get(mVar)) + 1 : m.c.get(mVar) - m.f6833d.get(mVar);
                int i16 = a.f6803a[bVar.c.ordinal()];
                if (i16 == 1) {
                    i11++;
                } else if (i16 == 2) {
                    i10++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i15);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (i16 == 3) {
                    i3++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(i15);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                } else if (i16 == 4) {
                    i12++;
                    if (i15 > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(i15);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else if (i16 == 5) {
                    i13++;
                }
            }
        }
        long j2 = f6813i.get(this);
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.f6816d);
        sb5.append('@');
        sb5.append(D.r(this));
        sb5.append("[Pool Size {core = ");
        int i17 = this.f6814a;
        sb5.append(i17);
        sb5.append(", max = ");
        androidx.media3.common.d.B(sb5, this.f6815b, "}, Worker States {CPU = ", i3, ", blocking = ");
        androidx.media3.common.d.B(sb5, i10, ", parked = ", i11, ", dormant = ");
        androidx.media3.common.d.B(sb5, i12, ", terminated = ", i13, "}, running workers queues = ");
        sb5.append(arrayList);
        sb5.append(", global CPU queue size = ");
        sb5.append(this.f6817e.c());
        sb5.append(", global blocking queue size = ");
        sb5.append(this.f6818f.c());
        sb5.append(", Control State {created workers= ");
        sb5.append((int) (2097151 & j2));
        sb5.append(", blocking tasks = ");
        sb5.append((int) ((4398044413952L & j2) >> 21));
        sb5.append(", CPUs acquired = ");
        sb5.append(i17 - ((int) ((j2 & 9223367638808264704L) >> 42)));
        sb5.append("}]");
        return sb5.toString();
    }
}
