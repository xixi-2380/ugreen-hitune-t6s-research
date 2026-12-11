package com.ugreen.iot.base;

import android.content.ContextWrapper;
import androidx.fragment.app.M;
import com.ugreen.iot.ui.WelcomeActivity;
import com.ugreen.iot.ui.user.LoginActivity;
import com.ugreen.iot.ui.user.V;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.base.MyApplication$registerSessionRepositoryUnavailableHandler$1$1", f = "MyApplication.kt", l = {}, m = "invokeSuspend")
final class MyApplication$registerSessionRepositoryUnavailableHandler$1$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ MyApplication this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyApplication$registerSessionRepositoryUnavailableHandler$1$1(MyApplication myApplication, Continuation<? super MyApplication$registerSessionRepositoryUnavailableHandler$1$1> continuation) {
        super(2, continuation);
        this.this$0 = myApplication;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new MyApplication$registerSessionRepositoryUnavailableHandler$1$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        com.ugreen.rnmodule.ear.controller.n nVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        d dVar = d.c;
        WeakReference weakReference = (WeakReference) kotlin.collections.s.M0(dVar.f28347a);
        f fVar = weakReference != null ? (f) weakReference.get() : null;
        boolean z10 = fVar instanceof LoginActivity;
        kotlin.m mVar = kotlin.m.f33901a;
        if (!z10 && !(fVar instanceof WelcomeActivity)) {
            if (fVar != null) {
                fVar.p();
                return mVar;
            }
            M mA = dVar.a();
            if (!(mA instanceof LoginActivity) && !(mA instanceof WelcomeActivity)) {
                Lazy lazy = com.ugreen.common.session.c.f27675e;
                p000a.a.M().e();
                if (com.th3rdwave.safeareacontext.g.f26798e == null) {
                    com.th3rdwave.safeareacontext.g.f26798e = new He.d();
                }
                He.d dVar2 = com.th3rdwave.safeareacontext.g.f26798e;
                if (dVar2 != null && (nVar = (com.ugreen.rnmodule.ear.controller.n) dVar2.f2556f) != null) {
                    nVar.invoke();
                }
                ContextWrapper contextWrapper = mA == null ? this.this$0 : mA;
                contextWrapper.startActivity(V.e(contextWrapper, false, false, 20));
                if (mA != null) {
                    mA.finish();
                }
            }
        }
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((MyApplication$registerSessionRepositoryUnavailableHandler$1$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
