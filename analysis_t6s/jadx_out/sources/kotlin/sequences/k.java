package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends l implements Iterator, Continuation, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f34991b;
    public Iterator c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Continuation f34992d;

    @Override // kotlin.sequences.l
    public final CoroutineSingletons a(Object obj, Continuation frame) {
        this.f34991b = obj;
        this.f34990a = 3;
        this.f34992d = frame;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.jvm.internal.h.g(frame, "frame");
        return coroutineSingletons;
    }

    @Override // kotlin.sequences.l
    public final Object b(Iterator it, RestrictedSuspendLambda restrictedSuspendLambda) {
        if (!it.hasNext()) {
            return kotlin.m.f33901a;
        }
        this.c = it;
        this.f34990a = 2;
        this.f34992d = restrictedSuspendLambda;
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    public final RuntimeException d() {
        int i3 = this.f34990a;
        if (i3 == 4) {
            return new NoSuchElementException();
        }
        if (i3 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f34990a);
    }

    @Override // kotlin.coroutines.Continuation
    public final kotlin.coroutines.h getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i3 = this.f34990a;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2 || i3 == 3) {
                        return true;
                    }
                    if (i3 == 4) {
                        return false;
                    }
                    throw d();
                }
                Iterator it = this.c;
                kotlin.jvm.internal.h.d(it);
                if (it.hasNext()) {
                    this.f34990a = 2;
                    return true;
                }
                this.c = null;
            }
            this.f34990a = 5;
            Continuation continuation = this.f34992d;
            kotlin.jvm.internal.h.d(continuation);
            this.f34992d = null;
            continuation.resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i3 = this.f34990a;
        if (i3 == 0 || i3 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i3 == 2) {
            this.f34990a = 1;
            Iterator it = this.c;
            kotlin.jvm.internal.h.d(it);
            return it.next();
        }
        if (i3 != 3) {
            throw d();
        }
        this.f34990a = 0;
        Object obj = this.f34991b;
        this.f34991b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        kotlin.f.b(obj);
        this.f34990a = 4;
    }
}
