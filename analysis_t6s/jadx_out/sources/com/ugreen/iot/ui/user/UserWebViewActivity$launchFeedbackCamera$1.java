package com.ugreen.iot.ui.user;

import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import androidx.core.content.FileProvider;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.luck.picture.lib.config.PictureMimeType;
import java.io.File;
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
@Wb.c(c = "com.ugreen.iot.ui.user.UserWebViewActivity$launchFeedbackCamera$1", f = "UserWebViewActivity.kt", l = {673}, m = "invokeSuspend")
final class UserWebViewActivity$launchFeedbackCamera$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ UserWebViewActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserWebViewActivity$launchFeedbackCamera$1(UserWebViewActivity userWebViewActivity, Continuation<? super UserWebViewActivity$launchFeedbackCamera$1> continuation) {
        super(2, continuation);
        this.this$0 = userWebViewActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UserWebViewActivity$launchFeedbackCamera$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            UserWebViewActivity userWebViewActivity = this.this$0;
            com.ugreen.commonui.utils.g[] gVarArr = {com.ugreen.commonui.utils.b.f27744f};
            this.label = 1;
            obj = com.ugreen.commonui.utils.k.c(userWebViewActivity, gVarArr, false, this, 12);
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
        jVar.getClass();
        boolean z10 = jVar instanceof com.ugreen.commonui.utils.i;
        kotlin.m mVar = kotlin.m.f33901a;
        if (!z10) {
            UserWebViewActivity userWebViewActivity2 = this.this$0;
            Map mapO = kotlin.collections.E.O(new Pair("action", "selectFeedbackImages"), new Pair(TmpConstant.PAYLOAD_CODE, new Integer(41001)), new Pair("message", "camera permission denied"));
            int i10 = UserWebViewActivity.w;
            userWebViewActivity2.C(mapO);
            return mVar;
        }
        File externalFilesDir = this.this$0.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        if (externalFilesDir == null) {
            externalFilesDir = this.this$0.getCacheDir();
        }
        this.this$0.f28961n = new File(externalFilesDir, androidx.compose.foundation.text.o.j(System.currentTimeMillis(), "feedback_", PictureMimeType.JPG));
        UserWebViewActivity userWebViewActivity3 = this.this$0;
        String strM = androidx.compose.foundation.text.o.m(userWebViewActivity3.getPackageName(), ".provider");
        File file = this.this$0.f28961n;
        kotlin.jvm.internal.h.d(file);
        Uri uriForFile = FileProvider.getUriForFile(userWebViewActivity3, strM, file);
        UserWebViewActivity userWebViewActivity4 = this.this$0;
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", uriForFile);
        userWebViewActivity4.startActivityForResult(intent, 1003);
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((UserWebViewActivity$launchFeedbackCamera$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
