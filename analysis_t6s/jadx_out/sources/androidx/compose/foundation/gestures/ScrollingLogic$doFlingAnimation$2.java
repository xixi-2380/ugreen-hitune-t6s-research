package androidx.compose.foundation.gestures;

import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/Q;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/foundation/gestures/Q;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2", f = "Scrollable.kt", l = {844}, m = "invokeSuspend")
final class ScrollingLogic$doFlingAnimation$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $available;
    final /* synthetic */ Ref$LongRef $result;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ b0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollingLogic$doFlingAnimation$2(b0 b0Var, Ref$LongRef ref$LongRef, long j, Continuation<? super ScrollingLogic$doFlingAnimation$2> continuation) {
        super(2, continuation);
        this.this$0 = b0Var;
        this.$result = ref$LongRef;
        this.$available = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ScrollingLogic$doFlingAnimation$2 scrollingLogic$doFlingAnimation$2 = new ScrollingLogic$doFlingAnimation$2(this.this$0, this.$result, this.$available, continuation);
        scrollingLogic$doFlingAnimation$2.L$0 = obj;
        return scrollingLogic$doFlingAnimation$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Q q3, Continuation<? super kotlin.m> continuation) {
        return ((ScrollingLogic$doFlingAnimation$2) create(q3, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        b0 b0Var;
        Ref$LongRef ref$LongRef;
        b0 b0Var2;
        long j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            final Q q3 = (Q) this.L$0;
            final b0 b0Var3 = this.this$0;
            Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2$outerScopeScroll$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* synthetic */ Object invoke(Object obj2) {
                    return new F.c(m88invokeMKHz9U(((F.c) obj2).f1553a));
                }

                /* JADX INFO: renamed from: invoke-MK-Hz9U, reason: not valid java name */
                public final long m88invokeMKHz9U(long j2) {
                    b0 b0Var4 = b0Var3;
                    Q q6 = q3;
                    if (b0Var4.f8504d) {
                        j2 = F.c.h(-1.0f, j2);
                    }
                    long jA = b0Var4.a(q6, j2, 2);
                    return b0Var4.f8504d ? F.c.h(-1.0f, jA) : jA;
                }
            };
            b0Var = this.this$0;
            a0 a0Var = new a0(b0Var, function1);
            ref$LongRef = this.$result;
            long j2 = this.$available;
            J j3 = b0Var.f8505e;
            long j9 = ref$LongRef.element;
            float fB = b0Var.f8503b == Orientation.Horizontal ? T.o.b(j2) : T.o.c(j2);
            if (b0Var.f8504d) {
                fB *= -1;
            }
            this.L$0 = b0Var;
            this.L$1 = b0Var;
            this.L$2 = ref$LongRef;
            this.J$0 = j9;
            this.label = 1;
            obj = j3.a(a0Var, fB, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            b0Var2 = b0Var;
            j = j9;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.J$0;
            ref$LongRef = (Ref$LongRef) this.L$2;
            b0Var = (b0) this.L$1;
            b0Var2 = (b0) this.L$0;
            kotlin.f.b(obj);
        }
        float fFloatValue = ((Number) obj).floatValue();
        if (b0Var2.f8504d) {
            fFloatValue *= -1;
        }
        ref$LongRef.element = b0Var.f8503b == Orientation.Horizontal ? T.o.a(j, 2, fFloatValue, CropImageView.DEFAULT_ASPECT_RATIO) : T.o.a(j, 1, CropImageView.DEFAULT_ASPECT_RATIO, fFloatValue);
        return kotlin.m.f33901a;
    }
}
