package kotlinx.coroutines.selects;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.collections.s;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.InterfaceC2120i;
import kotlinx.coroutines.InterfaceC2121j;
import kotlinx.coroutines.N;
import kotlinx.coroutines.internal.r;
import p051dc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class e implements InterfaceC2120i, g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35380f = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "state$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.h f35381a;
    public Object c;
    private volatile /* synthetic */ Object state$volatile = h.f35386b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f35382b = new ArrayList(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35383d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f35384e = h.f35388e;

    public e(kotlin.coroutines.h hVar) {
        this.f35381a = hVar;
    }

    @Override // kotlinx.coroutines.InterfaceC2120i
    public final void a(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35380f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == h.c) {
                return;
            }
            com.ugreen.unisdk.h6magic.custom.ota.e eVar = h.f35387d;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, eVar)) {
                    ArrayList arrayList = this.f35382b;
                    if (arrayList == null) {
                        return;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((d) it.next()).a();
                    }
                    this.f35384e = h.f35388e;
                    this.f35382b = null;
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    @Override // kotlinx.coroutines.G0
    public final void b(r rVar, int i3) {
        this.c = rVar;
        this.f35383d = i3;
    }

    @Override // kotlinx.coroutines.selects.f
    public final void c(Object obj) {
        this.f35384e = obj;
    }

    @Override // kotlinx.coroutines.selects.f
    public final void d(N n6) {
        this.c = n6;
    }

    @Override // kotlinx.coroutines.selects.f
    public final boolean e(Object obj, Object obj2) {
        return l(obj, obj2) == 0;
    }

    public final Object f(ContinuationImpl continuationImpl) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35380f;
        Object obj = atomicReferenceFieldUpdater.get(this);
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        d dVar = (d) obj;
        Object obj2 = this.f35384e;
        ArrayList<d> arrayList = this.f35382b;
        if (arrayList != null) {
            for (d dVar2 : arrayList) {
                if (dVar2 != dVar) {
                    dVar2.a();
                }
            }
            atomicReferenceFieldUpdater.set(this, h.c);
            this.f35384e = h.f35388e;
            this.f35382b = null;
        }
        Object objInvoke = dVar.c.invoke(dVar.f35372a, dVar.f35374d, obj2);
        kotlin.jvm.internal.f fVar = dVar.f35375e;
        return dVar.f35374d == h.f35389f ? ((Function1) fVar).invoke(continuationImpl) : ((Function2) fVar).invoke(objInvoke, continuationImpl);
    }

    public Object g(ContinuationImpl continuationImpl) {
        return f35380f.get(this) instanceof d ? f(continuationImpl) : h(continuationImpl);
    }

    @Override // kotlinx.coroutines.selects.f
    public final kotlin.coroutines.h getContext() {
        return this.f35381a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(ContinuationImpl continuationImpl) {
        SelectImplementation$doSelectSuspend$1 selectImplementation$doSelectSuspend$1;
        Object obj;
        e eVar;
        if (continuationImpl instanceof SelectImplementation$doSelectSuspend$1) {
            selectImplementation$doSelectSuspend$1 = (SelectImplementation$doSelectSuspend$1) continuationImpl;
            int i3 = selectImplementation$doSelectSuspend$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                selectImplementation$doSelectSuspend$1.label = i3 - Integer.MIN_VALUE;
            } else {
                selectImplementation$doSelectSuspend$1 = new SelectImplementation$doSelectSuspend$1(this, continuationImpl);
            }
        } else {
            selectImplementation$doSelectSuspend$1 = new SelectImplementation$doSelectSuspend$1(this, continuationImpl);
        }
        Object obj2 = selectImplementation$doSelectSuspend$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = selectImplementation$doSelectSuspend$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            selectImplementation$doSelectSuspend$1.L$0 = this;
            selectImplementation$doSelectSuspend$1.label = 1;
            C2122k c2122k = new C2122k(1, J.c.J(selectImplementation$doSelectSuspend$1));
            c2122k.r();
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35380f;
                Object obj3 = atomicReferenceFieldUpdater.get(this);
                com.ugreen.unisdk.h6magic.custom.ota.e eVar2 = h.f35386b;
                obj = m.f33901a;
                if (obj3 == eVar2) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, c2122k)) {
                            c2122k.v(this);
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj3);
                } else {
                    if (!(obj3 instanceof List)) {
                        if (!(obj3 instanceof d)) {
                            throw new IllegalStateException(("unexpected state: " + obj3).toString());
                        }
                        d dVar = (d) obj3;
                        Object obj4 = this.f35384e;
                        o oVar = dVar.f35376f;
                        c2122k.p(oVar != null ? (Function1) oVar.invoke(this, dVar.f35374d, obj4) : null, obj);
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, eVar2)) {
                            Iterator it = ((Iterable) obj3).iterator();
                            while (it.hasNext()) {
                                d dVarI = i(it.next());
                                kotlin.jvm.internal.h.d(dVarI);
                                dVarI.f35377g = null;
                                dVarI.f35378h = -1;
                                k(dVarI, true);
                            }
                            break;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj3);
                }
            }
            Object objQ = c2122k.q();
            if (objQ == CoroutineSingletons.COROUTINE_SUSPENDED) {
                obj = objQ;
            }
            if (obj != coroutineSingletons) {
                eVar = this;
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj2);
            return obj2;
        }
        eVar = (e) selectImplementation$doSelectSuspend$1.L$0;
        kotlin.f.b(obj2);
        selectImplementation$doSelectSuspend$1.L$0 = null;
        selectImplementation$doSelectSuspend$1.label = 2;
        Object objF = eVar.f(selectImplementation$doSelectSuspend$1);
        return objF == coroutineSingletons ? coroutineSingletons : objF;
    }

    public final d i(Object obj) {
        ArrayList arrayList = this.f35382b;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        for (Object obj3 : arrayList) {
            if (((d) obj3).f35372a == obj) {
                obj2 = obj3;
                break;
            }
        }
        d dVar = (d) obj2;
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i iVar, Function2 function2) {
        k(new d(this, (kotlinx.coroutines.channels.c) iVar.f34681a, (o) iVar.f34682b, (o) iVar.c, null, (SuspendLambda) function2, (o) iVar.f34683d), false);
    }

    public final void k(d dVar, boolean z10) {
        Object obj = dVar.f35372a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35380f;
        if (atomicReferenceFieldUpdater.get(this) instanceof d) {
            return;
        }
        if (!z10) {
            ArrayList arrayList = this.f35382b;
            kotlin.jvm.internal.h.d(arrayList);
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((d) it.next()).f35372a == obj) {
                        throw new IllegalStateException(androidx.media3.common.d.f(obj, "Cannot use select clauses on the same object: ").toString());
                    }
                }
            }
        }
        dVar.f35373b.invoke(obj, this, dVar.f35374d);
        if (this.f35384e != h.f35388e) {
            atomicReferenceFieldUpdater.set(this, dVar);
            return;
        }
        if (!z10) {
            ArrayList arrayList2 = this.f35382b;
            kotlin.jvm.internal.h.d(arrayList2);
            arrayList2.add(dVar);
        }
        dVar.f35377g = this.c;
        dVar.f35378h = this.f35383d;
        this.c = null;
        this.f35383d = -1;
    }

    public final int l(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35380f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            boolean z10 = false;
            if (obj3 instanceof InterfaceC2121j) {
                d dVarI = i(obj);
                if (dVarI != null) {
                    o oVar = dVarI.f35376f;
                    Function1 function1 = oVar != null ? (Function1) oVar.invoke(this, dVarI.f35374d, obj2) : null;
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, dVarI)) {
                            InterfaceC2121j interfaceC2121j = (InterfaceC2121j) obj3;
                            this.f35384e = obj2;
                            o oVar2 = h.f35385a;
                            com.ugreen.unisdk.h6magic.custom.ota.e eVarE = interfaceC2121j.e(function1, m.f33901a);
                            if (eVarE == null) {
                                this.f35384e = h.f35388e;
                                return 2;
                            }
                            interfaceC2121j.u(eVarE);
                            return 0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj3);
                } else {
                    continue;
                }
            } else {
                if (kotlin.jvm.internal.h.b(obj3, h.c) ? true : obj3 instanceof d) {
                    return 3;
                }
                if (kotlin.jvm.internal.h.b(obj3, h.f35387d)) {
                    return 2;
                }
                if (kotlin.jvm.internal.h.b(obj3, h.f35386b)) {
                    List listH = kotlin.reflect.full.a.H(obj);
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, listH)) {
                            z10 = true;
                            break;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj3);
                    if (z10) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                    }
                    ArrayList arrayListR0 = s.R0((Collection) obj3, obj);
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, arrayListR0)) {
                            z10 = true;
                            break;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj3);
                    if (z10) {
                        return 1;
                    }
                }
            }
        }
    }
}
