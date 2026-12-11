package com.ugreen.iot.ui.user;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.user.UserWebViewActivity$processFeedbackImageFile$2", f = "UserWebViewActivity.kt", l = {}, m = "invokeSuspend")
final class UserWebViewActivity$processFeedbackImageFile$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ UserWebViewActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserWebViewActivity$processFeedbackImageFile$2(UserWebViewActivity userWebViewActivity, Continuation<? super UserWebViewActivity$processFeedbackImageFile$2> continuation) {
        super(2, continuation);
        this.this$0 = userWebViewActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UserWebViewActivity$processFeedbackImageFile$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        UserWebViewActivity userWebViewActivity = this.this$0;
        Map mapO = kotlin.collections.E.O(new Pair("action", "selectFeedbackImages"), new Pair(TmpConstant.PAYLOAD_CODE, new Integer(41004)), new Pair("message", "image size exceeds 5MB limit"));
        int i3 = UserWebViewActivity.w;
        userWebViewActivity.C(mapO);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((UserWebViewActivity$processFeedbackImageFile$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
