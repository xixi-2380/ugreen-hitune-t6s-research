package coil.intercept;

import android.content.Context;
import coil.e;
import coil.p039size.f;
import coil.request.j;
import coil.request.k;
import coil.request.l;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f14326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f14327b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f14328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f14329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f14330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f14331g;

    public d(j jVar, List list, int i3, j jVar2, f fVar, e eVar, boolean z10) {
        this.f14326a = jVar;
        this.f14327b = list;
        this.c = i3;
        this.f14328d = jVar2;
        this.f14329e = fVar;
        this.f14330f = eVar;
        this.f14331g = z10;
    }

    public final void a(j jVar, b bVar) {
        Context context = jVar.f14391a;
        j jVar2 = this.f14326a;
        if (context != jVar2.f14391a) {
            throw new IllegalStateException(("Interceptor '" + bVar + "' cannot modify the request's context.").toString());
        }
        if (jVar.f14392b == l.f14412b) {
            throw new IllegalStateException(("Interceptor '" + bVar + "' cannot set the request's data to null.").toString());
        }
        if (jVar.c != jVar2.c) {
            throw new IllegalStateException(("Interceptor '" + bVar + "' cannot modify the request's target.").toString());
        }
        if (jVar.f14410y != jVar2.f14410y) {
            throw new IllegalStateException(("Interceptor '" + bVar + "' cannot modify the request's lifecycle.").toString());
        }
        if (jVar.f14411z == jVar2.f14411z) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + bVar + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(j jVar, ContinuationImpl continuationImpl) throws Throwable {
        RealInterceptorChain$proceed$1 realInterceptorChain$proceed$1;
        b bVar;
        d dVar;
        if (continuationImpl instanceof RealInterceptorChain$proceed$1) {
            realInterceptorChain$proceed$1 = (RealInterceptorChain$proceed$1) continuationImpl;
            int i3 = realInterceptorChain$proceed$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                realInterceptorChain$proceed$1.label = i3 - Integer.MIN_VALUE;
            } else {
                realInterceptorChain$proceed$1 = new RealInterceptorChain$proceed$1(this, continuationImpl);
            }
        } else {
            realInterceptorChain$proceed$1 = new RealInterceptorChain$proceed$1(this, continuationImpl);
        }
        Object obj = realInterceptorChain$proceed$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = realInterceptorChain$proceed$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            List list = this.f14327b;
            int i11 = this.c;
            if (i11 > 0) {
                a(jVar, (b) list.get(i11 - 1));
            }
            b bVar2 = (b) list.get(i11);
            d dVar2 = new d(this.f14326a, this.f14327b, i11 + 1, jVar, this.f14329e, this.f14330f, this.f14331g);
            realInterceptorChain$proceed$1.L$0 = this;
            realInterceptorChain$proceed$1.L$1 = bVar2;
            realInterceptorChain$proceed$1.label = 1;
            Object objD = bVar2.d(dVar2, realInterceptorChain$proceed$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objD;
            bVar = bVar2;
            dVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (b) realInterceptorChain$proceed$1.L$1;
            dVar = (d) realInterceptorChain$proceed$1.L$0;
            kotlin.f.b(obj);
        }
        k kVar = (k) obj;
        dVar.a(kVar.b(), bVar);
        return kVar;
    }
}
