package com.ugreen.uikit.dialog;

import androidx.fragment.app.AbstractC0924k0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.uikit.dialog.BaseDialogFragment$showFlowWithPriority$2", f = "BaseDialogFragment.kt", l = {}, m = "invokeSuspend")
final class BaseDialogFragment$showFlowWithPriority$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ AbstractC0924k0 $fragmentManager;
    final /* synthetic */ C1718q $manager;
    final /* synthetic */ int $priorityOverride;
    final /* synthetic */ String $tag;
    int label;
    final /* synthetic */ BaseDialogFragment<p015b1.a, Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDialogFragment$showFlowWithPriority$2(C1718q c1718q, String str, int i3, BaseDialogFragment<p015b1.a, Object> baseDialogFragment, AbstractC0924k0 abstractC0924k0, Continuation<? super BaseDialogFragment$showFlowWithPriority$2> continuation) {
        super(2, continuation);
        this.$manager = c1718q;
        this.$tag = str;
        this.$priorityOverride = i3;
        this.this$0 = baseDialogFragment;
        this.$fragmentManager = abstractC0924k0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m invokeSuspend$lambda$1(BaseDialogFragment baseDialogFragment) {
        baseDialogFragment.dismiss();
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$3(Object obj) {
        AbstractC1726z abstractC1726z = obj instanceof AbstractC1726z ? (AbstractC1726z) obj : null;
        if (abstractC1726z != null) {
            return !((abstractC1726z instanceof C1725y) || (abstractC1726z instanceof C1724x));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$4(Object obj) {
        AbstractC1726z abstractC1726z = obj instanceof AbstractC1726z ? (AbstractC1726z) obj : null;
        return abstractC1726z != null && (abstractC1726z instanceof C1723w);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new BaseDialogFragment$showFlowWithPriority$2(this.$manager, this.$tag, this.$priorityOverride, this.this$0, this.$fragmentManager, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        C1718q c1718q = this.$manager;
        String str = this.$tag;
        int i3 = this.$priorityOverride;
        BaseDialogFragment<p015b1.a, Object> baseDialogFragment = this.this$0;
        int i10 = 0;
        int i11 = 1;
        C1716o c1716o = new C1716o(str, i3, new C1709h(i10, baseDialogFragment, this.$fragmentManager, str), new C1710i(baseDialogFragment, i10), new C1711j(i10), new C1711j(i11));
        c1718q.getClass();
        c1718q.d(new C1703b(i11, c1718q, c1716o));
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((BaseDialogFragment$showFlowWithPriority$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
