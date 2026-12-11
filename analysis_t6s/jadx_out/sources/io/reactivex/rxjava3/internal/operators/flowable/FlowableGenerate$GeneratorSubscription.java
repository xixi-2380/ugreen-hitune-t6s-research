package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableGenerate$GeneratorSubscription<T, S> extends AtomicLong implements Nb.f, Ae.d {
    private static final long serialVersionUID = 7565982551505011832L;
    volatile boolean cancelled;
    final Ob.g disposeState;
    final Ae.c downstream;
    final Ob.c generator;
    boolean hasNext;
    S state;
    boolean terminate;

    public FlowableGenerate$GeneratorSubscription(Ae.c cVar, Ob.c cVar2, Ob.g gVar, S s10) {
        this.downstream = cVar;
        this.generator = cVar2;
        this.disposeState = gVar;
        this.state = s10;
    }

    private void dispose(S s10) {
        try {
            this.disposeState.accept(s10);
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        }
    }

    @Override // Ae.d
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        if (com.ugreen.unisdk.h6magic.custom.ota.a.d(this, 1L) == 0) {
            S s10 = this.state;
            this.state = null;
            dispose(s10);
        }
    }

    @Override // Nb.f
    public void onComplete() {
        if (this.terminate) {
            return;
        }
        this.terminate = true;
        this.downstream.onComplete();
    }

    @Override // Nb.f
    public void onError(Throwable th) {
        if (this.terminate) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        if (th == null) {
            th = io.reactivex.rxjava3.internal.util.d.b("onError called with a null Throwable.");
        }
        this.terminate = true;
        this.downstream.onError(th);
    }

    @Override // Nb.f
    public void onNext(T t3) {
        if (this.terminate) {
            return;
        }
        if (this.hasNext) {
            onError(new IllegalStateException("onNext already called in this generate turn"));
        } else if (t3 == null) {
            onError(io.reactivex.rxjava3.internal.util.d.b("onNext called with a null value."));
        } else {
            this.hasNext = true;
            this.downstream.onNext(t3);
        }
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
    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j) && com.ugreen.unisdk.h6magic.custom.ota.a.d(this, j) == 0) {
            S s10 = this.state;
            Ob.c cVar = this.generator;
            do {
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        j = get();
                        if (j2 == j) {
                            break;
                        }
                    } else {
                        if (this.cancelled) {
                            this.state = null;
                            dispose(s10);
                            return;
                        }
                        this.hasNext = false;
                        try {
                            s10 = (S) cVar.apply(s10, this);
                            if (this.terminate) {
                                this.cancelled = true;
                                this.state = null;
                                dispose(s10);
                                return;
                            }
                            j2++;
                        } catch (Throwable th) {
                            com.facebook.imagepipeline.nativecode.b.j0(th);
                            this.cancelled = true;
                            this.state = null;
                            onError(th);
                            dispose(s10);
                            return;
                        }
                    }
                }
                this.state = s10;
                j = addAndGet(-j2);
            } while (j != 0);
        }
    }
}
