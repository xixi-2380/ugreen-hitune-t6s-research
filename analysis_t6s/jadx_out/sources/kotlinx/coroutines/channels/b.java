package kotlinx.coroutines.channels;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.D;
import kotlinx.coroutines.G0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f35084a = d.f35106p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C2122k f35085b;
    public final /* synthetic */ c c;

    public b(c cVar) {
        this.c = cVar;
    }

    public final Object a(Continuation continuation) throws Throwable {
        k kVarU;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f35090h;
        c cVar = this.c;
        k kVar = (k) atomicReferenceFieldUpdater.get(cVar);
        while (!cVar.C()) {
            long andIncrement = c.f35086d.getAndIncrement(cVar);
            long j = d.f35095b;
            long j2 = andIncrement / j;
            int i3 = (int) (andIncrement % j);
            if (kVar.c != j2) {
                kVarU = cVar.u(j2, kVar);
                if (kVarU == null) {
                    continue;
                }
            } else {
                kVarU = kVar;
            }
            Object objQ = cVar.Q(kVarU, i3, null, andIncrement);
            c cVar2 = cVar;
            com.ugreen.unisdk.h6magic.custom.ota.e eVar = d.f35103m;
            if (objQ == eVar) {
                throw new IllegalStateException("unreachable");
            }
            com.ugreen.unisdk.h6magic.custom.ota.e eVar2 = d.f35105o;
            if (objQ != eVar2) {
                if (objQ != d.f35104n) {
                    kVarU.b();
                    this.f35084a = objQ;
                    return Boolean.TRUE;
                }
                c cVar3 = this.c;
                C2122k c2122kT = D.t(J.c.J(continuation));
                try {
                    this.f35085b = c2122kT;
                    Object objQ2 = cVar3.Q(kVarU, i3, this, andIncrement);
                    if (objQ2 != eVar) {
                        if (objQ2 == eVar2) {
                            if (andIncrement < cVar3.z()) {
                                kVarU.b();
                            }
                            k kVar2 = (k) c.f35090h.get(cVar3);
                            while (true) {
                                if (cVar3.C()) {
                                    C2122k c2122k = this.f35085b;
                                    kotlin.jvm.internal.h.d(c2122k);
                                    this.f35085b = null;
                                    this.f35084a = d.f35102l;
                                    Throwable thV = cVar2.v();
                                    if (thV != null) {
                                        c2122k.resumeWith(Result.m708constructorimpl(kotlin.f.a(thV)));
                                        break;
                                    }
                                    c2122k.resumeWith(Result.m708constructorimpl(Boolean.FALSE));
                                    break;
                                }
                                long andIncrement2 = c.f35086d.getAndIncrement(cVar3);
                                long j3 = d.f35095b;
                                long j9 = andIncrement2 / j3;
                                int i10 = (int) (andIncrement2 % j3);
                                if (kVar2.c != j9) {
                                    k kVarU2 = cVar3.u(j9, kVar2);
                                    if (kVarU2 != null) {
                                        kVar2 = kVarU2;
                                    }
                                }
                                Object objQ3 = cVar3.Q(kVar2, i10, this, andIncrement2);
                                if (objQ3 == d.f35103m) {
                                    cVar3.J();
                                    b(kVar2, i10);
                                    break;
                                }
                                if (objQ3 == d.f35105o) {
                                    if (andIncrement2 < cVar3.z()) {
                                        kVar2.b();
                                    }
                                } else {
                                    if (objQ3 == d.f35104n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    kVar2.b();
                                    this.f35084a = objQ3;
                                    this.f35085b = null;
                                }
                            }
                        } else {
                            kVarU.b();
                            this.f35084a = objQ2;
                            this.f35085b = null;
                        }
                        c2122kT.p(null, Boolean.TRUE);
                        break;
                    }
                    cVar3.J();
                    b(kVarU, i3);
                    Object objQ4 = c2122kT.q();
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    return objQ4;
                } catch (Throwable th) {
                    c2122kT.A();
                    throw th;
                }
            }
            if (andIncrement < cVar2.z()) {
                kVarU.b();
            }
            kVar = kVarU;
            cVar = cVar2;
        }
        this.f35084a = d.f35102l;
        Throwable thV2 = cVar.v();
        if (thV2 == null) {
            return Boolean.FALSE;
        }
        int i11 = kotlinx.coroutines.internal.s.f35306a;
        throw thV2;
    }

    @Override // kotlinx.coroutines.G0
    public final void b(kotlinx.coroutines.internal.r rVar, int i3) {
        C2122k c2122k = this.f35085b;
        if (c2122k != null) {
            c2122k.b(rVar, i3);
        }
    }

    public final Object c() throws Throwable {
        Object obj = this.f35084a;
        com.ugreen.unisdk.h6magic.custom.ota.e eVar = d.f35106p;
        if (obj == eVar) {
            throw new IllegalStateException("`hasNext()` has not been invoked");
        }
        this.f35084a = eVar;
        if (obj != d.f35102l) {
            return obj;
        }
        Throwable thX = this.c.x();
        int i3 = kotlinx.coroutines.internal.s.f35306a;
        throw thX;
    }
}
