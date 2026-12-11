package io.mimi.sdk.testflow.shared.volume;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.reflect.y;
import kotlinx.coroutines.channels.l;
import kotlinx.coroutines.channels.p;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/channels/p;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/channels/p;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.testflow.shared.volume.HeadphoneVolumeChangeRepository$volumeChange$1", f = "HeadphoneVolumeChangeRepository.kt", l = {32}, m = "invokeSuspend")
final class HeadphoneVolumeChangeRepository$volumeChange$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeadphoneVolumeChangeRepository$volumeChange$1(c cVar, Continuation<? super HeadphoneVolumeChangeRepository$volumeChange$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        HeadphoneVolumeChangeRepository$volumeChange$1 headphoneVolumeChangeRepository$volumeChange$1 = new HeadphoneVolumeChangeRepository$volumeChange$1(this.this$0, continuation);
        headphoneVolumeChangeRepository$volumeChange$1.L$0 = obj;
        return headphoneVolumeChangeRepository$volumeChange$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            f.b(obj);
            final p pVar = (p) this.L$0;
            final p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.volume.HeadphoneVolumeChangeRepository$volumeChange$1$listener$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m647invoke();
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m647invoke() {
                    pVar.g(m.f33901a);
                }
            };
            c cVar = this.this$0;
            y[] yVarArr = c.c;
            cVar.getClass();
            e eVar = Qa.b.f4319b;
            e.t(e.y(cVar, c.c[0]).f4320a, 3, "Setting (" + pVar + "@HeadphoneVolumeChangeRepository) setHearingTestPausedListener to " + aVar.hashCode(), null);
            Wa.b bVar = this.this$0.f32229a;
            bVar.getClass();
            bVar.f5575a = aVar;
            final c cVar2 = this.this$0;
            p051dc.a aVar2 = new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.volume.HeadphoneVolumeChangeRepository$volumeChange$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m646invoke();
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m646invoke() {
                    c cVar3 = cVar2;
                    y[] yVarArr2 = c.c;
                    cVar3.getClass();
                    e eVar2 = Qa.b.f4319b;
                    e.t(e.y(cVar3, c.c[0]).f4320a, 3, "(" + pVar + "@HeadphoneVolumeChangeRepository) GetHeadphoneVolumeInterruptionFlowUseCaseImpl invoke: closing: " + aVar + '.', null);
                    Wa.b bVar2 = cVar2.f32229a;
                    p051dc.a listener = aVar;
                    bVar2.getClass();
                    h.g(listener, "listener");
                    if (h.b(bVar2.f5575a, listener)) {
                        bVar2.f5575a = null;
                    }
                }
            };
            this.label = 1;
            if (l.d(pVar, aVar2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(p pVar, Continuation<? super m> continuation) {
        return ((HeadphoneVolumeChangeRepository$volumeChange$1) create(pVar, continuation)).invokeSuspend(m.f33901a);
    }
}
