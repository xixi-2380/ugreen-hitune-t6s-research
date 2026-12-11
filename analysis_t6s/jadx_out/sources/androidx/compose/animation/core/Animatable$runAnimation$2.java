package androidx.compose.animation.core;

import androidx.compose.runtime.C0682i0;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Landroidx/compose/animation/core/m;", "V", "Landroidx/compose/animation/core/e;", "<anonymous>", "()Landroidx/compose/animation/core/e;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.animation.core.Animatable$runAnimation$2", f = "Animatable.kt", l = {312}, m = "invokeSuspend")
final class Animatable$runAnimation$2 extends SuspendLambda implements Function1 {
    final /* synthetic */ InterfaceC0376d $animation;
    final /* synthetic */ Function1 $block;
    final /* synthetic */ Object $initialVelocity;
    final /* synthetic */ long $startTime;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ C0373a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Animatable$runAnimation$2(C0373a c0373a, Object obj, InterfaceC0376d interfaceC0376d, long j, Function1 function1, Continuation<? super Animatable$runAnimation$2> continuation) {
        super(1, continuation);
        this.this$0 = c0373a;
        this.$initialVelocity = obj;
        this.$animation = interfaceC0376d;
        this.$startTime = j;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new Animatable$runAnimation$2(this.this$0, this.$initialVelocity, this.$animation, this.$startTime, this.$block, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C0380h c0380h;
        Ref$BooleanRef ref$BooleanRef;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                C0373a c0373a = this.this$0;
                c0373a.c.c = (AbstractC0385m) ((a0) c0373a.f8201a).f8211a.invoke(this.$initialVelocity);
                this.this$0.f8204e.setValue(this.$animation.g());
                this.this$0.f8203d.setValue(Boolean.TRUE);
                C0380h c0380h2 = this.this$0.c;
                final C0380h c0380h3 = new C0380h(c0380h2.f8245a, c0380h2.f8246b.getValue(), AbstractC0374b.m(c0380h2.c), c0380h2.f8247d, Long.MIN_VALUE, c0380h2.f8249f);
                final Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                InterfaceC0376d interfaceC0376d = this.$animation;
                long j = this.$startTime;
                final C0373a c0373a2 = this.this$0;
                final Function1 function1 = this.$block;
                Function1 function2 = new Function1() { // from class: androidx.compose.animation.core.Animatable$runAnimation$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((C0378f) obj2);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(C0378f c0378f) {
                        AbstractC0374b.y(c0378f, c0373a2.c);
                        C0373a c0373a3 = c0373a2;
                        C0682i0 c0682i0 = c0378f.f8236e;
                        Object objC = c0373a3.c(c0682i0.getValue());
                        if (kotlin.jvm.internal.h.b(objC, c0682i0.getValue())) {
                            Function1 function3 = function1;
                            if (function3 != null) {
                                function3.invoke(c0373a2);
                                return;
                            }
                            return;
                        }
                        c0373a2.c.f8246b.setValue(objC);
                        c0380h3.f8246b.setValue(objC);
                        Function1 function4 = function1;
                        if (function4 != null) {
                            function4.invoke(c0373a2);
                        }
                        c0378f.a();
                        ref$BooleanRef2.element = true;
                    }
                };
                this.L$0 = c0380h3;
                this.L$1 = ref$BooleanRef2;
                this.label = 1;
                if (AbstractC0374b.d(c0380h3, interfaceC0376d, j, function2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                c0380h = c0380h3;
                ref$BooleanRef = ref$BooleanRef2;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ref$BooleanRef = (Ref$BooleanRef) this.L$1;
                c0380h = (C0380h) this.L$0;
                kotlin.f.b(obj);
            }
            AnimationEndReason animationEndReason = ref$BooleanRef.element ? AnimationEndReason.BoundReached : AnimationEndReason.Finished;
            C0373a.a(this.this$0);
            return new C0377e(c0380h, animationEndReason);
        } catch (CancellationException e10) {
            C0373a.a(this.this$0);
            throw e10;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super C0377e> continuation) {
        return ((Animatable$runAnimation$2) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
