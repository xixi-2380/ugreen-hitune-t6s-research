package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.ClickableKt$handlePressInteraction$2$delayJob$1", f = "Clickable.kt", l = {301, 304}, m = "invokeSuspend")
public final class ClickableKt$handlePressInteraction$2$delayJob$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ p051dc.a $delayPressInteraction;
    final /* synthetic */ C0413a $interactionData;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ long $pressPoint;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickableKt$handlePressInteraction$2$delayJob$1(p051dc.a aVar, long j, androidx.compose.foundation.interaction.m mVar, C0413a c0413a, Continuation<? super ClickableKt$handlePressInteraction$2$delayJob$1> continuation) {
        super(2, continuation);
        this.$delayPressInteraction = aVar;
        this.$pressPoint = j;
        this.$interactionSource = mVar;
        this.$interactionData = c0413a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new ClickableKt$handlePressInteraction$2$delayJob$1(this.$delayPressInteraction, this.$pressPoint, this.$interactionSource, this.$interactionData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        androidx.compose.foundation.interaction.p pVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            if (((Boolean) this.$delayPressInteraction.invoke()).booleanValue()) {
                long j = AbstractC0530u.f9716a;
                this.label = 1;
                if (kotlinx.coroutines.D.m(j, this) != coroutineSingletons) {
                }
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            kotlin.f.b(obj);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pVar = (androidx.compose.foundation.interaction.p) this.L$0;
            kotlin.f.b(obj);
        }
        this.$interactionData.f8391b = pVar;
        return kotlin.m.f33901a;
        androidx.compose.foundation.interaction.p pVar2 = new androidx.compose.foundation.interaction.p(this.$pressPoint);
        androidx.compose.foundation.interaction.m mVar = this.$interactionSource;
        this.L$0 = pVar2;
        this.label = 2;
        if (((androidx.compose.foundation.interaction.n) mVar).b(pVar2, this) != coroutineSingletons) {
            pVar = pVar2;
            this.$interactionData.f8391b = pVar;
            return kotlin.m.f33901a;
        }
        return coroutineSingletons;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((ClickableKt$handlePressInteraction$2$delayJob$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
