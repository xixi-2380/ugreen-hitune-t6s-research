package com.ugreen.iot.ui.user;

import F9.C0200c;
import android.os.CountDownTimer;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UStateInputView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.ugreen.iot.ui.user.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1590j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CancelWithdrawActivity f29013b;

    public /* synthetic */ C1590j(CancelWithdrawActivity cancelWithdrawActivity, int i3) {
        this.f29012a = i3;
        this.f29013b = cancelWithdrawActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i3 = this.f29012a;
        kotlin.m mVar = kotlin.m.f33901a;
        CancelWithdrawActivity cancelWithdrawActivity = this.f29013b;
        switch (i3) {
            case 0:
                HttpResult httpResult = (HttpResult) obj;
                int i10 = CancelWithdrawActivity.f28858s;
                if (httpResult instanceof HttpResult.Success) {
                    HttpResult.Success success = (HttpResult.Success) httpResult;
                    if (((BaseResponse) success.getData()).getCode() == 100000) {
                        if (kotlin.text.x.n0(cancelWithdrawActivity.f28861p, cancelWithdrawActivity.getString(R.string.cancel_account), false)) {
                            String string = cancelWithdrawActivity.getString(R.string.cancel_account_successful);
                            kotlin.jvm.internal.h.f(string, "getString(...)");
                            cancelWithdrawActivity.runOnUiThread(new com.ugreen.iot.base.e(cancelWithdrawActivity, string, 1));
                            Q3.l.G(1);
                            kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(cancelWithdrawActivity), kotlinx.coroutines.L.f35055b, null, new CancelWithdrawActivity$clearUserDatabase$1(null), 2);
                            cancelWithdrawActivity.p();
                        } else if (kotlin.text.x.n0(cancelWithdrawActivity.f28861p, cancelWithdrawActivity.getString(R.string.revoke_consent), false)) {
                            String string2 = cancelWithdrawActivity.getString(R.string.withdrawal_of_consent_successful);
                            kotlin.jvm.internal.h.f(string2, "getString(...)");
                            cancelWithdrawActivity.runOnUiThread(new com.ugreen.iot.base.e(cancelWithdrawActivity, string2, 1));
                            Q3.l.G(0);
                            cancelWithdrawActivity.p();
                        }
                    } else if (!cancelWithdrawActivity.L(((BaseResponse) success.getData()).getCode())) {
                        if (com.ugreen.iot.utils.b.c(((BaseResponse) success.getData()).getCode()) != 0) {
                            String string3 = cancelWithdrawActivity.getString(com.ugreen.iot.utils.b.c(((BaseResponse) success.getData()).getCode()));
                            kotlin.jvm.internal.h.f(string3, "getString(...)");
                            cancelWithdrawActivity.u(string3);
                        } else {
                            cancelWithdrawActivity.u(((BaseResponse) success.getData()).getMsg());
                        }
                    }
                } else {
                    if (!(httpResult instanceof HttpResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String string4 = cancelWithdrawActivity.getString(R.string.no_network);
                    kotlin.jvm.internal.h.f(string4, "getString(...)");
                    cancelWithdrawActivity.u(string4);
                }
                return mVar;
            case 1:
                CharSequence charSequence = (CharSequence) obj;
                int i11 = CancelWithdrawActivity.f28858s;
                String string5 = charSequence != null ? charSequence.toString() : null;
                if (string5 == null) {
                    string5 = "";
                }
                cancelWithdrawActivity.J().f29240b.d(string5, "key_verification_code_text");
                UStateInputView uStateInputView = ((C0200c) cancelWithdrawActivity.B()).f1887e;
                uStateInputView.setErrorText(null);
                if (uStateInputView.getInputState() == 1) {
                    uStateInputView.setInputState(0);
                }
                return mVar;
            default:
                HttpResult httpResult2 = (HttpResult) obj;
                int i12 = CancelWithdrawActivity.f28858s;
                if (httpResult2 instanceof HttpResult.Success) {
                    HttpResult.Success success2 = (HttpResult.Success) httpResult2;
                    if (((BaseResponse) success2.getData()).getCode() == 100000) {
                        String string6 = cancelWithdrawActivity.getString(R.string.successfully_sent_verification_code);
                        kotlin.jvm.internal.h.f(string6, "getString(...)");
                        cancelWithdrawActivity.runOnUiThread(new com.ugreen.iot.base.e(cancelWithdrawActivity, string6, 1));
                        cancelWithdrawActivity.J().f29240b.d(Long.valueOf(System.currentTimeMillis()), "key_code_sent_at_ms");
                        long j = cancelWithdrawActivity.J().c;
                        CountDownTimer countDownTimer = cancelWithdrawActivity.f28859n;
                        if (countDownTimer != null) {
                            countDownTimer.cancel();
                        }
                        cancelWithdrawActivity.f28859n = new CountDownTimerC1592l(j, cancelWithdrawActivity, 0).start();
                    } else {
                        ((C0200c) cancelWithdrawActivity.B()).f1887e.setRightTextDisabled(false);
                        if (!cancelWithdrawActivity.L(((BaseResponse) success2.getData()).getCode())) {
                            if (com.ugreen.iot.utils.b.c(((BaseResponse) success2.getData()).getCode()) != 0) {
                                String string7 = cancelWithdrawActivity.getString(com.ugreen.iot.utils.b.c(((BaseResponse) success2.getData()).getCode()));
                                kotlin.jvm.internal.h.f(string7, "getString(...)");
                                cancelWithdrawActivity.u(string7);
                            } else {
                                cancelWithdrawActivity.u(((BaseResponse) success2.getData()).getMsg());
                            }
                        }
                    }
                } else {
                    if (!(httpResult2 instanceof HttpResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ((C0200c) cancelWithdrawActivity.B()).f1887e.setRightTextDisabled(false);
                    String string8 = cancelWithdrawActivity.getString(R.string.no_network);
                    kotlin.jvm.internal.h.f(string8, "getString(...)");
                    cancelWithdrawActivity.u(string8);
                }
                return mVar;
        }
    }
}
