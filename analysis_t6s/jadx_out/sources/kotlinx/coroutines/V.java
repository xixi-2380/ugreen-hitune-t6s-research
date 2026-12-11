package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class V extends W implements I {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35063g = AtomicReferenceFieldUpdater.newUpdater(V.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35064h = AtomicReferenceFieldUpdater.newUpdater(V.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f35065i = AtomicIntegerFieldUpdater.newUpdater(V.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    @Override // kotlinx.coroutines.I
    public final void J(long j, C2122k c2122k) {
        long jN = D.n(j);
        if (jN < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            Q q3 = new Q(this, jN + jNanoTime, c2122k);
            q0(jNanoTime, q3);
            c2122k.v(new C2118h(q3, 2));
        }
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final void c0(kotlin.coroutines.h hVar, Runnable runnable) {
        n0(runnable);
    }

    @Override // kotlinx.coroutines.W
    public final long k0() {
        Runnable runnable;
        T t3;
        T tB;
        if (!l0()) {
            U u3 = (U) f35064h.get(this);
            if (u3 != null && kotlinx.coroutines.internal.x.f35314b.get(u3) != 0) {
                long jNanoTime = System.nanoTime();
                do {
                    synchronized (u3) {
                        try {
                            T[] tArr = u3.f35315a;
                            T t8 = tArr != null ? tArr[0] : null;
                            if (t8 == null) {
                                tB = null;
                            } else {
                                tB = ((jNanoTime - t8.f35061a) > 0L ? 1 : ((jNanoTime - t8.f35061a) == 0L ? 0 : -1)) >= 0 ? o0(t8) : false ? u3.b(0) : null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } while (tB != null);
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35063g;
            loop1: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                if (obj != null) {
                    if (obj instanceof kotlinx.coroutines.internal.l) {
                        kotlinx.coroutines.internal.l lVar = (kotlinx.coroutines.internal.l) obj;
                        Object objD = lVar.d();
                        if (objD != kotlinx.coroutines.internal.l.f35298g) {
                            runnable = (Runnable) objD;
                            break;
                        }
                        kotlinx.coroutines.internal.l lVarC = lVar.c();
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, lVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                        }
                    } else if (obj != D.c) {
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                                runnable = (Runnable) obj;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == obj);
                    }
                }
                runnable = null;
                break;
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            kotlin.collections.o oVar = this.f35068e;
            if (((oVar == null || oVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object obj2 = f35063g.get(this);
                if (obj2 != null) {
                    if (obj2 instanceof kotlinx.coroutines.internal.l) {
                        long j = kotlinx.coroutines.internal.l.f35297f.get((kotlinx.coroutines.internal.l) obj2);
                        if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                        }
                    } else if (obj2 == D.c) {
                        return Long.MAX_VALUE;
                    }
                }
                U u5 = (U) f35064h.get(this);
                if (u5 != null) {
                    synchronized (u5) {
                        T[] tArr2 = u5.f35315a;
                        t3 = tArr2 != null ? tArr2[0] : null;
                    }
                    if (t3 != null) {
                        long jNanoTime2 = t3.f35061a - System.nanoTime();
                        if (jNanoTime2 >= 0) {
                            return jNanoTime2;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    public void n0(Runnable runnable) {
        if (!o0(runnable)) {
            E.j.n0(runnable);
            return;
        }
        Thread threadI0 = i0();
        if (Thread.currentThread() != threadI0) {
            LockSupport.unpark(threadI0);
        }
    }

    public final boolean o0(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35063g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f35065i.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                    }
                }
                return true;
            }
            if (!(obj instanceof kotlinx.coroutines.internal.l)) {
                if (obj == D.c) {
                    return false;
                }
                kotlinx.coroutines.internal.l lVar = new kotlinx.coroutines.internal.l(8, true);
                lVar.a((Runnable) obj);
                lVar.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, lVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return true;
            }
            kotlinx.coroutines.internal.l lVar2 = (kotlinx.coroutines.internal.l) obj;
            int iA = lVar2.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                kotlinx.coroutines.internal.l lVarC = lVar2.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, lVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0027  */
    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:22:0x0034  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    public final boolean p0() {
        Object obj;
        long j;
        kotlin.collections.o oVar = this.f35068e;
        if (oVar != null ? oVar.isEmpty() : true) {
            U u3 = (U) f35064h.get(this);
            if (u3 == null) {
                obj = f35063g.get(this);
                if (obj != null) {
                    if (obj instanceof kotlinx.coroutines.internal.l) {
                        j = kotlinx.coroutines.internal.l.f35297f.get((kotlinx.coroutines.internal.l) obj);
                        if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                            return true;
                        }
                        return false;
                    }
                    if (obj == D.c) {
                    }
                }
                return true;
            }
            if (kotlinx.coroutines.internal.x.f35314b.get(u3) == 0) {
                obj = f35063g.get(this);
                if (obj != null) {
                    if (obj instanceof kotlinx.coroutines.internal.l) {
                        j = kotlinx.coroutines.internal.l.f35297f.get((kotlinx.coroutines.internal.l) obj);
                        if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                            return true;
                        }
                        return false;
                    }
                    if (obj == D.c) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void q0(long j, T t3) {
        int iA;
        Thread threadI0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35064h;
        T t8 = null;
        if (f35065i.get(this) != 0) {
            iA = 1;
        } else {
            U u3 = (U) atomicReferenceFieldUpdater.get(this);
            if (u3 == null) {
                U u5 = new U();
                u5.c = j;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, u5) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                kotlin.jvm.internal.h.d(obj);
                u3 = (U) obj;
            }
            iA = t3.a(j, u3, this);
        }
        if (iA != 0) {
            if (iA == 1) {
                m0(j, t3);
                return;
            } else {
                if (iA != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        U u9 = (U) atomicReferenceFieldUpdater.get(this);
        if (u9 != null) {
            synchronized (u9) {
                T[] tArr = u9.f35315a;
                t8 = tArr != null ? tArr[0] : null;
            }
        }
        if (t8 != t3 || Thread.currentThread() == (threadI0 = i0())) {
            return;
        }
        LockSupport.unpark(threadI0);
    }

    @Override // kotlinx.coroutines.W
    public void shutdown() {
        T tB;
        A0.f35036a.set(null);
        f35065i.set(this, 1);
        com.ugreen.unisdk.h6magic.custom.ota.e eVar = D.c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35063g;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, eVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof kotlinx.coroutines.internal.l) {
                ((kotlinx.coroutines.internal.l) obj).b();
                break;
            } else {
                if (obj == eVar) {
                    break;
                }
                kotlinx.coroutines.internal.l lVar = new kotlinx.coroutines.internal.l(8, true);
                lVar.a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, lVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (k0() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            U u3 = (U) f35064h.get(this);
            if (u3 == null) {
                return;
            }
            synchronized (u3) {
                tB = kotlinx.coroutines.internal.x.f35314b.get(u3) > 0 ? u3.b(0) : null;
            }
            if (tB == null) {
                return;
            } else {
                m0(jNanoTime, tB);
            }
        }
    }

    public N w(long j, Runnable runnable, kotlin.coroutines.h hVar) {
        return F.f35050a.w(j, runnable, hVar);
    }
}
