package com.ugreen.common.dbmigr;

import android.webkit.WebView;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.gson.Gson;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.model.ToWebBean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.r;
import kotlin.text.x;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.common.dbmigr.H5MigrationManager$sendDeleteCommand$1", f = "H5MigrationManager.kt", l = {}, m = "invokeSuspend")
final class H5MigrationManager$sendDeleteCommand$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ j this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H5MigrationManager$sendDeleteCommand$1(j jVar, Continuation<? super H5MigrationManager$sendDeleteCommand$1> continuation) {
        super(2, continuation);
        this.this$0 = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new H5MigrationManager$sendDeleteCommand$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.e(this.this$0.f27578d, "sendDeleteCommand");
        WebView webView = this.this$0.f27577b;
        String json = new Gson().toJson(new ToWebBean("recording-db-migration-complete", ""));
        kotlin.jvm.internal.h.f(json, "toJson(...)");
        webView.evaluateJavascript(r.i0("\n        (function() {\n            var maxRetry = 10;\n            var retryCount = 0;\n            \n            function tryCall() {\n                try {\n                    if (typeof uniAppInfo === 'function') {\n                        uniAppInfo(" + x.s0(json, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "\\n") + ");\n                        return 'success';\n                    } else if (retryCount < maxRetry) {\n                        console.error('重试次数:', retryCount);\n                        retryCount++;\n                        setTimeout(tryCall, 100);  // 100ms 后重试\n                        return 'retrying';\n                    } else {\n                        console.error('uniAppInfo 函数未定义，已重试 ' + maxRetry + ' 次');\n                        return 'uniAppInfo not found';\n                    }\n                } catch(e) {\n                    console.error('通知消息发送失败:', e);\n                    return 'error: ' + e.message;\n                }\n            }\n            \n            return tryCall();\n        })();\n    "), null);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((H5MigrationManager$sendDeleteCommand$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
