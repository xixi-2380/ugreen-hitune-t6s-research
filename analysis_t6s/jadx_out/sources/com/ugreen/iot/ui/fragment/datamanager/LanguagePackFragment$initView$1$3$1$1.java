package com.ugreen.iot.ui.fragment.datamanager;

import com.alibaba.fastjson.asm.Opcodes;
import com.google.android.exoplayer2.AbstractC1141j;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.ugreen.iot.viewModel.V;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.datamanager.LanguagePackFragment$initView$1$3$1$1", f = "LanguagePackFragment.kt", l = {Opcodes.DUP}, m = "invokeSuspend")
final class LanguagePackFragment$initView$1$3$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SmartRefreshLayout $this_apply;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LanguagePackFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LanguagePackFragment$initView$1$3$1$1(LanguagePackFragment languagePackFragment, SmartRefreshLayout smartRefreshLayout, Continuation<? super LanguagePackFragment$initView$1$3$1$1> continuation) {
        super(2, continuation);
        this.this$0 = languagePackFragment;
        this.$this_apply = smartRefreshLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        LanguagePackFragment$initView$1$3$1$1 languagePackFragment$initView$1$3$1$1 = new LanguagePackFragment$initView$1$3$1$1(this.this$0, this.$this_apply, continuation);
        languagePackFragment$initView$1$3$1$1.L$0 = obj;
        return languagePackFragment$initView$1$3$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM708constructorimpl;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        kotlin.m mVar = kotlin.m.f33901a;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                LanguagePackFragment languagePackFragment = this.this$0;
                V vU = languagePackFragment.u();
                kotlin.jvm.internal.h.f(languagePackFragment.requireContext(), "requireContext(...)");
                this.label = 1;
                if (vU.m(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            objM708constructorimpl = Result.m708constructorimpl(mVar);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        SmartRefreshLayout smartRefreshLayout = this.$this_apply;
        if (Result.m715isSuccessimpl(objM708constructorimpl)) {
            smartRefreshLayout.k();
        }
        SmartRefreshLayout smartRefreshLayout2 = this.$this_apply;
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            boolean z10 = com.ugreen.common.l.f27667a;
            AbstractC1141j.z("refresh language packs fail: ", thM711exceptionOrNullimpl.getMessage(), "LanguagePacksFragment");
            smartRefreshLayout2.l(0, false, null);
        }
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((LanguagePackFragment$initView$1$3$1$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
