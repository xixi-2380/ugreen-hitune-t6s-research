package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.C0378f;
import androidx.compose.animation.core.C0380h;
import com.yalantis.ucrop.view.CropImageView;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)F"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2", f = "Scrollable.kt", l = {965}, m = "invokeSuspend")
final class DefaultFlingBehavior$performFling$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ float $initialVelocity;
    final /* synthetic */ Q $this_performFling;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ r this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultFlingBehavior$performFling$2(float f10, r rVar, Q q3, Continuation<? super DefaultFlingBehavior$performFling$2> continuation) {
        super(2, continuation);
        this.$initialVelocity = f10;
        this.this$0 = rVar;
        this.$this_performFling = q3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DefaultFlingBehavior$performFling$2(this.$initialVelocity, this.this$0, this.$this_performFling, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f10;
        final Ref$FloatRef ref$FloatRef;
        C0380h c0380h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            if (Math.abs(this.$initialVelocity) > 1.0f) {
                ref$FloatRef = new Ref$FloatRef();
                ref$FloatRef.element = this.$initialVelocity;
                final Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
                C0380h c0380hB = AbstractC0374b.b(28, CropImageView.DEFAULT_ASPECT_RATIO, this.$initialVelocity);
                try {
                    final r rVar = this.this$0;
                    androidx.compose.animation.core.r rVar2 = rVar.f8548a;
                    final Q q3 = this.$this_performFling;
                    Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(C0378f c0378f) {
                            float fFloatValue = ((Number) c0378f.f8236e.getValue()).floatValue() - ref$FloatRef2.element;
                            float fA = q3.a(fFloatValue);
                            ref$FloatRef2.element = ((Number) c0378f.f8236e.getValue()).floatValue();
                            ref$FloatRef.element = ((Number) ((androidx.compose.animation.core.a0) c0378f.f8233a).f8212b.invoke(c0378f.f8237f)).floatValue();
                            if (Math.abs(fFloatValue - fA) > 0.5f) {
                                c0378f.a();
                            }
                            rVar.getClass();
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((C0378f) obj2);
                            return kotlin.m.f33901a;
                        }
                    };
                    this.L$0 = ref$FloatRef;
                    this.L$1 = c0380hB;
                    this.label = 1;
                    if (AbstractC0374b.g(c0380hB, rVar2, false, function1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } catch (CancellationException unused) {
                    c0380h = c0380hB;
                    ref$FloatRef.element = ((Number) c0380h.b()).floatValue();
                }
                f10 = ref$FloatRef.element;
            } else {
                f10 = this.$initialVelocity;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0380h = (C0380h) this.L$1;
            ref$FloatRef = (Ref$FloatRef) this.L$0;
            try {
                kotlin.f.b(obj);
            } catch (CancellationException unused2) {
                ref$FloatRef.element = ((Number) c0380h.b()).floatValue();
            }
            f10 = ref$FloatRef.element;
        }
        return new Float(f10);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super Float> continuation) {
        return ((DefaultFlingBehavior$performFling$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
