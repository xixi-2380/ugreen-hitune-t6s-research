package kotlinx.coroutines.flow;

import java.util.Arrays;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.C2118h;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class L0 extends kotlinx.coroutines.flow.internal.a implements D0, InterfaceC2082i, kotlinx.coroutines.flow.internal.p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f35174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BufferOverflow f35175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object[] f35176h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f35177i;
    public long j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f35178l;

    public L0(int i3, int i10, BufferOverflow bufferOverflow) {
        this.f35173e = i3;
        this.f35174f = i10;
        this.f35175g = bufferOverflow;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0090, code lost:
    
        if (((kotlinx.coroutines.flow.W0) r9).b(r0) == r1) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.coroutines.intrinsics.CoroutineSingletons l(kotlinx.coroutines.flow.L0 r8, kotlinx.coroutines.flow.InterfaceC2084j r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.L0.l(kotlinx.coroutines.flow.L0, kotlinx.coroutines.flow.j, kotlin.coroutines.Continuation):kotlin.coroutines.intrinsics.CoroutineSingletons");
    }

    @Override // kotlinx.coroutines.flow.D0
    public final boolean a(Object obj) {
        int i3;
        boolean z10;
        Continuation[] continuationArrO = kotlinx.coroutines.flow.internal.b.f35226a;
        synchronized (this) {
            if (r(obj)) {
                continuationArrO = o(continuationArrO);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        for (Continuation continuation : continuationArrO) {
            if (continuation != null) {
                continuation.resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
            }
        }
        return z10;
    }

    @Override // kotlinx.coroutines.flow.internal.p
    public final InterfaceC2082i b(kotlin.coroutines.h hVar, int i3, BufferOverflow bufferOverflow) {
        return AbstractC2086k.o(this, hVar, i3, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2082i
    public final Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        return l(this, interfaceC2084j, continuation);
    }

    @Override // kotlinx.coroutines.flow.D0
    public final void d() throws Throwable {
        synchronized (this) {
            try {
                try {
                    u(p() + ((long) this.k), this.j, p() + ((long) this.k), p() + ((long) this.k) + ((long) this.f35178l));
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // kotlinx.coroutines.flow.D0, kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        Throwable th;
        Continuation[] continuationArrO;
        J0 j2;
        if (a(obj)) {
            return kotlin.m.f33901a;
        }
        C2122k c2122k = new C2122k(1, J.c.J(continuation));
        c2122k.r();
        Continuation[] continuationArrO2 = kotlinx.coroutines.flow.internal.b.f35226a;
        synchronized (this) {
            try {
                if (r(obj)) {
                    try {
                        c2122k.resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
                        continuationArrO = o(continuationArrO2);
                        j2 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    try {
                        J0 j3 = new J0(this, p() + ((long) (this.k + this.f35178l)), obj, c2122k);
                        n(j3);
                        this.f35178l++;
                        if (this.f35174f == 0) {
                            continuationArrO2 = o(continuationArrO2);
                        }
                        continuationArrO = continuationArrO2;
                        j2 = j3;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (j2 != null) {
                    c2122k.v(new C2118h(j2, 2));
                }
                for (Continuation continuation2 : continuationArrO) {
                    if (continuation2 != null) {
                        continuation2.resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
                    }
                }
                Object objQ = c2122k.q();
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objQ != coroutineSingletons) {
                    objQ = kotlin.m.f33901a;
                }
                return objQ == coroutineSingletons ? objQ : kotlin.m.f33901a;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final kotlinx.coroutines.flow.internal.c f() {
        M0 m2 = new M0();
        m2.f35181a = -1L;
        return m2;
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final kotlinx.coroutines.flow.internal.c[] g() {
        return new M0[2];
    }

    public final Object j(M0 m2, Continuation continuation) {
        C2122k c2122k = new C2122k(1, J.c.J(continuation));
        c2122k.r();
        synchronized (this) {
            try {
                if (s(m2) < 0) {
                    m2.f35182b = c2122k;
                } else {
                    c2122k.resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objQ = c2122k.q();
        return objQ == CoroutineSingletons.COROUTINE_SUSPENDED ? objQ : kotlin.m.f33901a;
    }

    public final void k() {
        if (this.f35174f != 0 || this.f35178l > 1) {
            Object[] objArr = this.f35176h;
            kotlin.jvm.internal.h.d(objArr);
            while (this.f35178l > 0) {
                long jP = p();
                int i3 = this.k;
                int i10 = this.f35178l;
                if (objArr[((int) ((jP + ((long) (i3 + i10))) - 1)) & (objArr.length - 1)] != AbstractC2086k.f35256a) {
                    return;
                }
                this.f35178l = i10 - 1;
                AbstractC2086k.e(objArr, p() + ((long) (this.k + this.f35178l)), null);
            }
        }
    }

    public final void m() {
        kotlinx.coroutines.flow.internal.c[] cVarArr;
        Object[] objArr = this.f35176h;
        kotlin.jvm.internal.h.d(objArr);
        AbstractC2086k.e(objArr, p(), null);
        this.k--;
        long jP = p() + 1;
        if (this.f35177i < jP) {
            this.f35177i = jP;
        }
        if (this.j < jP) {
            if (this.f35224b != 0 && (cVarArr = this.f35223a) != null) {
                for (kotlinx.coroutines.flow.internal.c cVar : cVarArr) {
                    if (cVar != null) {
                        M0 m2 = (M0) cVar;
                        long j = m2.f35181a;
                        if (j >= 0 && j < jP) {
                            m2.f35181a = jP;
                        }
                    }
                }
            }
            this.j = jP;
        }
    }

    public final void n(Object obj) {
        int i3 = this.k + this.f35178l;
        Object[] objArrQ = this.f35176h;
        if (objArrQ == null) {
            objArrQ = q(null, 0, 2);
        } else if (i3 >= objArrQ.length) {
            objArrQ = q(objArrQ, i3, objArrQ.length * 2);
        }
        AbstractC2086k.e(objArrQ, p() + ((long) i3), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.coroutines.Continuation[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final Continuation[] o(Continuation[] continuationArr) {
        kotlinx.coroutines.flow.internal.c[] cVarArr;
        M0 m2;
        C2122k c2122k;
        int length = continuationArr.length;
        if (this.f35224b != 0 && (cVarArr = this.f35223a) != null) {
            int length2 = cVarArr.length;
            int i3 = 0;
            while (i3 < length2) {
                kotlinx.coroutines.flow.internal.c cVar = cVarArr[i3];
                if (cVar == null || (c2122k = (m2 = (M0) cVar).f35182b) == null || s(m2) < 0) {
                    continuationArr = continuationArr;
                } else {
                    if (length >= continuationArr.length) {
                        continuationArr = continuationArr;
                        continuationArr = continuationArr;
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) continuationArr, Math.max(2, continuationArr.length * 2));
                        kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(...)");
                        continuationArr = objArrCopyOf;
                    }
                    continuationArr = continuationArr;
                    continuationArr = continuationArr;
                    ((Continuation[]) continuationArr)[length] = c2122k;
                    m2.f35182b = null;
                    length++;
                }
                i3++;
                continuationArr = continuationArr;
            }
            continuationArr = continuationArr;
        }
        return (Continuation[]) continuationArr;
    }

    public final long p() {
        return Math.min(this.j, this.f35177i);
    }

    public final Object[] q(Object[] objArr, int i3, int i10) {
        if (i10 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i10];
        this.f35176h = objArr2;
        if (objArr != null) {
            long jP = p();
            for (int i11 = 0; i11 < i3; i11++) {
                long j = ((long) i11) + jP;
                AbstractC2086k.e(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    public final boolean r(Object obj) {
        int i3;
        long jP;
        long j;
        int i10 = this.f35224b;
        int i11 = this.f35173e;
        if (i10 != 0) {
            int i12 = this.k;
            int i13 = this.f35174f;
            if (i12 < i13 || this.j > this.f35177i) {
                n(obj);
                i3 = this.k + 1;
                this.k = i3;
                if (i3 > i13) {
                    m();
                }
                jP = p() + ((long) this.k);
                j = this.f35177i;
                if (((int) (jP - j)) > i11) {
                    u(1 + j, this.j, p() + ((long) this.k), p() + ((long) this.k) + ((long) this.f35178l));
                }
            } else {
                int i14 = K0.f35172a[this.f35175g.ordinal()];
                if (i14 == 1) {
                    return false;
                }
                if (i14 != 2) {
                    n(obj);
                    i3 = this.k + 1;
                    this.k = i3;
                    if (i3 > i13) {
                        m();
                    }
                    jP = p() + ((long) this.k);
                    j = this.f35177i;
                    if (((int) (jP - j)) > i11) {
                        u(1 + j, this.j, p() + ((long) this.k), p() + ((long) this.k) + ((long) this.f35178l));
                    }
                }
            }
        } else if (i11 != 0) {
            n(obj);
            int i15 = this.k + 1;
            this.k = i15;
            if (i15 > i11) {
                m();
            }
            this.j = p() + ((long) this.k);
            return true;
        }
        return true;
    }

    public final long s(M0 m2) {
        long j = m2.f35181a;
        if (j < p() + ((long) this.k)) {
            return j;
        }
        if (this.f35174f <= 0 && j <= p() && this.f35178l != 0) {
            return j;
        }
        return -1L;
    }

    public final Object t(M0 m2) {
        Object obj;
        Continuation[] continuationArrV = kotlinx.coroutines.flow.internal.b.f35226a;
        synchronized (this) {
            try {
                long jS = s(m2);
                if (jS < 0) {
                    obj = AbstractC2086k.f35256a;
                } else {
                    long j = m2.f35181a;
                    Object[] objArr = this.f35176h;
                    kotlin.jvm.internal.h.d(objArr);
                    Object obj2 = objArr[((int) jS) & (objArr.length - 1)];
                    if (obj2 instanceof J0) {
                        obj2 = ((J0) obj2).c;
                    }
                    m2.f35181a = jS + 1;
                    Object obj3 = obj2;
                    continuationArrV = v(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : continuationArrV) {
            if (continuation != null) {
                continuation.resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
            }
        }
        return obj;
    }

    public final void u(long j, long j2, long j3, long j9) {
        long jMin = Math.min(j2, j);
        for (long jP = p(); jP < jMin; jP++) {
            Object[] objArr = this.f35176h;
            kotlin.jvm.internal.h.d(objArr);
            AbstractC2086k.e(objArr, jP, null);
        }
        this.f35177i = j;
        this.j = j2;
        this.k = (int) (j3 - jMin);
        this.f35178l = (int) (j9 - j3);
    }

    public final Continuation[] v(long j) {
        long j2;
        long j3;
        Continuation[] continuationArr;
        Continuation[] continuationArr2;
        kotlinx.coroutines.flow.internal.c[] cVarArr;
        com.ugreen.unisdk.h6magic.custom.ota.e eVar = AbstractC2086k.f35256a;
        Continuation[] continuationArr3 = kotlinx.coroutines.flow.internal.b.f35226a;
        if (j <= this.j) {
            long jP = p();
            long j9 = ((long) this.k) + jP;
            int i3 = this.f35174f;
            if (i3 == 0 && this.f35178l > 0) {
                j9++;
            }
            int i10 = 0;
            if (this.f35224b != 0 && (cVarArr = this.f35223a) != null) {
                for (kotlinx.coroutines.flow.internal.c cVar : cVarArr) {
                    if (cVar != null) {
                        long j10 = ((M0) cVar).f35181a;
                        if (j10 >= 0 && j10 < j9) {
                            j9 = j10;
                        }
                    }
                }
            }
            if (j9 > this.j) {
                long jP2 = p() + ((long) this.k);
                int iMin = this.f35224b > 0 ? Math.min(this.f35178l, i3 - ((int) (jP2 - j9))) : this.f35178l;
                long j11 = ((long) this.f35178l) + jP2;
                if (iMin > 0) {
                    j3 = 1;
                    Object[] objArr = this.f35176h;
                    kotlin.jvm.internal.h.d(objArr);
                    Continuation[] continuationArr4 = new Continuation[iMin];
                    long j12 = jP2;
                    while (true) {
                        if (jP2 >= j11) {
                            continuationArr2 = continuationArr4;
                            j2 = j9;
                            break;
                        }
                        continuationArr2 = continuationArr4;
                        Object obj = objArr[(objArr.length - 1) & ((int) jP2)];
                        if (obj != eVar) {
                            kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                            J0 j13 = (J0) obj;
                            int i11 = i10 + 1;
                            j2 = j9;
                            continuationArr2[i10] = j13.f35171d;
                            AbstractC2086k.e(objArr, jP2, eVar);
                            AbstractC2086k.e(objArr, j12, j13.c);
                            j12++;
                            if (i11 >= iMin) {
                                break;
                            }
                            i10 = i11;
                        } else {
                            j2 = j9;
                        }
                        jP2++;
                        continuationArr4 = continuationArr2;
                        j9 = j2;
                    }
                    jP2 = j12;
                    continuationArr = continuationArr2;
                } else {
                    j2 = j9;
                    j3 = 1;
                    continuationArr = continuationArr3;
                }
                int i12 = (int) (jP2 - jP);
                long j14 = this.f35224b == 0 ? jP2 : j2;
                long jMax = Math.max(this.f35177i, jP2 - ((long) Math.min(this.f35173e, i12)));
                if (i3 == 0 && jMax < j11) {
                    Object[] objArr2 = this.f35176h;
                    kotlin.jvm.internal.h.d(objArr2);
                    if (kotlin.jvm.internal.h.b(objArr2[((int) jMax) & (objArr2.length - 1)], eVar)) {
                        jP2 += j3;
                        jMax += j3;
                    }
                }
                u(jMax, j14, jP2, j11);
                k();
                return continuationArr.length == 0 ? continuationArr : o(continuationArr);
            }
        }
        return continuationArr3;
    }
}
