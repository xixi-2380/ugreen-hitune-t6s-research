package androidx.compose.ui.text.font;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R.b f12250a = new R.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final R.c f12251b;
    public final com.facebook.imagepipeline.cache.m c;

    public f() {
        R.c cVar = new R.c();
        cVar.f4374a = R.a.f4366a;
        cVar.f4375b = R.a.f4367b;
        cVar.c = 0;
        this.f12251b = cVar;
        this.c = new com.facebook.imagepipeline.cache.m(10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(u uVar, boolean z10, Function1 function1, ContinuationImpl continuationImpl) {
        AsyncTypefaceCache$runCached$1 asyncTypefaceCache$runCached$1;
        Object obj;
        if (continuationImpl instanceof AsyncTypefaceCache$runCached$1) {
            asyncTypefaceCache$runCached$1 = (AsyncTypefaceCache$runCached$1) continuationImpl;
            int i3 = asyncTypefaceCache$runCached$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                asyncTypefaceCache$runCached$1.label = i3 - Integer.MIN_VALUE;
            } else {
                asyncTypefaceCache$runCached$1 = new AsyncTypefaceCache$runCached$1(this, continuationImpl);
            }
        } else {
            asyncTypefaceCache$runCached$1 = new AsyncTypefaceCache$runCached$1(this, continuationImpl);
        }
        Object obj2 = asyncTypefaceCache$runCached$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = asyncTypefaceCache$runCached$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            uVar.getClass();
            e eVar = new e();
            synchronized (this.c) {
                C0853d c0853d = (C0853d) this.f12250a.a(eVar);
                if (c0853d == null) {
                    this.f12251b.getClass();
                    eVar.hashCode();
                    throw null;
                }
                obj = c0853d.f12249a;
            }
            return obj;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean z11 = asyncTypefaceCache$runCached$1.Z$0;
        e eVar2 = (e) asyncTypefaceCache$runCached$1.L$1;
        f fVar = (f) asyncTypefaceCache$runCached$1.L$0;
        kotlin.f.b(obj2);
        synchronized (fVar.c) {
            try {
                if (obj2 == null) {
                    fVar.f12251b.c(eVar2, new C0853d(null));
                } else if (z11) {
                    fVar.f12251b.c(eVar2, new C0853d(obj2));
                } else {
                    fVar.f12250a.b(eVar2, new C0853d(obj2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj2;
    }
}
