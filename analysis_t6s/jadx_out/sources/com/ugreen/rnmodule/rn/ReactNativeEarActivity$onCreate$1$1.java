package com.ugreen.rnmodule.rn;

import com.tencent.mmkv.MMKV;
import com.ugreen.common.utils.n;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.rn.ReactNativeEarActivity$onCreate$1$1", f = "ReactNativeEarActivity.kt", l = {238}, m = "invokeSuspend")
final class ReactNativeEarActivity$onCreate$1$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ ReactNativeEarActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactNativeEarActivity$onCreate$1$1(ReactNativeEarActivity reactNativeEarActivity, Continuation<? super ReactNativeEarActivity$onCreate$1$1> continuation) {
        super(2, continuation);
        this.this$0 = reactNativeEarActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new ReactNativeEarActivity$onCreate$1$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            ReactNativeEarActivity reactNativeEarActivity = this.this$0;
            com.ugreen.commonui.utils.g[] gVarArr = {com.ugreen.commonui.utils.e.f27747f};
            this.label = 1;
            obj = com.ugreen.commonui.utils.k.c(reactNativeEarActivity, gVarArr, false, this, 4);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        com.ugreen.commonui.utils.j jVar = (com.ugreen.commonui.utils.j) obj;
        ReactNativeEarActivity reactNativeEarActivity2 = this.this$0;
        jVar.getClass();
        boolean z10 = jVar instanceof com.ugreen.commonui.utils.i;
        int i10 = ReactNativeEarActivity.f29624e;
        reactNativeEarActivity2.getClass();
        MMKV mmkv = n.f27696a;
        if (z10) {
            mmkv.o(0, "permission_mic_count");
        } else {
            mmkv.o(mmkv.g("permission_mic_count") + 1, "permission_mic_count");
        }
        if (com.th3rdwave.safeareacontext.g.c == null) {
            com.th3rdwave.safeareacontext.g.c = new com.ugreen.unisdk.h6magic.jl.operate.c(5, false);
        }
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = com.th3rdwave.safeareacontext.g.c;
        if (cVar != null) {
            K5.d dVar = (K5.d) cVar.f29911d;
            if (dVar != null) {
                dVar.invoke(Boolean.valueOf(z10));
            }
            cVar.f29911d = null;
        }
        if (!z10) {
            ReactNativeEarActivity reactNativeEarActivity3 = this.this$0;
            reactNativeEarActivity3.getClass();
            if (n.c(reactNativeEarActivity3) ? false : !p055e0.b.o(reactNativeEarActivity3, "android.permission.RECORD_AUDIO")) {
                ReactNativeEarActivity reactNativeEarActivity4 = this.this$0;
                String string = reactNativeEarActivity4.getString(R.string.permission_reject_title_mic);
                kotlin.jvm.internal.h.f(string, "getString(...)");
                String string2 = reactNativeEarActivity4.getString(R.string.permission_reject_mic);
                kotlin.jvm.internal.h.f(string2, "getString(...)");
                reactNativeEarActivity4.h(string, string2);
            }
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((ReactNativeEarActivity$onCreate$1$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
