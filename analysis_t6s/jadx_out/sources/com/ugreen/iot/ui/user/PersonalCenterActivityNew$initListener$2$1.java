package com.ugreen.iot.ui.user;

import androidx.fragment.app.AbstractC0924k0;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.user.PersonalCenterActivityNew$initListener$2$1", f = "PersonalCenterActivityNew.kt", l = {}, m = "invokeSuspend")
final class PersonalCenterActivityNew$initListener$2$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ PersonalCenterActivityNew this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersonalCenterActivityNew$initListener$2$1(PersonalCenterActivityNew personalCenterActivityNew, Continuation<? super PersonalCenterActivityNew$initListener$2$1> continuation) {
        super(2, continuation);
        this.this$0 = personalCenterActivityNew;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new PersonalCenterActivityNew$initListener$2$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        com.ugreen.uikit.dialog.P pA = com.ugreen.uikit.dialog.e0.a(this.this$0.getString(R.string.submit_failure_title), 0, false, 0, 0, this.this$0.getString(R.string.submit_content_is_illegal), 0, this.this$0.getString(R.string.got_it), 0, null, null, 4185534);
        AbstractC0924k0 supportFragmentManager = this.this$0.getSupportFragmentManager();
        kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
        com.ugreen.uikit.dialog.P.H(pA, supportFragmentManager, null, null, null, 30);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((PersonalCenterActivityNew$initListener$2$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
