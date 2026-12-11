package com.ugreen.iot.ui.fragment.datamanager;

import F9.H;
import com.ugreen.iot.adapter.C1560y;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.flow.T0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.datamanager.LanguagePackFragment$initObserver$1", f = "LanguagePackFragment.kt", l = {56}, m = "invokeSuspend")
final class LanguagePackFragment$initObserver$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ LanguagePackFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LanguagePackFragment$initObserver$1(LanguagePackFragment languagePackFragment, Continuation<? super LanguagePackFragment$initObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = languagePackFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invokeSuspend$updateLanguagePacksList(LanguagePackFragment languagePackFragment, List list, Continuation continuation) {
        p015b1.a aVar = languagePackFragment.f28375h;
        kotlin.jvm.internal.h.d(aVar);
        ((H) aVar).f1819h.setVisibility(list.isEmpty() ? 0 : 8);
        C1560y c1560y = languagePackFragment.f28687i;
        if (c1560y != null) {
            c1560y.a(list, null);
            return kotlin.m.f33901a;
        }
        kotlin.jvm.internal.h.n("adapter");
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LanguagePackFragment$initObserver$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            T0 t3 = (T0) this.this$0.u().f29185g.getValue();
            n nVar = new n(this.this$0);
            this.label = 1;
            if (t3.c(nVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((LanguagePackFragment$initObserver$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
