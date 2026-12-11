package com.ugreen.iot.ui.user;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.android.exoplayer2.AbstractC1141j;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.user.UserWebViewActivity$handleUploadFeedbackImages$1", f = "UserWebViewActivity.kt", l = {729}, m = "invokeSuspend")
final class UserWebViewActivity$handleUploadFeedbackImages$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $filePath;
    int label;
    final /* synthetic */ UserWebViewActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserWebViewActivity$handleUploadFeedbackImages$1(UserWebViewActivity userWebViewActivity, String str, Continuation<? super UserWebViewActivity$handleUploadFeedbackImages$1> continuation) {
        super(2, continuation);
        this.this$0 = userWebViewActivity;
        this.$filePath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UserWebViewActivity$handleUploadFeedbackImages$1(this.this$0, this.$filePath, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Pair pair;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            Zc.d dVar = kotlinx.coroutines.L.f35055b;
            UserWebViewActivity$handleUploadFeedbackImages$1$result$1 userWebViewActivity$handleUploadFeedbackImages$1$result$1 = new UserWebViewActivity$handleUploadFeedbackImages$1$result$1(this.this$0, this.$filePath, null);
            this.label = 1;
            obj = kotlinx.coroutines.D.N(dVar, userWebViewActivity$handleUploadFeedbackImages$1$result$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        Object value = ((Result) obj).getValue();
        if (Result.m715isSuccessimpl(value)) {
            kotlin.f.b(value);
            String str = ((c9.a) value).f14186a;
            UserWebViewActivity userWebViewActivity = this.this$0;
            Map mapO = kotlin.collections.E.O(new Pair("action", "uploadFeedbackImages"), new Pair(TmpConstant.PAYLOAD_CODE, new Integer(0)), new Pair("message", ""), new Pair("data", kotlin.collections.E.N(new Pair("fileObjectKeys", kotlin.reflect.full.a.H(str)))));
            int i10 = UserWebViewActivity.w;
            userWebViewActivity.C(mapO);
        } else {
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(value);
            boolean z10 = com.ugreen.common.l.f27667a;
            AbstractC1141j.z("uploadFeedbackImages error: ", thM711exceptionOrNullimpl != null ? thM711exceptionOrNullimpl.getMessage() : null, "UserWebViewActivity");
            UserWebViewActivity userWebViewActivity2 = this.this$0;
            int i11 = UserWebViewActivity.w;
            userWebViewActivity2.getClass();
            if ((thM711exceptionOrNullimpl instanceof UnknownHostException) || (thM711exceptionOrNullimpl instanceof SocketTimeoutException) || (thM711exceptionOrNullimpl instanceof ConnectException) || (thM711exceptionOrNullimpl instanceof SocketException)) {
                pair = new Pair(new Integer(41006), D0.c.k("image upload network error: ", thM711exceptionOrNullimpl != null ? thM711exceptionOrNullimpl.getMessage() : null));
            } else {
                pair = new Pair(new Integer(41005), D0.c.k("image upload failed: ", thM711exceptionOrNullimpl != null ? thM711exceptionOrNullimpl.getMessage() : null));
            }
            this.this$0.C(kotlin.collections.E.O(new Pair("action", "uploadFeedbackImages"), new Pair(TmpConstant.PAYLOAD_CODE, new Integer(((Number) pair.component1()).intValue())), new Pair("message", (String) pair.component2())));
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((UserWebViewActivity$handleUploadFeedbackImages$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
