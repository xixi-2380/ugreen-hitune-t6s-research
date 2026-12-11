package com.ugreen.iot.ui.user;

import F9.C0206i;
import android.os.CountDownTimer;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.iot.R;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class B implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ForgotPasswordActivity f28855b;

    public /* synthetic */ B(ForgotPasswordActivity forgotPasswordActivity, int i3) {
        this.f28854a = i3;
        this.f28855b = forgotPasswordActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String string;
        int i3 = this.f28854a;
        kotlin.m mVar = kotlin.m.f33901a;
        ForgotPasswordActivity forgotPasswordActivity = this.f28855b;
        switch (i3) {
            case 0:
                String suggestion = (String) obj;
                int i10 = ForgotPasswordActivity.f28881r;
                kotlin.jvm.internal.h.g(suggestion, "suggestion");
                ((C0206i) forgotPasswordActivity.B()).f1930e.setText(suggestion);
                ((C0206i) forgotPasswordActivity.B()).f1930e.getEditText().setSelection(suggestion.length());
                return mVar;
            case 1:
                HttpResult httpResult = (HttpResult) obj;
                int i11 = ForgotPasswordActivity.f28881r;
                if (httpResult instanceof HttpResult.Success) {
                    HttpResult.Success success = (HttpResult.Success) httpResult;
                    if (((BaseResponse) success.getData()).getCode() == 100000) {
                        String string2 = forgotPasswordActivity.getString(R.string.successfully_sent_verification_code);
                        kotlin.jvm.internal.h.f(string2, "getString(...)");
                        forgotPasswordActivity.runOnUiThread(new com.ugreen.iot.base.e(forgotPasswordActivity, string2, 1));
                        forgotPasswordActivity.I().f29099b.d(Long.valueOf(System.currentTimeMillis()), "key_code_sent_at_ms");
                        long j = forgotPasswordActivity.I().c;
                        CountDownTimer countDownTimer = forgotPasswordActivity.f28884p;
                        if (countDownTimer != null) {
                            countDownTimer.cancel();
                        }
                        forgotPasswordActivity.f28884p = new CountDownTimerC1592l(j, forgotPasswordActivity, 2).start();
                    } else if (!forgotPasswordActivity.J(((BaseResponse) success.getData()).getCode())) {
                        if (com.ugreen.iot.utils.b.c(((BaseResponse) success.getData()).getCode()) != 0) {
                            String string3 = forgotPasswordActivity.getString(com.ugreen.iot.utils.b.c(((BaseResponse) success.getData()).getCode()));
                            kotlin.jvm.internal.h.f(string3, "getString(...)");
                            forgotPasswordActivity.u(string3);
                        } else {
                            forgotPasswordActivity.u(((BaseResponse) success.getData()).getMsg());
                        }
                    }
                } else {
                    if (!(httpResult instanceof HttpResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String string4 = forgotPasswordActivity.getString(R.string.no_network);
                    kotlin.jvm.internal.h.f(string4, "getString(...)");
                    forgotPasswordActivity.u(string4);
                }
                return mVar;
            case 2:
                HttpResult httpResult2 = (HttpResult) obj;
                int i12 = ForgotPasswordActivity.f28881r;
                if (httpResult2 instanceof HttpResult.Success) {
                    HttpResult.Success success2 = (HttpResult.Success) httpResult2;
                    if (((BaseResponse) success2.getData()).getCode() == 100000) {
                        String string5 = forgotPasswordActivity.getString(R.string.reset_password_success);
                        kotlin.jvm.internal.h.f(string5, "getString(...)");
                        forgotPasswordActivity.runOnUiThread(new com.ugreen.iot.base.e(forgotPasswordActivity, string5, 1));
                        forgotPasswordActivity.finish();
                    } else if (!forgotPasswordActivity.J(((BaseResponse) success2.getData()).getCode())) {
                        if (com.ugreen.iot.utils.b.c(((BaseResponse) success2.getData()).getCode()) != 0) {
                            String string6 = forgotPasswordActivity.getString(com.ugreen.iot.utils.b.c(((BaseResponse) success2.getData()).getCode()));
                            kotlin.jvm.internal.h.f(string6, "getString(...)");
                            forgotPasswordActivity.u(string6);
                        } else {
                            forgotPasswordActivity.u(((BaseResponse) success2.getData()).getMsg());
                        }
                    }
                } else {
                    if (!(httpResult2 instanceof HttpResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String string7 = forgotPasswordActivity.getString(R.string.no_network);
                    kotlin.jvm.internal.h.f(string7, "getString(...)");
                    forgotPasswordActivity.u(string7);
                }
                return mVar;
            case 3:
                CharSequence charSequence = (CharSequence) obj;
                int i13 = ForgotPasswordActivity.f28881r;
                com.ugreen.iot.viewModel.A aI = forgotPasswordActivity.I();
                string = charSequence != null ? charSequence.toString() : null;
                aI.f29099b.d(string != null ? string : "", "key_account_text");
                Lazy lazy = T.f28953a;
                T.c(forgotPasswordActivity.I().i(), kotlin.jvm.internal.h.b(forgotPasswordActivity.c, "CN"));
                ForgotPasswordActivity.H(((C0206i) forgotPasswordActivity.B()).f1930e);
                ((C1603x) forgotPasswordActivity.f28885q.getValue()).c(forgotPasswordActivity.I().i(), !kotlin.jvm.internal.h.b(forgotPasswordActivity.c, "CN"));
                return mVar;
            case 4:
                CharSequence charSequence2 = (CharSequence) obj;
                int i14 = ForgotPasswordActivity.f28881r;
                com.ugreen.iot.viewModel.A aI2 = forgotPasswordActivity.I();
                string = charSequence2 != null ? charSequence2.toString() : null;
                aI2.f29099b.d(string != null ? string : "", "key_password_text");
                ForgotPasswordActivity.H(((C0206i) forgotPasswordActivity.B()).f1932g);
                return mVar;
            default:
                CharSequence charSequence3 = (CharSequence) obj;
                int i15 = ForgotPasswordActivity.f28881r;
                com.ugreen.iot.viewModel.A aI3 = forgotPasswordActivity.I();
                string = charSequence3 != null ? charSequence3.toString() : null;
                aI3.f29099b.d(string != null ? string : "", "key_code_text");
                ForgotPasswordActivity.H(((C0206i) forgotPasswordActivity.B()).f1931f);
                return mVar;
        }
    }
}
