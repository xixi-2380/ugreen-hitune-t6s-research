package com.ugreen.iot.ui.fragment;

import android.content.Intent;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.M;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.user.LoginActivity;
import com.ugreen.iot.ui.user.U;
import com.ugreen.iot.ui.user.V;
import com.ugreen.uikit.dialog.C1713l;
import com.ugreen.uikit.dialog.P;
import com.ugreen.uikit.dialog.e0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.BaseBindingFragment$tipTitleDialog$1", f = "BaseBindingFragment.kt", l = {}, m = "invokeSuspend")
final class BaseBindingFragment$tipTitleDialog$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $openMine;
    int label;
    final /* synthetic */ c<p015b1.a> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseBindingFragment$tipTitleDialog$1(c<p015b1.a> cVar, boolean z10, Continuation<? super BaseBindingFragment$tipTitleDialog$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$openMine = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m invokeSuspend$lambda$1(final c cVar, final boolean z10, C1713l c1713l) {
        p051dc.a aVar = new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.b
            @Override // p051dc.a
            public final Object invoke() {
                return BaseBindingFragment$tipTitleDialog$1.invokeSuspend$lambda$1$lambda$0(cVar, z10);
            }
        };
        c1713l.getClass();
        c1713l.f29763a = aVar;
        return m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m invokeSuspend$lambda$1$lambda$0(c cVar, boolean z10) {
        U uB;
        M activity = cVar.getActivity();
        h.e(activity, "null cannot be cast to non-null type com.ugreen.iot.base.BaseActivity");
        com.ugreen.iot.base.f fVar = (com.ugreen.iot.base.f) activity;
        Intent intent = new Intent(fVar, (Class<?>) LoginActivity.class);
        intent.putExtra("login_flow_can_return_to_entry", true);
        intent.putExtra("login_flow_open_mine", z10);
        Intent intent2 = fVar.getIntent();
        if (intent2 == null || (uB = V.c(intent2)) == null) {
            uB = V.b();
        }
        V.d(intent, uB);
        fVar.startActivity(intent);
        return m.f33901a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new BaseBindingFragment$tipTitleDialog$1(this.this$0, this.$openMine, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        P pA = e0.a(this.this$0.getString(R.string.tip), 0, false, 0, 0, this.this$0.getString(R.string.register_experience), 0, this.this$0.getString(R.string.login_now), 0, null, null, 4193722);
        AbstractC0924k0 childFragmentManager = this.this$0.getChildFragmentManager();
        h.f(childFragmentManager, "getChildFragmentManager(...)");
        final c<p015b1.a> cVar = this.this$0;
        final boolean z10 = this.$openMine;
        P.H(pA, childFragmentManager, null, null, new Function1() { // from class: com.ugreen.iot.ui.fragment.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return BaseBindingFragment$tipTitleDialog$1.invokeSuspend$lambda$1(cVar, z10, (C1713l) obj2);
            }
        }, 14);
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((BaseBindingFragment$tipTitleDialog$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
