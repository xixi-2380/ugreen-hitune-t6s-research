package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$4$1", f = "ModalBottomSheet.android.kt", l = {282}, m = "invokeSuspend")
final class ModalBottomSheet_androidKt$ModalBottomSheet$4$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ M2 $sheetState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModalBottomSheet_androidKt$ModalBottomSheet$4$1(M2 m2, Continuation<? super ModalBottomSheet_androidKt$ModalBottomSheet$4$1> continuation) {
        super(2, continuation);
        this.$sheetState = m2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new ModalBottomSheet_androidKt$ModalBottomSheet$4$1(this.$sheetState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return mVar;
        }
        kotlin.f.b(obj);
        M2 m2 = this.$sheetState;
        this.label = 1;
        S0 s0D = m2.c.d();
        SheetValue sheetValue = SheetValue.PartiallyExpanded;
        if (!((D1) s0D).f9840a.containsKey(sheetValue)) {
            sheetValue = SheetValue.Expanded;
        }
        Object objA = M2.a(m2, sheetValue, this);
        if (objA != coroutineSingletons) {
            objA = mVar;
        }
        return objA == coroutineSingletons ? coroutineSingletons : mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((ModalBottomSheet_androidKt$ModalBottomSheet$4$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
