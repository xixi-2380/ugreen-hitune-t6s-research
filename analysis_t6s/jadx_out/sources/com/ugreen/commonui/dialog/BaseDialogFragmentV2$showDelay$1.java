package com.ugreen.commonui.dialog;

import androidx.fragment.app.AbstractC0924k0;
import com.google.android.exoplayer2.AbstractC1141j;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.commonui.dialog.BaseDialogFragmentV2$showDelay$1", f = "BaseDialogFragmentV2.kt", l = {212}, m = "invokeSuspend")
final class BaseDialogFragmentV2$showDelay$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $delay;
    final /* synthetic */ AbstractC0924k0 $manager;
    final /* synthetic */ String $tag;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BaseDialogFragmentV2<p015b1.a> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDialogFragmentV2$showDelay$1(long j, AbstractC0924k0 abstractC0924k0, BaseDialogFragmentV2<p015b1.a> baseDialogFragmentV2, String str, Continuation<? super BaseDialogFragmentV2$showDelay$1> continuation) {
        super(2, continuation);
        this.$delay = j;
        this.$manager = abstractC0924k0;
        this.this$0 = baseDialogFragmentV2;
        this.$tag = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        BaseDialogFragmentV2$showDelay$1 baseDialogFragmentV2$showDelay$1 = new BaseDialogFragmentV2$showDelay$1(this.$delay, this.$manager, this.this$0, this.$tag, continuation);
        baseDialogFragmentV2$showDelay$1.L$0 = obj;
        return baseDialogFragmentV2$showDelay$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM708constructorimpl;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            f.b(obj);
            B b10 = (B) this.L$0;
            long j = this.$delay;
            this.L$0 = b10;
            this.label = 1;
            if (D.m(j, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
        }
        boolean zR = this.$manager.R();
        m mVar = m.f33901a;
        if (zR || this.$manager.f13012K) {
            boolean z10 = l.f27667a;
            Log.e("BaseDialogFragmentV2", "showDelay skipped: stateSaved=" + this.$manager.R() + ", destroyed=" + this.$manager.f13012K);
            return mVar;
        }
        if (!this.this$0.isAdded() && this.$manager.E(this.$tag) == null) {
            try {
                this.this$0.show(this.$manager, this.$tag);
                objM708constructorimpl = Result.m708constructorimpl(mVar);
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(f.a(th));
            }
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl != null) {
                boolean z11 = l.f27667a;
                AbstractC1141j.z("showDelay show failed: ", thM711exceptionOrNullimpl.getMessage(), "BaseDialogFragmentV2");
            }
        }
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((BaseDialogFragmentV2$showDelay$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
