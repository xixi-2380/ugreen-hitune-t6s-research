package kotlin.coroutines.jvm.internal;

import com.quick.qt.analytics.pro.j;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.c;
import kotlin.coroutines.d;
import kotlin.coroutines.f;
import kotlin.coroutines.h;
import kotlinx.coroutines.AbstractC2133w;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.internal.a;
import kotlinx.coroutines.internal.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b!\u0018\u00002\u00020\u0001B#\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0015\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR \u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lkotlin/coroutines/jvm/internal/ContinuationImpl;", "Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;", "Lkotlin/coroutines/Continuation;", "", "completion", "Lkotlin/coroutines/h;", "_context", "<init>", "(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/h;)V", "(Lkotlin/coroutines/Continuation;)V", "intercepted", "()Lkotlin/coroutines/Continuation;", "Lkotlin/m;", "releaseIntercepted", "()V", "Lkotlin/coroutines/h;", "Lkotlin/coroutines/Continuation;", "getContext", "()Lkotlin/coroutines/h;", j.al, "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ContinuationImpl extends BaseContinuationImpl {
    private final h _context;
    private transient Continuation<Object> intercepted;

    public ContinuationImpl(Continuation<Object> continuation, h hVar) {
        super(continuation);
        this._context = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, kotlin.coroutines.Continuation
    public h getContext() {
        h hVar = this._context;
        kotlin.jvm.internal.h.d(hVar);
        return hVar;
    }

    public final Continuation<Object> intercepted() {
        Continuation<Object> continuation = this.intercepted;
        if (continuation != null) {
            return continuation;
        }
        d dVar = (d) getContext().get(c.f33864a);
        Continuation<Object> gVar = dVar != null ? new g((AbstractC2133w) dVar, this) : this;
        this.intercepted = gVar;
        return gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public void releaseIntercepted() {
        Continuation<Object> continuation = this.intercepted;
        if (continuation != null && continuation != this) {
            f fVar = getContext().get(c.f33864a);
            kotlin.jvm.internal.h.d(fVar);
            g gVar = (g) continuation;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g.f35282h;
            while (atomicReferenceFieldUpdater.get(gVar) == a.f35274d) {
            }
            Object obj = atomicReferenceFieldUpdater.get(gVar);
            C2122k c2122k = obj instanceof C2122k ? (C2122k) obj : null;
            if (c2122k != null) {
                c2122k.m();
            }
        }
        this.intercepted = Wb.a.f5576a;
    }

    public ContinuationImpl(Continuation<Object> continuation) {
        this(continuation, continuation != null ? continuation.getContext() : null);
    }
}
