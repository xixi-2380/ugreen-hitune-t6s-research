package com.ugreen.iot.ui.user;

import F9.C0209l;
import android.widget.TextView;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.EnvData;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UStateInputView;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/data/EnvData;", "envInfo", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/data/EnvData;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.user.LoginActivity$initViewModel$1", f = "LoginActivity.kt", l = {}, m = "invokeSuspend")
final class LoginActivity$initViewModel$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LoginActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginActivity$initViewModel$1(LoginActivity loginActivity, Continuation<? super LoginActivity$initViewModel$1> continuation) {
        super(2, continuation);
        this.this$0 = loginActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        LoginActivity$initViewModel$1 loginActivity$initViewModel$1 = new LoginActivity$initViewModel$1(this.this$0, continuation);
        loginActivity$initViewModel$1.L$0 = obj;
        return loginActivity$initViewModel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(EnvData envData, Continuation<? super kotlin.m> continuation) {
        return ((LoginActivity$initViewModel$1) create(envData, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String country;
        String countryEn;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        EnvData envData = (EnvData) this.L$0;
        if (envData != null) {
            LoginActivity loginActivity = this.this$0;
            Locale locale = Locale.getDefault();
            String countryId = envData.getCountryId();
            String language = locale.getLanguage();
            kotlin.jvm.internal.h.f(language, "getLanguage(...)");
            String appUrl = envData.getAppUrl();
            int i3 = LoginActivity.f28905u;
            loginActivity.s(countryId, language, appUrl);
        }
        if (kotlin.jvm.internal.h.b(envData != null ? envData.getCountryId() : null, "CN")) {
            LoginActivity loginActivity2 = this.this$0;
            C0209l c0209l = loginActivity2.f28906i;
            if (c0209l == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            ((UStateInputView) c0209l.f1950l).setHint(loginActivity2.getString(R.string.phone_placeholder));
            C0209l c0209l2 = this.this$0.f28906i;
            if (c0209l2 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            ((UStateInputView) c0209l2.f1950l).setInputType(3);
        } else {
            LoginActivity loginActivity3 = this.this$0;
            C0209l c0209l3 = loginActivity3.f28906i;
            if (c0209l3 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            ((UStateInputView) c0209l3.f1950l).setHint(loginActivity3.getString(R.string.email_placeholder));
            C0209l c0209l4 = this.this$0.f28906i;
            if (c0209l4 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            ((UStateInputView) c0209l4.f1950l).setInputType(1);
        }
        LoginActivity loginActivity4 = this.this$0;
        int i10 = LoginActivity.f28905u;
        MMKV mmkv = loginActivity4.f28352b;
        List list = com.ugreen.common.g.f27641a;
        String strJ = mmkv.j(com.ugreen.common.g.f27622B, Locale.getDefault().getLanguage());
        String str = "";
        if (kotlin.jvm.internal.h.b(strJ, "zh") || kotlin.jvm.internal.h.b(strJ, "zh-Hans")) {
            C0209l c0209l5 = this.this$0.f28906i;
            if (c0209l5 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            TextView textView = c0209l5.f1945e;
            if (envData != null && (country = envData.getCountry()) != null) {
                str = country;
            }
            textView.setText(str);
        } else {
            C0209l c0209l6 = this.this$0.f28906i;
            if (c0209l6 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            TextView textView2 = c0209l6.f1945e;
            if (envData != null && (countryEn = envData.getCountryEn()) != null) {
                str = countryEn;
            }
            textView2.setText(str);
        }
        return kotlin.m.f33901a;
    }
}
