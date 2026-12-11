package com.ugreen.iot.ui.user;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.user.UserWebViewActivity$processFeedbackImageFile$3", f = "UserWebViewActivity.kt", l = {}, m = "invokeSuspend")
final class UserWebViewActivity$processFeedbackImageFile$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ File $file;
    final /* synthetic */ String $previewBase64;
    final /* synthetic */ String $tempId;
    int label;
    final /* synthetic */ UserWebViewActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserWebViewActivity$processFeedbackImageFile$3(UserWebViewActivity userWebViewActivity, String str, File file, String str2, Continuation<? super UserWebViewActivity$processFeedbackImageFile$3> continuation) {
        super(2, continuation);
        this.this$0 = userWebViewActivity;
        this.$tempId = str;
        this.$file = file;
        this.$previewBase64 = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UserWebViewActivity$processFeedbackImageFile$3(this.this$0, this.$tempId, this.$file, this.$previewBase64, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        this.this$0.f28959l.put(this.$tempId, this.$file.getAbsolutePath());
        this.this$0.C(kotlin.collections.E.O(new Pair("action", "selectFeedbackImages"), new Pair(TmpConstant.PAYLOAD_CODE, new Integer(0)), new Pair("message", ""), new Pair("data", kotlin.collections.E.O(new Pair("tempImageId", this.$tempId), new Pair(HttpHeaders.Values.BASE64, D0.c.k("data:image/jpeg;base64,", this.$previewBase64))))));
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((UserWebViewActivity$processFeedbackImageFile$3) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
