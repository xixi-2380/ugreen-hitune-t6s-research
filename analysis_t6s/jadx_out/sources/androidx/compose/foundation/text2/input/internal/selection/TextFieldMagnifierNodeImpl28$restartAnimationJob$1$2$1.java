package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.animation.core.C0373a;
import androidx.compose.animation.core.O;
import androidx.compose.foundation.text.selection.z;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1$2$1", f = "AndroidTextFieldMagnifier.android.kt", l = {OptionNumberRegistry.RESERVED_4}, m = "invokeSuspend")
final class TextFieldMagnifierNodeImpl28$restartAnimationJob$1$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $targetValue;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldMagnifierNodeImpl28$restartAnimationJob$1$2$1(h hVar, long j, Continuation<? super TextFieldMagnifierNodeImpl28$restartAnimationJob$1$2$1> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$targetValue = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new TextFieldMagnifierNodeImpl28$restartAnimationJob$1$2$1(this.this$0, this.$targetValue, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            C0373a c0373a = this.this$0.f9655u;
            F.c cVar = new F.c(this.$targetValue);
            O o3 = z.f9491d;
            this.label = 1;
            if (C0373a.b(c0373a, cVar, o3, null, null, this, 12) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((TextFieldMagnifierNodeImpl28$restartAnimationJob$1$2$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
