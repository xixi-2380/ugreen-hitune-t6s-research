package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.AbstractC2054a;
import kotlinx.coroutines.JobCancellationException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g extends AbstractC2054a implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f35113d;

    public g(kotlin.coroutines.h hVar, c cVar) {
        super(hVar, true);
        this.f35113d = cVar;
    }

    @Override // kotlinx.coroutines.p0
    public final void E(CancellationException cancellationException) {
        this.f35113d.m(cancellationException, true);
        D(cancellationException);
    }

    @Override // kotlinx.coroutines.p0, kotlinx.coroutines.InterfaceC2117g0, kotlinx.coroutines.channels.r
    public final void a(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(H(), null, this);
        }
        E(cancellationException);
    }

    @Override // kotlinx.coroutines.channels.r
    public final Object b(ContinuationImpl continuationImpl) {
        c cVar = this.f35113d;
        cVar.getClass();
        Object objK = c.K(cVar, continuationImpl);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objK;
    }

    @Override // kotlinx.coroutines.channels.s
    public final void f(Function1 function1) {
        this.f35113d.f(function1);
    }

    @Override // kotlinx.coroutines.channels.s
    public final Object g(Object obj) {
        return this.f35113d.g(obj);
    }

    @Override // kotlinx.coroutines.channels.r
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i i() {
        return this.f35113d.i();
    }

    @Override // kotlinx.coroutines.channels.r
    public final b iterator() {
        c cVar = this.f35113d;
        cVar.getClass();
        return new b(cVar);
    }

    @Override // kotlinx.coroutines.channels.r
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i j() {
        return this.f35113d.j();
    }

    @Override // kotlinx.coroutines.channels.r
    public final Object k() {
        return this.f35113d.k();
    }

    @Override // kotlinx.coroutines.channels.r
    public final Object o(Continuation continuation) {
        return this.f35113d.o(continuation);
    }

    @Override // kotlinx.coroutines.p0, kotlinx.coroutines.channels.s
    public final boolean q(Throwable th) {
        return this.f35113d.m(th, false);
    }

    @Override // kotlinx.coroutines.channels.s
    public final Object s(Object obj, Continuation continuation) {
        return this.f35113d.s(obj, continuation);
    }

    @Override // kotlinx.coroutines.channels.s
    public final boolean t() {
        return this.f35113d.t();
    }
}
