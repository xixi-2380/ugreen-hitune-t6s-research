package com.ugreen.common.session;

import Zc.e;
import android.os.Looper;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.common.session.UserSessionManager$logout$2", f = "UserSessionManager.kt", l = {142}, m = "invokeSuspend")
final class UserSessionManager$logout$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserSessionManager$logout$2(c cVar, Continuation<? super UserSessionManager$logout$2> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new UserSessionManager$logout$2(this.this$0, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x005a A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objN;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        m mVar = m.f33901a;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return mVar;
        }
        f.b(obj);
        c cVar = this.this$0;
        this.label = 1;
        cVar.getClass();
        if (!h.b(Looper.myLooper(), Looper.getMainLooper())) {
            e eVar = L.f35054a;
            objN = D.N(kotlinx.coroutines.internal.m.f35302a, new UserSessionManager$dispatchLogoutCallbacks$3(cVar, null), this);
            if (objN != coroutineSingletons) {
            }
            if (objN == coroutineSingletons) {
                return coroutineSingletons;
            }
            return mVar;
        }
        Iterator it = cVar.f27678d.iterator();
        while (it.hasNext()) {
            ((p051dc.a) it.next()).invoke();
        }
        objN = mVar;
        if (objN == coroutineSingletons) {
            return coroutineSingletons;
        }
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((UserSessionManager$logout$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
