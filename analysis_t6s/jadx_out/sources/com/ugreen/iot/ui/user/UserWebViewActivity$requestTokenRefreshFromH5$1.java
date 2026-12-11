package com.ugreen.iot.ui.user;

import com.tencent.mars.xlog.Log;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.data.RefreshTokenResult;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.user.UserWebViewActivity$requestTokenRefreshFromH5$1", f = "UserWebViewActivity.kt", l = {566}, m = "invokeSuspend")
final class UserWebViewActivity$requestTokenRefreshFromH5$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ UserWebViewActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserWebViewActivity$requestTokenRefreshFromH5$1(UserWebViewActivity userWebViewActivity, Continuation<? super UserWebViewActivity$requestTokenRefreshFromH5$1> continuation) {
        super(2, continuation);
        this.this$0 = userWebViewActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UserWebViewActivity$requestTokenRefreshFromH5$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.m mVar = kotlin.m.f33901a;
        String str = "";
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                UserWebViewActivity userWebViewActivity = this.this$0;
                int i10 = UserWebViewActivity.w;
                String strJ = userWebViewActivity.f28352b.j("refreshToken", "");
                if (strJ != null) {
                    str = strJ;
                }
                if (!kotlin.text.q.N0(str)) {
                    Zc.d dVar = kotlinx.coroutines.L.f35055b;
                    UserWebViewActivity$requestTokenRefreshFromH5$1$refreshed$result$1 userWebViewActivity$requestTokenRefreshFromH5$1$refreshed$result$1 = new UserWebViewActivity$requestTokenRefreshFromH5$1$refreshed$result$1(str, null);
                    this.label = 1;
                    obj = kotlinx.coroutines.D.N(dVar, userWebViewActivity$requestTokenRefreshFromH5$1$refreshed$result$1, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return mVar;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            HttpResult httpResult = (HttpResult) obj;
            if (httpResult instanceof HttpResult.Success) {
                if (((BaseResponse) ((HttpResult.Success) httpResult).getData()).getCode() == 100009) {
                    UserWebViewActivity userWebViewActivity2 = this.this$0;
                    int i11 = UserWebViewActivity.w;
                    userWebViewActivity2.y();
                    this.this$0.p();
                } else {
                    RefreshTokenResult refreshTokenResult = (RefreshTokenResult) ((BaseResponse) ((HttpResult.Success) httpResult).getData()).getData();
                    if (refreshTokenResult != null) {
                        Lazy lazy = com.ugreen.common.session.c.f27675e;
                        p000a.a.M().h(refreshTokenResult.getToken(), refreshTokenResult.getRefreshToken());
                        UserWebViewActivity userWebViewActivity3 = this.this$0;
                        int i12 = UserWebViewActivity.w;
                        userWebViewActivity3.f28352b.m("token", refreshTokenResult.getToken());
                        this.this$0.f28352b.m("refreshToken", refreshTokenResult.getRefreshToken());
                        ConcurrentHashMap concurrentHashMap = com.ugreen.net.a.f29380d;
                        if (concurrentHashMap != null) {
                            concurrentHashMap.put("Authorization", refreshTokenResult.getToken());
                        }
                        this.this$0.F();
                    }
                }
            } else {
                if (!(httpResult instanceof HttpResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.e("UserWebViewActivity", "requestTokenRefresh failed: " + ((HttpResult.Error) httpResult).getException().getMessage());
            }
        } catch (Exception e10) {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.e("UserWebViewActivity", "requestTokenRefresh error: " + e10.getMessage());
        } finally {
            this.this$0.f28966s = false;
        }
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((UserWebViewActivity$requestTokenRefreshFromH5$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
