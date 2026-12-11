package com.ugreen.iot.ui.user;

import F9.C0200c;
import F9.C0201d;
import android.view.View;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UStateInputView;

/* JADX INFO: renamed from: com.ugreen.iot.ui.user.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ViewOnFocusChangeListenerC1595o implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.base.k f29034b;

    public /* synthetic */ ViewOnFocusChangeListenerC1595o(com.ugreen.iot.base.k kVar, int i3) {
        this.f29033a = i3;
        this.f29034b = kVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        int i3 = this.f29033a;
        com.ugreen.iot.base.k kVar = this.f29034b;
        switch (i3) {
            case 0:
                ChangePasswordActivity changePasswordActivity = (ChangePasswordActivity) kVar;
                int i10 = ChangePasswordActivity.f28864s;
                if (!z10) {
                    String strM = AbstractC1141j.m(((C0201d) changePasswordActivity.B()).f1893d);
                    if (strM.length() > 0) {
                        int length = strM.length();
                        if (4 > length || length >= 9) {
                            UStateInputView usiCode = ((C0201d) changePasswordActivity.B()).f1893d;
                            kotlin.jvm.internal.h.f(usiCode, "usiCode");
                            String string = changePasswordActivity.getString(R.string.login_error_invalid_verification_code);
                            kotlin.jvm.internal.h.f(string, "getString(...)");
                            usiCode.setErrorText(string);
                            usiCode.setInputState(1);
                        }
                    }
                }
                break;
            case 1:
                ChangePasswordActivity changePasswordActivity2 = (ChangePasswordActivity) kVar;
                int i11 = ChangePasswordActivity.f28864s;
                if (!z10) {
                    String strM2 = AbstractC1141j.m(((C0201d) changePasswordActivity2.B()).f1894e);
                    if (strM2.length() > 0 && !F0.a.K(strM2)) {
                        UStateInputView uStateInputView = ((C0201d) changePasswordActivity2.B()).f1894e;
                        String string2 = changePasswordActivity2.getString(R.string.password_requirements);
                        kotlin.jvm.internal.h.f(string2, "getString(...)");
                        uStateInputView.setErrorText(string2);
                        uStateInputView.setInputState(1);
                        break;
                    }
                }
                break;
            default:
                CancelWithdrawActivity cancelWithdrawActivity = (CancelWithdrawActivity) kVar;
                int i12 = CancelWithdrawActivity.f28858s;
                if (!z10) {
                    String strM3 = AbstractC1141j.m(((C0200c) cancelWithdrawActivity.B()).f1887e);
                    if (strM3.length() > 0) {
                        int length2 = strM3.length();
                        if (4 > length2 || length2 >= 9) {
                            UStateInputView usiVerificationCode = ((C0200c) cancelWithdrawActivity.B()).f1887e;
                            kotlin.jvm.internal.h.f(usiVerificationCode, "usiVerificationCode");
                            String string3 = cancelWithdrawActivity.getString(R.string.login_error_invalid_verification_code);
                            kotlin.jvm.internal.h.f(string3, "getString(...)");
                            usiVerificationCode.setErrorText(string3);
                            usiVerificationCode.setInputState(1);
                        }
                    }
                }
                break;
        }
    }
}
