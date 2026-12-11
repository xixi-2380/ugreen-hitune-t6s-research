package com.ugreen.iot.ui.fragment.datamanager;

import android.content.Context;
import com.tencent.mars.xlog.Log;
import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.V;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.flow.T0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.datamanager.LanguagePackFragment$showDeleteDialog$1$1$1$1", f = "LanguagePackFragment.kt", l = {232}, m = "invokeSuspend")
public final class LanguagePackFragment$showDeleteDialog$1$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<p048d9.a> $items;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LanguagePackFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LanguagePackFragment$showDeleteDialog$1$1$1$1(LanguagePackFragment languagePackFragment, List<p048d9.a> list, Continuation<? super LanguagePackFragment$showDeleteDialog$1$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = languagePackFragment;
        this.$items = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        LanguagePackFragment$showDeleteDialog$1$1$1$1 languagePackFragment$showDeleteDialog$1$1$1$1 = new LanguagePackFragment$showDeleteDialog$1$1$1$1(this.this$0, this.$items, continuation);
        languagePackFragment$showDeleteDialog$1$1$1$1.L$0 = obj;
        return languagePackFragment$showDeleteDialog$1$1$1$1;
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
                List<p048d9.a> list = this.$items;
                V vU = languagePackFragment.u();
                Context contextRequireContext = languagePackFragment.requireContext();
                kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
                String str = (String) languagePackFragment.k.getValue();
                this.label = 1;
                if (vU.l(contextRequireContext, list, str, this) == coroutineSingletons) {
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
        LanguagePackFragment languagePackFragment2 = this.this$0;
        if (Result.m715isSuccessimpl(objM708constructorimpl)) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.i("LanguagePacksFragment", "deleteLanguagePack success");
            String string = languagePackFragment2.getString(R.string.delete_success);
            kotlin.jvm.internal.h.f(string, "getString(...)");
            languagePackFragment2.o(string);
            if (((Number) ((T0) languagePackFragment2.u().f29187i.getValue()).getValue()).intValue() == 2) {
                languagePackFragment2.t();
                languagePackFragment2.x();
            }
        }
        LanguagePackFragment languagePackFragment3 = this.this$0;
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.e("LanguagePacksFragment", "deleteLanguagePack fail: " + thM711exceptionOrNullimpl.getMessage());
            String string2 = languagePackFragment3.getString(R.string.error_del_fail, thM711exceptionOrNullimpl.getMessage());
            kotlin.jvm.internal.h.f(string2, "getString(...)");
            languagePackFragment3.o(string2);
        }
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((LanguagePackFragment$showDeleteDialog$1$1$1$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
