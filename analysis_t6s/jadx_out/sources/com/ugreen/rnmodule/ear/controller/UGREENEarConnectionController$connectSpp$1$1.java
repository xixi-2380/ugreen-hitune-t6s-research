package com.ugreen.rnmodule.ear.controller;

import android.content.Context;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.controller.UGREENEarConnectionController$connectSpp$1$1", f = "UGREENEarConnectionController.kt", l = {}, m = "invokeSuspend")
final class UGREENEarConnectionController$connectSpp$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $mac;
    final /* synthetic */ long $windowMillis;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ m this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGREENEarConnectionController$connectSpp$1$1(m mVar, String str, long j, Continuation<? super UGREENEarConnectionController$connectSpp$1$1> continuation) {
        super(2, continuation);
        this.this$0 = mVar;
        this.$mac = str;
        this.$windowMillis = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m invokeSuspend$lambda$0(m mVar, String str, long j, boolean z10) {
        mVar.getClass();
        m.m("connectSpp spp connect state: " + z10);
        kotlin.m mVar2 = kotlin.m.f33901a;
        if (z10) {
            mVar.f29553o = 0;
            mVar.f(str);
            mVar.o(str, true);
            mVar.l(str);
            return mVar2;
        }
        m.m("connectSpp fail, retry=" + mVar.f29553o);
        mVar.f(str);
        int i3 = mVar.f29553o + 1;
        mVar.f29553o = i3;
        if (i3 < mVar.f29554p) {
            mVar.f29546f = D.A(mVar.f29545e, null, null, new UGREENEarConnectionController$connectSpp$1$1$1$1(j, mVar, str, null), 3);
            return mVar2;
        }
        mVar.o(str, false);
        mVar.f29553o = 0;
        return mVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        UGREENEarConnectionController$connectSpp$1$1 uGREENEarConnectionController$connectSpp$1$1 = new UGREENEarConnectionController$connectSpp$1$1(this.this$0, this.$mac, this.$windowMillis, continuation);
        uGREENEarConnectionController$connectSpp$1$1.L$0 = obj;
        return uGREENEarConnectionController$connectSpp$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        boolean zX = D.x((kotlinx.coroutines.B) this.L$0);
        kotlin.m mVar = kotlin.m.f33901a;
        if (!zX) {
            return mVar;
        }
        Context contextD = this.this$0.d();
        String str2 = this.$mac;
        if (com.th3rdwave.safeareacontext.g.f26796b == null) {
            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
        }
        S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
        if (aVar == null || (str = aVar.f4701m) == null) {
            str = "";
        }
        final m mVar2 = this.this$0;
        final String str3 = this.$mac;
        final long j = this.$windowMillis;
        J.c.p(contextD, str2, str, new Function1() { // from class: com.ugreen.rnmodule.ear.controller.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return UGREENEarConnectionController$connectSpp$1$1.invokeSuspend$lambda$0(mVar2, str3, j, ((Boolean) obj2).booleanValue());
            }
        });
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((UGREENEarConnectionController$connectSpp$1$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
