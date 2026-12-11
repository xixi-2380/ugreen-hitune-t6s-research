package com.ugreen.iot.ui.fragment.datamanager;

import androidx.fragment.app.AbstractC0924k0;
import androidx.p011lifecycle.A;
import com.ugreen.iot.R;
import com.ugreen.uikit.dialog.C1713l;
import com.ugreen.uikit.dialog.P;
import com.ugreen.uikit.dialog.e0;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.datamanager.LanguagePackFragment$showDeleteDialog$1", f = "LanguagePackFragment.kt", l = {}, m = "invokeSuspend")
final class LanguagePackFragment$showDeleteDialog$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<p048d9.a> $items;
    int label;
    final /* synthetic */ LanguagePackFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LanguagePackFragment$showDeleteDialog$1(LanguagePackFragment languagePackFragment, List<p048d9.a> list, Continuation<? super LanguagePackFragment$showDeleteDialog$1> continuation) {
        super(2, continuation);
        this.this$0 = languagePackFragment;
        this.$items = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m invokeSuspend$lambda$1(final LanguagePackFragment languagePackFragment, final List list, C1713l c1713l) {
        p051dc.a aVar = new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.datamanager.o
            @Override // p051dc.a
            public final Object invoke() {
                return LanguagePackFragment$showDeleteDialog$1.invokeSuspend$lambda$1$lambda$0(languagePackFragment, list);
            }
        };
        c1713l.getClass();
        c1713l.f29763a = aVar;
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m invokeSuspend$lambda$1$lambda$0(LanguagePackFragment languagePackFragment, List list) {
        D.A(A.h(languagePackFragment), null, null, new LanguagePackFragment$showDeleteDialog$1$1$1$1(languagePackFragment, list, null), 3);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LanguagePackFragment$showDeleteDialog$1(this.this$0, this.$items, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        P pA = e0.a(this.this$0.getString(R.string.delete_file), 0, false, 0, 0, this.this$0.getString(R.string.delete_language_pack_batch_confirm), 0, this.this$0.getString(R.string.delete), 0, this.this$0.getString(R.string.cancel), null, 3929530);
        AbstractC0924k0 parentFragmentManager = this.this$0.getParentFragmentManager();
        kotlin.jvm.internal.h.f(parentFragmentManager, "getParentFragmentManager(...)");
        P.H(pA, parentFragmentManager, null, null, new h(this.this$0, this.$items, 2), 14);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((LanguagePackFragment$showDeleteDialog$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
