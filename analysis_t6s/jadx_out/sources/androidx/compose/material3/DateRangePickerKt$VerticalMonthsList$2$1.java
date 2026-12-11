package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$2$1", f = "DateRangePicker.kt", l = {874}, m = "invokeSuspend")
final class DateRangePickerKt$VerticalMonthsList$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ M $calendarModel;
    final /* synthetic */ androidx.compose.foundation.lazy.r $lazyListState;
    final /* synthetic */ Function1 $onDisplayedMonthChange;
    final /* synthetic */ p119ic.i $yearRange;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateRangePickerKt$VerticalMonthsList$2$1(androidx.compose.foundation.lazy.r rVar, Function1 function1, M m2, p119ic.i iVar, Continuation<? super DateRangePickerKt$VerticalMonthsList$2$1> continuation) {
        super(2, continuation);
        this.$lazyListState = rVar;
        this.$onDisplayedMonthChange = function1;
        this.$calendarModel = m2;
        this.$yearRange = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DateRangePickerKt$VerticalMonthsList$2$1(this.$lazyListState, this.$onDisplayedMonthChange, this.$calendarModel, this.$yearRange, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i3 == 0) {
            kotlin.f.b(obj);
            androidx.compose.foundation.lazy.r rVar = this.$lazyListState;
            Function1 function1 = this.$onDisplayedMonthChange;
            M m2 = this.$calendarModel;
            p119ic.i iVar = this.$yearRange;
            this.label = 1;
            float f10 = F0.f9860a;
            Object objC = C0663c.S(new DatePickerKt$updateDisplayedMonth$2(rVar)).c(new E0(rVar, function1, m2, iVar), this);
            if (objC != coroutineSingletons) {
                objC = mVar;
            }
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((DateRangePickerKt$VerticalMonthsList$2$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
