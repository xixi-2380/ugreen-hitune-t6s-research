package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableBuffer$PublisherBufferSkipSubscriber<T, C extends Collection<? super T>> extends AtomicInteger implements Nb.i, Ae.d {
    private static final long serialVersionUID = -5616169793639412593L;
    C buffer;
    final Ob.j bufferSupplier;
    boolean done;
    final Ae.c downstream;
    int index;
    final int size;
    final int skip;
    Ae.d upstream;

    public FlowableBuffer$PublisherBufferSkipSubscriber(Ae.c cVar, int i3, int i10, Ob.j jVar) {
        this.downstream = cVar;
        this.size = i3;
        this.skip = i10;
        this.bufferSupplier = jVar;
    }

    @Override // Ae.d
    public void cancel() {
        this.upstream.cancel();
    }

    @Override // Ae.c
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        C c = this.buffer;
        this.buffer = null;
        if (c != null) {
            this.downstream.onNext(c);
        }
        this.downstream.onComplete();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (this.done) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        this.done = true;
        this.buffer = null;
        this.downstream.onError(th);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // Ae.c
    public void onNext(T t3) {
        if (this.done) {
            return;
        }
        C c = this.buffer;
        int i3 = this.index;
        int i10 = i3 + 1;
        if (i3 == 0) {
            try {
                Object obj = this.bufferSupplier.get();
                Objects.requireNonNull(obj, "The bufferSupplier returned a null buffer");
                c = (C) obj;
                this.buffer = c;
            } catch (Throwable th) {
                com.facebook.imagepipeline.nativecode.b.j0(th);
                cancel();
                onError(th);
                return;
            }
        }
        if (c != null) {
            c.add(t3);
            if (c.size() == this.size) {
                this.buffer = null;
                this.downstream.onNext(c);
            }
        }
        if (i10 == this.skip) {
            i10 = 0;
        }
        this.index = i10;
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            if (get() != 0 || !compareAndSet(0, 1)) {
                this.upstream.request(com.ugreen.unisdk.h6magic.custom.ota.a.T(this.skip, j));
                return;
            }
            this.upstream.request(com.ugreen.unisdk.h6magic.custom.ota.a.f(com.ugreen.unisdk.h6magic.custom.ota.a.T(j, this.size), com.ugreen.unisdk.h6magic.custom.ota.a.T(this.skip - this.size, j - 1)));
        }
    }
}
