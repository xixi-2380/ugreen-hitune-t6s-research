package com.ugreen.iot.ui.user;

import F9.C0200c;
import F9.C0201d;
import F9.C0206i;
import F9.C0209l;
import F9.C0218v;
import android.os.CountDownTimer;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UStateInputView;

/* JADX INFO: renamed from: com.ugreen.iot.ui.user.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class CountDownTimerC1592l extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.base.f f29022b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CountDownTimerC1592l(long j, com.ugreen.iot.base.f fVar, int i3) {
        super(j, 1000L);
        this.f29021a = i3;
        this.f29022b = fVar;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        int i3 = this.f29021a;
        com.ugreen.iot.base.f fVar = this.f29022b;
        switch (i3) {
            case 0:
                CancelWithdrawActivity cancelWithdrawActivity = (CancelWithdrawActivity) fVar;
                int i10 = CancelWithdrawActivity.f28858s;
                ((C0200c) cancelWithdrawActivity.B()).f1887e.setRightText(cancelWithdrawActivity.getString(R.string.resend_verification_code));
                ((C0200c) cancelWithdrawActivity.B()).f1887e.setRightTextDisabled(false);
                cancelWithdrawActivity.f28859n = null;
                break;
            case 1:
                ChangePasswordActivity changePasswordActivity = (ChangePasswordActivity) fVar;
                int i11 = ChangePasswordActivity.f28864s;
                ((C0201d) changePasswordActivity.B()).f1893d.setRightText(changePasswordActivity.getString(R.string.resend_verification_code));
                ((C0201d) changePasswordActivity.B()).f1893d.setRightTextDisabled(false);
                changePasswordActivity.f28867p = null;
                break;
            case 2:
                ForgotPasswordActivity forgotPasswordActivity = (ForgotPasswordActivity) fVar;
                int i12 = ForgotPasswordActivity.f28881r;
                ((C0206i) forgotPasswordActivity.B()).f1931f.setRightText(forgotPasswordActivity.getString(R.string.resend_verification_code));
                ((C0206i) forgotPasswordActivity.B()).f1931f.setRightTextDisabled(false);
                forgotPasswordActivity.f28884p = null;
                break;
            case 3:
                LoginActivity loginActivity = (LoginActivity) fVar;
                int i13 = LoginActivity.f28905u;
                loginActivity.E();
                CountDownTimer countDownTimer = loginActivity.f28910o;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
                loginActivity.f28910o = null;
                break;
            default:
                RegisterActivity registerActivity = (RegisterActivity) fVar;
                int i14 = RegisterActivity.f28943v;
                ((C0218v) registerActivity.B()).f2034h.setRightText(registerActivity.getString(R.string.resend_verification_code));
                ((C0218v) registerActivity.B()).f2034h.setInputState(0);
                registerActivity.f28949s = null;
                break;
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        int i3 = this.f29021a;
        com.ugreen.iot.base.f fVar = this.f29022b;
        switch (i3) {
            case 0:
                CancelWithdrawActivity cancelWithdrawActivity = (CancelWithdrawActivity) fVar;
                int i10 = CancelWithdrawActivity.f28858s;
                ((C0200c) cancelWithdrawActivity.B()).f1887e.setRightText((j / ((long) 1000)) + "s");
                ((C0200c) cancelWithdrawActivity.B()).f1887e.setRightTextDisabled(true);
                return;
            case 1:
                ChangePasswordActivity changePasswordActivity = (ChangePasswordActivity) fVar;
                int i11 = ChangePasswordActivity.f28864s;
                ((C0201d) changePasswordActivity.B()).f1893d.setRightText((j / ((long) 1000)) + "s");
                ((C0201d) changePasswordActivity.B()).f1893d.setRightTextDisabled(true);
                return;
            case 2:
                ForgotPasswordActivity forgotPasswordActivity = (ForgotPasswordActivity) fVar;
                int i12 = ForgotPasswordActivity.f28881r;
                ((C0206i) forgotPasswordActivity.B()).f1931f.setRightText((j / ((long) 1000)) + "s");
                ((C0206i) forgotPasswordActivity.B()).f1931f.setRightTextDisabled(true);
                return;
            case 3:
                LoginActivity loginActivity = (LoginActivity) fVar;
                C0209l c0209l = loginActivity.f28906i;
                if (c0209l == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                ((UStateInputView) c0209l.j).setRightText((j / ((long) 1000)) + "s");
                C0209l c0209l2 = loginActivity.f28906i;
                if (c0209l2 != null) {
                    ((UStateInputView) c0209l2.j).setRightTextDisabled(true);
                    return;
                } else {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
            default:
                RegisterActivity registerActivity = (RegisterActivity) fVar;
                int i13 = RegisterActivity.f28943v;
                ((C0218v) registerActivity.B()).f2034h.setRightText((j / ((long) 1000)) + "s");
                ((C0218v) registerActivity.B()).f2034h.setInputState(3);
                return;
        }
    }
}
