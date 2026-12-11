package com.ugreen.uikit.dialog;

import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.uikit.dialog.BaseDialogFragment$showDelay$1", f = "BaseDialogFragment.kt", l = {300}, m = "invokeSuspend")
final class BaseDialogFragment$showDelay$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $delay;
    final /* synthetic */ AbstractC0924k0 $manager;
    final /* synthetic */ String $tag;
    int label;
    final /* synthetic */ BaseDialogFragment<p015b1.a, Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDialogFragment$showDelay$1(long j, AbstractC0924k0 abstractC0924k0, BaseDialogFragment<p015b1.a, Object> baseDialogFragment, String str, Continuation<? super BaseDialogFragment$showDelay$1> continuation) {
        super(2, continuation);
        this.$delay = j;
        this.$manager = abstractC0924k0;
        this.this$0 = baseDialogFragment;
        this.$tag = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new BaseDialogFragment$showDelay$1(this.$delay, this.$manager, this.this$0, this.$tag, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            long j = this.$delay;
            this.label = 1;
            if (kotlinx.coroutines.D.m(j, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        AbstractC0924k0 abstractC0924k0 = this.$manager;
        abstractC0924k0.getClass();
        C0903a c0903a = new C0903a(abstractC0924k0);
        c0903a.d(0, this.this$0, this.$tag, 1);
        c0903a.j(true, true);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((BaseDialogFragment$showDelay$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
