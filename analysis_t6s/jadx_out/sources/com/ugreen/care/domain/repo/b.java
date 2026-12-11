package com.ugreen.care.domain.repo;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.m;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f27491b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f27490a = new AtomicBoolean(false);
    public final U0 c = AbstractC2086k.c(Boolean.FALSE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f27492d = new AtomicBoolean(false);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object j(b bVar, boolean z10, ContinuationImpl continuationImpl) {
        BaseRefreshingRepository$refresh$1 baseRefreshingRepository$refresh$1;
        if (continuationImpl instanceof BaseRefreshingRepository$refresh$1) {
            baseRefreshingRepository$refresh$1 = (BaseRefreshingRepository$refresh$1) continuationImpl;
            int i3 = baseRefreshingRepository$refresh$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                baseRefreshingRepository$refresh$1.label = i3 - Integer.MIN_VALUE;
            } else {
                baseRefreshingRepository$refresh$1 = new BaseRefreshingRepository$refresh$1(bVar, continuationImpl);
            }
        } else {
            baseRefreshingRepository$refresh$1 = new BaseRefreshingRepository$refresh$1(bVar, continuationImpl);
        }
        Object objN = baseRefreshingRepository$refresh$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = baseRefreshingRepository$refresh$1.label;
        m mVar = m.f33901a;
        try {
            if (i10 == 0) {
                kotlin.f.b(objN);
                if (z10 && kotlin.jvm.internal.h.b(bVar.f27491b, Boolean.TRUE) && !bVar.f27492d.getAndSet(false)) {
                    return Result.m708constructorimpl(mVar);
                }
                bVar.f27491b = Boolean.FALSE;
                if (!bVar.f27490a.compareAndSet(false, true)) {
                    return Result.m708constructorimpl(kotlin.f.a(new IllegalStateException("Already refreshing")));
                }
                U0 u3 = bVar.c;
                Boolean bool = Boolean.TRUE;
                u3.getClass();
                u3.l(null, bool);
                Zc.d dVar = L.f35055b;
                BaseRefreshingRepository$refresh$2 baseRefreshingRepository$refresh$2 = new BaseRefreshingRepository$refresh$2(bVar, null);
                baseRefreshingRepository$refresh$1.L$0 = bVar;
                baseRefreshingRepository$refresh$1.label = 1;
                objN = D.N(dVar, baseRefreshingRepository$refresh$2, baseRefreshingRepository$refresh$1);
                if (objN == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar = (b) baseRefreshingRepository$refresh$1.L$0;
                kotlin.f.b(objN);
            }
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(((Result) objN).getValue());
            if (thM711exceptionOrNullimpl != null) {
                throw thM711exceptionOrNullimpl;
            }
            Boolean bool2 = Boolean.FALSE;
            if (bool2.equals(bVar.f27491b)) {
                bVar.f27491b = Boolean.TRUE;
            }
            Object objM708constructorimpl = Result.m708constructorimpl(mVar);
            bVar.f27490a.set(false);
            U0 u5 = bVar.c;
            u5.getClass();
            u5.l(null, bool2);
            return objM708constructorimpl;
        } catch (Exception e10) {
            return Result.m708constructorimpl(kotlin.f.a(e10));
        } finally {
            bVar.f27490a.set(false);
            U0 u9 = bVar.c;
            Boolean bool3 = Boolean.FALSE;
            u9.getClass();
            u9.l(null, bool3);
        }
    }

    @Override // com.ugreen.care.domain.repo.f
    public final U0 b() {
        return this.c;
    }

    @Override // com.ugreen.care.domain.repo.f
    public final Object c(boolean z10, Continuation continuation) {
        return c.a(this, z10, (ContinuationImpl) continuation);
    }

    @Override // com.ugreen.care.domain.repo.f
    public final Object g(boolean z10, ContinuationImpl continuationImpl) {
        return j(this, z10, continuationImpl);
    }

    public abstract Object i(ContinuationImpl continuationImpl);
}
