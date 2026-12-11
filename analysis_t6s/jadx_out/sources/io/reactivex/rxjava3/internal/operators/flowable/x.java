package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class x extends AbstractC1854a {
    public final /* synthetic */ int c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f32822d;

    public x(Nb.g gVar, Ob.h hVar) {
        super(gVar);
        this.f32822d = hVar;
    }

    @Override // Nb.g
    public final void c(Nb.i iVar) {
        switch (this.c) {
            case 0:
                final io.reactivex.rxjava3.subscribers.b bVar = new io.reactivex.rxjava3.subscribers.b(iVar);
                io.reactivex.rxjava3.internal.functions.c.a(8, "capacityHint");
                final io.reactivex.rxjava3.processors.g gVar = new io.reactivex.rxjava3.processors.g(new io.reactivex.rxjava3.processors.h(8, null));
                try {
                    Object objApply = ((Ob.h) this.f32822d).apply(gVar);
                    Objects.requireNonNull(objApply, "handler returned a null Publisher");
                    Ae.b bVar2 = (Ae.b) objApply;
                    final FlowableRepeatWhen$WhenReceiver flowableRepeatWhen$WhenReceiver = new FlowableRepeatWhen$WhenReceiver(this.f32800b);
                    FlowableRepeatWhen$WhenSourceSubscriber flowableRepeatWhen$WhenSourceSubscriber = new FlowableRepeatWhen$WhenSourceSubscriber<T, Throwable>(bVar, gVar, flowableRepeatWhen$WhenReceiver) { // from class: io.reactivex.rxjava3.internal.operators.flowable.FlowableRetryWhen$RetryWhenSubscriber
                        private static final long serialVersionUID = -2680129890138081029L;

                        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableRepeatWhen$WhenSourceSubscriber, Ae.c
                        public void onComplete() {
                            this.receiver.cancel();
                            this.downstream.onComplete();
                        }

                        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableRepeatWhen$WhenSourceSubscriber, Ae.c
                        public void onError(Throwable th) {
                            again(th);
                        }
                    };
                    flowableRepeatWhen$WhenReceiver.subscriber = flowableRepeatWhen$WhenSourceSubscriber;
                    iVar.onSubscribe(flowableRepeatWhen$WhenSourceSubscriber);
                    bVar2.subscribe(flowableRepeatWhen$WhenReceiver);
                    flowableRepeatWhen$WhenReceiver.onNext(0);
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    EmptySubscription.error(th, iVar);
                    return;
                }
                break;
            default:
                this.f32800b.b(new r(iVar, (p206q2.a) this.f32822d));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Nb.g gVar) {
        super(gVar);
        p206q2.a aVar = io.reactivex.rxjava3.internal.functions.c.f32735f;
        this.f32822d = aVar;
    }
}
