package com.ugreen.iot.ui.user;

import F9.C0201d;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.AbstractC1141j;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.data.User;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.dev.C1571j;
import com.ugreen.iot.utils.ResultCodeUtil$InputErrorType;
import com.ugreen.iot.utils.ResultCodeUtil$PasswordErrorUsage;
import com.ugreen.iot.viewModel.C1617f0;
import com.ugreen.iot.viewModel.C1626k;
import com.ugreen.uikit.widget.UButton;
import com.ugreen.uikit.widget.UStateInputView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/user/ChangePasswordActivity;", "Lcom/ugreen/iot/base/k;", "LF9/d;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChangePasswordActivity extends com.ugreen.iot.base.k {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f28864s = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final I2.b f28865n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final I2.b f28866o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CountDownTimer f28867p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f28868q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f28869r;

    public ChangePasswordActivity() {
        super(1);
        com.ugreen.iot.ui.fragment.datamanager.j jVar = new com.ugreen.iot.ui.fragment.datamanager.j(6);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar = null;
        this.f28865n = new I2.b(lVar.b(C1617f0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.ChangePasswordActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, jVar, new p051dc.a() { // from class: com.ugreen.iot.ui.user.ChangePasswordActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar2 = aVar;
                return (aVar2 == null || (cVar = (C0.c) aVar2.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cVar;
            }
        });
        this.f28866o = new I2.b(lVar.b(C1626k.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.ChangePasswordActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.ChangePasswordActivity$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.k0 invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.ChangePasswordActivity$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar2 = aVar;
                return (aVar2 == null || (cVar = (C0.c) aVar2.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cVar;
            }
        });
    }

    public static void H(UStateInputView uStateInputView) {
        uStateInputView.setErrorText(null);
        if (uStateInputView.getInputState() == 1) {
            uStateInputView.setInputState(0);
        }
    }

    @Override // com.ugreen.iot.base.o
    public final void D(Bundle bundle) {
        setTitle(getString(R.string.change_password));
        if (Build.VERSION.SDK_INT >= 35) {
            ((C0201d) B()).f1893d.getEditText().setLocalePreferredLineHeightForMinimumUsed(false);
            ((C0201d) B()).f1894e.getEditText().setLocalePreferredLineHeightForMinimumUsed(false);
        }
        C1626k c1626kI = I();
        long jCurrentTimeMillis = c1626kI.i() == 0 ? 0L : c1626kI.c - (System.currentTimeMillis() - c1626kI.i());
        if (jCurrentTimeMillis > 0) {
            CountDownTimer countDownTimer = this.f28867p;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.f28867p = new CountDownTimerC1592l(jCurrentTimeMillis, this, 1).start();
        } else if (I().i() > 0) {
            ((C0201d) B()).f1893d.setRightText(getString(R.string.resend_verification_code));
            ((C0201d) B()).f1893d.setRightTextDisabled(false);
        }
        UStateInputView uStateInputView = ((C0201d) B()).f1893d;
        String str = (String) I().f29242b.b("key_code_text");
        if (str == null) {
            str = "";
        }
        uStateInputView.setText(str);
        UStateInputView uStateInputView2 = ((C0201d) B()).f1894e;
        String str2 = (String) I().f29242b.b("key_password_text");
        if (str2 == null) {
            str2 = "";
        }
        uStateInputView2.setText(str2);
        Boolean bool = (Boolean) I().f29242b.b("key_is_show_password");
        if (bool != null ? bool.booleanValue() : false) {
            ((C0201d) B()).f1894e.setPasswordHide(false);
            ((C0201d) B()).f1894e.setRightIconRes(R.drawable.ic_uikit_visible_true);
        } else {
            ((C0201d) B()).f1894e.setPasswordHide(true);
            ((C0201d) B()).f1894e.setRightIconRes(R.drawable.ic_uikit_visible_false);
        }
        MMKV mmkv = this.f28352b;
        this.f28868q = mmkv.j("account", "");
        mmkv.j("userId", "");
        String strJ = mmkv.j("countryId", "");
        this.f28869r = strJ;
        this.c = strJ != null ? strJ : "";
        ((C0201d) B()).c.setText(getString(R.string.send_verification_code_to) + this.f28868q);
        I2.b bVar = this.f28865n;
        final int i3 = 2;
        ((C1617f0) bVar.getValue()).f29223q.e(this, new C1571j(new Function1(this) { // from class: com.ugreen.iot.ui.user.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ChangePasswordActivity f29030b;

            {
                this.f29030b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String string;
                int i10 = i3;
                kotlin.m mVar = kotlin.m.f33901a;
                ChangePasswordActivity changePasswordActivity = this.f29030b;
                switch (i10) {
                    case 0:
                        CharSequence charSequence = (CharSequence) obj;
                        int i11 = ChangePasswordActivity.f28864s;
                        C1626k c1626kI2 = changePasswordActivity.I();
                        string = charSequence != null ? charSequence.toString() : null;
                        c1626kI2.f29242b.d(string != null ? string : "", "key_password_text");
                        ChangePasswordActivity.H(((C0201d) changePasswordActivity.B()).f1894e);
                        return mVar;
                    case 1:
                        CharSequence charSequence2 = (CharSequence) obj;
                        int i12 = ChangePasswordActivity.f28864s;
                        C1626k c1626kI3 = changePasswordActivity.I();
                        string = charSequence2 != null ? charSequence2.toString() : null;
                        c1626kI3.f29242b.d(string != null ? string : "", "key_code_text");
                        ChangePasswordActivity.H(((C0201d) changePasswordActivity.B()).f1893d);
                        return mVar;
                    case 2:
                        HttpResult httpResult = (HttpResult) obj;
                        int i13 = ChangePasswordActivity.f28864s;
                        if (httpResult instanceof HttpResult.Success) {
                            HttpResult.Success success = (HttpResult.Success) httpResult;
                            if (((BaseResponse) success.getData()).getCode() == 100000) {
                                String string2 = changePasswordActivity.getString(R.string.successfully_sent_verification_code);
                                kotlin.jvm.internal.h.f(string2, "getString(...)");
                                changePasswordActivity.runOnUiThread(new com.ugreen.iot.base.e(changePasswordActivity, string2, 1));
                                changePasswordActivity.I().f29242b.d(Long.valueOf(System.currentTimeMillis()), "key_code_sent_at_ms");
                                long j = changePasswordActivity.I().c;
                                CountDownTimer countDownTimer2 = changePasswordActivity.f28867p;
                                if (countDownTimer2 != null) {
                                    countDownTimer2.cancel();
                                }
                                changePasswordActivity.f28867p = new CountDownTimerC1592l(j, changePasswordActivity, 1).start();
                            } else if (!changePasswordActivity.J(((BaseResponse) success.getData()).getCode())) {
                                if (com.ugreen.iot.utils.b.c(((BaseResponse) success.getData()).getCode()) != 0) {
                                    String string3 = changePasswordActivity.getString(com.ugreen.iot.utils.b.c(((BaseResponse) success.getData()).getCode()));
                                    kotlin.jvm.internal.h.f(string3, "getString(...)");
                                    changePasswordActivity.u(string3);
                                } else {
                                    changePasswordActivity.u(((BaseResponse) success.getData()).getMsg());
                                }
                            }
                        } else {
                            if (!(httpResult instanceof HttpResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String string4 = changePasswordActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string4, "getString(...)");
                            changePasswordActivity.u(string4);
                        }
                        return mVar;
                    default:
                        HttpResult httpResult2 = (HttpResult) obj;
                        int i14 = ChangePasswordActivity.f28864s;
                        if (httpResult2 instanceof HttpResult.Success) {
                            HttpResult.Success success2 = (HttpResult.Success) httpResult2;
                            if (((BaseResponse) success2.getData()).getData() != null && ((BaseResponse) success2.getData()).getCode() == 100000) {
                                String string5 = changePasswordActivity.getString(R.string.reset_password_success);
                                MMKV mmkv2 = changePasswordActivity.f28352b;
                                kotlin.jvm.internal.h.f(string5, "getString(...)");
                                changePasswordActivity.runOnUiThread(new com.ugreen.iot.base.e(changePasswordActivity, string5, 1));
                                User user = (User) ((BaseResponse) success2.getData()).getData();
                                mmkv2.m("token", user != null ? user.getToken() : null);
                                User user2 = (User) ((BaseResponse) success2.getData()).getData();
                                mmkv2.m("refreshToken", user2 != null ? user2.getRefreshToken() : null);
                                changePasswordActivity.finish();
                            } else if (!changePasswordActivity.J(((BaseResponse) success2.getData()).getCode())) {
                                if (com.ugreen.iot.utils.b.c(((BaseResponse) success2.getData()).getCode()) != 0) {
                                    String string6 = changePasswordActivity.getString(com.ugreen.iot.utils.b.c(((BaseResponse) success2.getData()).getCode()));
                                    kotlin.jvm.internal.h.f(string6, "getString(...)");
                                    changePasswordActivity.u(string6);
                                } else {
                                    changePasswordActivity.u(((BaseResponse) success2.getData()).getMsg());
                                }
                            }
                        } else {
                            if (!(httpResult2 instanceof HttpResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String string7 = changePasswordActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string7, "getString(...)");
                            changePasswordActivity.u(string7);
                        }
                        return mVar;
                }
            }
        }, 4));
        final int i10 = 3;
        ((C1617f0) bVar.getValue()).f29217i.e(this, new C1571j(new Function1(this) { // from class: com.ugreen.iot.ui.user.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ChangePasswordActivity f29030b;

            {
                this.f29030b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String string;
                int i11 = i10;
                kotlin.m mVar = kotlin.m.f33901a;
                ChangePasswordActivity changePasswordActivity = this.f29030b;
                switch (i11) {
                    case 0:
                        CharSequence charSequence = (CharSequence) obj;
                        int i12 = ChangePasswordActivity.f28864s;
                        C1626k c1626kI2 = changePasswordActivity.I();
                        string = charSequence != null ? charSequence.toString() : null;
                        c1626kI2.f29242b.d(string != null ? string : "", "key_password_text");
                        ChangePasswordActivity.H(((C0201d) changePasswordActivity.B()).f1894e);
                        return mVar;
                    case 1:
                        CharSequence charSequence2 = (CharSequence) obj;
                        int i13 = ChangePasswordActivity.f28864s;
                        C1626k c1626kI3 = changePasswordActivity.I();
                        string = charSequence2 != null ? charSequence2.toString() : null;
                        c1626kI3.f29242b.d(string != null ? string : "", "key_code_text");
                        ChangePasswordActivity.H(((C0201d) changePasswordActivity.B()).f1893d);
                        return mVar;
                    case 2:
                        HttpResult httpResult = (HttpResult) obj;
                        int i14 = ChangePasswordActivity.f28864s;
                        if (httpResult instanceof HttpResult.Success) {
                            HttpResult.Success success = (HttpResult.Success) httpResult;
                            if (((BaseResponse) success.getData()).getCode() == 100000) {
                                String string2 = changePasswordActivity.getString(R.string.successfully_sent_verification_code);
                                kotlin.jvm.internal.h.f(string2, "getString(...)");
                                changePasswordActivity.runOnUiThread(new com.ugreen.iot.base.e(changePasswordActivity, string2, 1));
                                changePasswordActivity.I().f29242b.d(Long.valueOf(System.currentTimeMillis()), "key_code_sent_at_ms");
                                long j = changePasswordActivity.I().c;
                                CountDownTimer countDownTimer2 = changePasswordActivity.f28867p;
                                if (countDownTimer2 != null) {
                                    countDownTimer2.cancel();
                                }
                                changePasswordActivity.f28867p = new CountDownTimerC1592l(j, changePasswordActivity, 1).start();
                            } else if (!changePasswordActivity.J(((BaseResponse) success.getData()).getCode())) {
                                if (com.ugreen.iot.utils.b.c(((BaseResponse) success.getData()).getCode()) != 0) {
                                    String string3 = changePasswordActivity.getString(com.ugreen.iot.utils.b.c(((BaseResponse) success.getData()).getCode()));
                                    kotlin.jvm.internal.h.f(string3, "getString(...)");
                                    changePasswordActivity.u(string3);
                                } else {
                                    changePasswordActivity.u(((BaseResponse) success.getData()).getMsg());
                                }
                            }
                        } else {
                            if (!(httpResult instanceof HttpResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String string4 = changePasswordActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string4, "getString(...)");
                            changePasswordActivity.u(string4);
                        }
                        return mVar;
                    default:
                        HttpResult httpResult2 = (HttpResult) obj;
                        int i15 = ChangePasswordActivity.f28864s;
                        if (httpResult2 instanceof HttpResult.Success) {
                            HttpResult.Success success2 = (HttpResult.Success) httpResult2;
                            if (((BaseResponse) success2.getData()).getData() != null && ((BaseResponse) success2.getData()).getCode() == 100000) {
                                String string5 = changePasswordActivity.getString(R.string.reset_password_success);
                                MMKV mmkv2 = changePasswordActivity.f28352b;
                                kotlin.jvm.internal.h.f(string5, "getString(...)");
                                changePasswordActivity.runOnUiThread(new com.ugreen.iot.base.e(changePasswordActivity, string5, 1));
                                User user = (User) ((BaseResponse) success2.getData()).getData();
                                mmkv2.m("token", user != null ? user.getToken() : null);
                                User user2 = (User) ((BaseResponse) success2.getData()).getData();
                                mmkv2.m("refreshToken", user2 != null ? user2.getRefreshToken() : null);
                                changePasswordActivity.finish();
                            } else if (!changePasswordActivity.J(((BaseResponse) success2.getData()).getCode())) {
                                if (com.ugreen.iot.utils.b.c(((BaseResponse) success2.getData()).getCode()) != 0) {
                                    String string6 = changePasswordActivity.getString(com.ugreen.iot.utils.b.c(((BaseResponse) success2.getData()).getCode()));
                                    kotlin.jvm.internal.h.f(string6, "getString(...)");
                                    changePasswordActivity.u(string6);
                                } else {
                                    changePasswordActivity.u(((BaseResponse) success2.getData()).getMsg());
                                }
                            }
                        } else {
                            if (!(httpResult2 instanceof HttpResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String string7 = changePasswordActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string7, "getString(...)");
                            changePasswordActivity.u(string7);
                        }
                        return mVar;
                }
            }
        }, 4));
        final int i11 = 0;
        ((C0201d) B()).f1893d.setOnRightTextClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ChangePasswordActivity f29026b;

            {
                this.f29026b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = i11;
                ChangePasswordActivity changePasswordActivity = this.f29026b;
                switch (i12) {
                    case 0:
                        String str3 = changePasswordActivity.f28868q;
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (!kotlin.text.q.N0(str3)) {
                            C1617f0 c1617f0 = (C1617f0) changePasswordActivity.f28865n.getValue();
                            String str4 = changePasswordActivity.c;
                            String str5 = changePasswordActivity.f28868q;
                            c1617f0.D(str4, str5 != null ? str5 : "");
                        } else {
                            String string = changePasswordActivity.getString(R.string.account_cannot_be_empty);
                            kotlin.jvm.internal.h.f(string, "getString(...)");
                            changePasswordActivity.u(string);
                        }
                        break;
                    case 1:
                        int i13 = ChangePasswordActivity.f28864s;
                        String strM = AbstractC1141j.m(((C0201d) changePasswordActivity.B()).f1894e);
                        String strM2 = AbstractC1141j.m(((C0201d) changePasswordActivity.B()).f1893d);
                        ChangePasswordActivity.H(((C0201d) changePasswordActivity.B()).f1893d);
                        ChangePasswordActivity.H(((C0201d) changePasswordActivity.B()).f1894e);
                        if (!kotlin.text.q.N0(changePasswordActivity.c)) {
                            String str6 = changePasswordActivity.f28869r;
                            if (!kotlin.text.q.N0(str6 != null ? str6 : "")) {
                                if (!kotlin.text.q.N0(strM2)) {
                                    int length = strM2.length();
                                    if (4 > length || length >= 9) {
                                        UStateInputView uStateInputView3 = ((C0201d) changePasswordActivity.B()).f1893d;
                                        String string2 = changePasswordActivity.getString(R.string.login_error_invalid_verification_code);
                                        kotlin.jvm.internal.h.f(string2, "getString(...)");
                                        uStateInputView3.setErrorText(string2);
                                        uStateInputView3.setInputState(1);
                                    } else if (kotlin.text.q.N0(strM)) {
                                        UStateInputView uStateInputView4 = ((C0201d) changePasswordActivity.B()).f1894e;
                                        String string3 = changePasswordActivity.getString(R.string.password_empty);
                                        kotlin.jvm.internal.h.f(string3, "getString(...)");
                                        uStateInputView4.setErrorText(string3);
                                        uStateInputView4.setInputState(1);
                                    } else if (!F0.a.K(strM)) {
                                        UStateInputView uStateInputView5 = ((C0201d) changePasswordActivity.B()).f1894e;
                                        String string4 = changePasswordActivity.getString(R.string.password_requirements);
                                        kotlin.jvm.internal.h.f(string4, "getString(...)");
                                        uStateInputView5.setErrorText(string4);
                                        uStateInputView5.setInputState(1);
                                    } else {
                                        ((C1617f0) changePasswordActivity.f28865n.getValue()).v(changePasswordActivity.c, strM2, strM);
                                    }
                                } else {
                                    UStateInputView uStateInputView6 = ((C0201d) changePasswordActivity.B()).f1893d;
                                    String string5 = changePasswordActivity.getString(R.string.verification_code_empty);
                                    kotlin.jvm.internal.h.f(string5, "getString(...)");
                                    uStateInputView6.setErrorText(string5);
                                    uStateInputView6.setInputState(1);
                                }
                            }
                        }
                        String string6 = changePasswordActivity.getString(R.string.please_select_country);
                        kotlin.jvm.internal.h.f(string6, "getString(...)");
                        changePasswordActivity.u(string6);
                        break;
                    default:
                        int i14 = ChangePasswordActivity.f28864s;
                        Boolean bool2 = (Boolean) changePasswordActivity.I().f29242b.b("key_is_show_password");
                        if (bool2 != null ? bool2.booleanValue() : false) {
                            ((C0201d) changePasswordActivity.B()).f1894e.setPasswordHide(true);
                            ((C0201d) changePasswordActivity.B()).f1894e.setRightIconRes(R.drawable.ic_uikit_visible_false);
                        } else {
                            ((C0201d) changePasswordActivity.B()).f1894e.setPasswordHide(false);
                            ((C0201d) changePasswordActivity.B()).f1894e.setRightIconRes(R.drawable.ic_uikit_visible_true);
                        }
                        C1626k c1626kI2 = changePasswordActivity.I();
                        Boolean bool3 = (Boolean) changePasswordActivity.I().f29242b.b("key_is_show_password");
                        c1626kI2.f29242b.d(Boolean.valueOf(!(bool3 != null ? bool3.booleanValue() : false)), "key_is_show_password");
                        break;
                }
            }
        });
        final int i12 = 1;
        ((C0201d) B()).f1892b.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ChangePasswordActivity f29026b;

            {
                this.f29026b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i13 = i12;
                ChangePasswordActivity changePasswordActivity = this.f29026b;
                switch (i13) {
                    case 0:
                        String str3 = changePasswordActivity.f28868q;
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (!kotlin.text.q.N0(str3)) {
                            C1617f0 c1617f0 = (C1617f0) changePasswordActivity.f28865n.getValue();
                            String str4 = changePasswordActivity.c;
                            String str5 = changePasswordActivity.f28868q;
                            c1617f0.D(str4, str5 != null ? str5 : "");
                        } else {
                            String string = changePasswordActivity.getString(R.string.account_cannot_be_empty);
                            kotlin.jvm.internal.h.f(string, "getString(...)");
                            changePasswordActivity.u(string);
                        }
                        break;
                    case 1:
                        int i14 = ChangePasswordActivity.f28864s;
                        String strM = AbstractC1141j.m(((C0201d) changePasswordActivity.B()).f1894e);
                        String strM2 = AbstractC1141j.m(((C0201d) changePasswordActivity.B()).f1893d);
                        ChangePasswordActivity.H(((C0201d) changePasswordActivity.B()).f1893d);
                        ChangePasswordActivity.H(((C0201d) changePasswordActivity.B()).f1894e);
                        if (!kotlin.text.q.N0(changePasswordActivity.c)) {
                            String str6 = changePasswordActivity.f28869r;
                            if (!kotlin.text.q.N0(str6 != null ? str6 : "")) {
                                if (!kotlin.text.q.N0(strM2)) {
                                    int length = strM2.length();
                                    if (4 > length || length >= 9) {
                                        UStateInputView uStateInputView3 = ((C0201d) changePasswordActivity.B()).f1893d;
                                        String string2 = changePasswordActivity.getString(R.string.login_error_invalid_verification_code);
                                        kotlin.jvm.internal.h.f(string2, "getString(...)");
                                        uStateInputView3.setErrorText(string2);
                                        uStateInputView3.setInputState(1);
                                    } else if (kotlin.text.q.N0(strM)) {
                                        UStateInputView uStateInputView4 = ((C0201d) changePasswordActivity.B()).f1894e;
                                        String string3 = changePasswordActivity.getString(R.string.password_empty);
                                        kotlin.jvm.internal.h.f(string3, "getString(...)");
                                        uStateInputView4.setErrorText(string3);
                                        uStateInputView4.setInputState(1);
                                    } else if (!F0.a.K(strM)) {
                                        UStateInputView uStateInputView5 = ((C0201d) changePasswordActivity.B()).f1894e;
                                        String string4 = changePasswordActivity.getString(R.string.password_requirements);
                                        kotlin.jvm.internal.h.f(string4, "getString(...)");
                                        uStateInputView5.setErrorText(string4);
                                        uStateInputView5.setInputState(1);
                                    } else {
                                        ((C1617f0) changePasswordActivity.f28865n.getValue()).v(changePasswordActivity.c, strM2, strM);
                                    }
                                } else {
                                    UStateInputView uStateInputView6 = ((C0201d) changePasswordActivity.B()).f1893d;
                                    String string5 = changePasswordActivity.getString(R.string.verification_code_empty);
                                    kotlin.jvm.internal.h.f(string5, "getString(...)");
                                    uStateInputView6.setErrorText(string5);
                                    uStateInputView6.setInputState(1);
                                }
                            }
                        }
                        String string6 = changePasswordActivity.getString(R.string.please_select_country);
                        kotlin.jvm.internal.h.f(string6, "getString(...)");
                        changePasswordActivity.u(string6);
                        break;
                    default:
                        int i15 = ChangePasswordActivity.f28864s;
                        Boolean bool2 = (Boolean) changePasswordActivity.I().f29242b.b("key_is_show_password");
                        if (bool2 != null ? bool2.booleanValue() : false) {
                            ((C0201d) changePasswordActivity.B()).f1894e.setPasswordHide(true);
                            ((C0201d) changePasswordActivity.B()).f1894e.setRightIconRes(R.drawable.ic_uikit_visible_false);
                        } else {
                            ((C0201d) changePasswordActivity.B()).f1894e.setPasswordHide(false);
                            ((C0201d) changePasswordActivity.B()).f1894e.setRightIconRes(R.drawable.ic_uikit_visible_true);
                        }
                        C1626k c1626kI2 = changePasswordActivity.I();
                        Boolean bool3 = (Boolean) changePasswordActivity.I().f29242b.b("key_is_show_password");
                        c1626kI2.f29242b.d(Boolean.valueOf(!(bool3 != null ? bool3.booleanValue() : false)), "key_is_show_password");
                        break;
                }
            }
        });
        final int i13 = 2;
        ((C0201d) B()).f1894e.setOnRightIconClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ChangePasswordActivity f29026b;

            {
                this.f29026b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i13;
                ChangePasswordActivity changePasswordActivity = this.f29026b;
                switch (i14) {
                    case 0:
                        String str3 = changePasswordActivity.f28868q;
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (!kotlin.text.q.N0(str3)) {
                            C1617f0 c1617f0 = (C1617f0) changePasswordActivity.f28865n.getValue();
                            String str4 = changePasswordActivity.c;
                            String str5 = changePasswordActivity.f28868q;
                            c1617f0.D(str4, str5 != null ? str5 : "");
                        } else {
                            String string = changePasswordActivity.getString(R.string.account_cannot_be_empty);
                            kotlin.jvm.internal.h.f(string, "getString(...)");
                            changePasswordActivity.u(string);
                        }
                        break;
                    case 1:
                        int i15 = ChangePasswordActivity.f28864s;
                        String strM = AbstractC1141j.m(((C0201d) changePasswordActivity.B()).f1894e);
                        String strM2 = AbstractC1141j.m(((C0201d) changePasswordActivity.B()).f1893d);
                        ChangePasswordActivity.H(((C0201d) changePasswordActivity.B()).f1893d);
                        ChangePasswordActivity.H(((C0201d) changePasswordActivity.B()).f1894e);
                        if (!kotlin.text.q.N0(changePasswordActivity.c)) {
                            String str6 = changePasswordActivity.f28869r;
                            if (!kotlin.text.q.N0(str6 != null ? str6 : "")) {
                                if (!kotlin.text.q.N0(strM2)) {
                                    int length = strM2.length();
                                    if (4 > length || length >= 9) {
                                        UStateInputView uStateInputView3 = ((C0201d) changePasswordActivity.B()).f1893d;
                                        String string2 = changePasswordActivity.getString(R.string.login_error_invalid_verification_code);
                                        kotlin.jvm.internal.h.f(string2, "getString(...)");
                                        uStateInputView3.setErrorText(string2);
                                        uStateInputView3.setInputState(1);
                                    } else if (kotlin.text.q.N0(strM)) {
                                        UStateInputView uStateInputView4 = ((C0201d) changePasswordActivity.B()).f1894e;
                                        String string3 = changePasswordActivity.getString(R.string.password_empty);
                                        kotlin.jvm.internal.h.f(string3, "getString(...)");
                                        uStateInputView4.setErrorText(string3);
                                        uStateInputView4.setInputState(1);
                                    } else if (!F0.a.K(strM)) {
                                        UStateInputView uStateInputView5 = ((C0201d) changePasswordActivity.B()).f1894e;
                                        String string4 = changePasswordActivity.getString(R.string.password_requirements);
                                        kotlin.jvm.internal.h.f(string4, "getString(...)");
                                        uStateInputView5.setErrorText(string4);
                                        uStateInputView5.setInputState(1);
                                    } else {
                                        ((C1617f0) changePasswordActivity.f28865n.getValue()).v(changePasswordActivity.c, strM2, strM);
                                    }
                                } else {
                                    UStateInputView uStateInputView6 = ((C0201d) changePasswordActivity.B()).f1893d;
                                    String string5 = changePasswordActivity.getString(R.string.verification_code_empty);
                                    kotlin.jvm.internal.h.f(string5, "getString(...)");
                                    uStateInputView6.setErrorText(string5);
                                    uStateInputView6.setInputState(1);
                                }
                            }
                        }
                        String string6 = changePasswordActivity.getString(R.string.please_select_country);
                        kotlin.jvm.internal.h.f(string6, "getString(...)");
                        changePasswordActivity.u(string6);
                        break;
                    default:
                        int i16 = ChangePasswordActivity.f28864s;
                        Boolean bool2 = (Boolean) changePasswordActivity.I().f29242b.b("key_is_show_password");
                        if (bool2 != null ? bool2.booleanValue() : false) {
                            ((C0201d) changePasswordActivity.B()).f1894e.setPasswordHide(true);
                            ((C0201d) changePasswordActivity.B()).f1894e.setRightIconRes(R.drawable.ic_uikit_visible_false);
                        } else {
                            ((C0201d) changePasswordActivity.B()).f1894e.setPasswordHide(false);
                            ((C0201d) changePasswordActivity.B()).f1894e.setRightIconRes(R.drawable.ic_uikit_visible_true);
                        }
                        C1626k c1626kI2 = changePasswordActivity.I();
                        Boolean bool3 = (Boolean) changePasswordActivity.I().f29242b.b("key_is_show_password");
                        c1626kI2.f29242b.d(Boolean.valueOf(!(bool3 != null ? bool3.booleanValue() : false)), "key_is_show_password");
                        break;
                }
            }
        });
        final int i14 = 0;
        ((C0201d) B()).f1894e.setOnTextChangedListener(new Function1(this) { // from class: com.ugreen.iot.ui.user.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ChangePasswordActivity f29030b;

            {
                this.f29030b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String string;
                int i15 = i14;
                kotlin.m mVar = kotlin.m.f33901a;
                ChangePasswordActivity changePasswordActivity = this.f29030b;
                switch (i15) {
                    case 0:
                        CharSequence charSequence = (CharSequence) obj;
                        int i16 = ChangePasswordActivity.f28864s;
                        C1626k c1626kI2 = changePasswordActivity.I();
                        string = charSequence != null ? charSequence.toString() : null;
                        c1626kI2.f29242b.d(string != null ? string : "", "key_password_text");
                        ChangePasswordActivity.H(((C0201d) changePasswordActivity.B()).f1894e);
                        return mVar;
                    case 1:
                        CharSequence charSequence2 = (CharSequence) obj;
                        int i17 = ChangePasswordActivity.f28864s;
                        C1626k c1626kI3 = changePasswordActivity.I();
                        string = charSequence2 != null ? charSequence2.toString() : null;
                        c1626kI3.f29242b.d(string != null ? string : "", "key_code_text");
                        ChangePasswordActivity.H(((C0201d) changePasswordActivity.B()).f1893d);
                        return mVar;
                    case 2:
                        HttpResult httpResult = (HttpResult) obj;
                        int i18 = ChangePasswordActivity.f28864s;
                        if (httpResult instanceof HttpResult.Success) {
                            HttpResult.Success success = (HttpResult.Success) httpResult;
                            if (((BaseResponse) success.getData()).getCode() == 100000) {
                                String string2 = changePasswordActivity.getString(R.string.successfully_sent_verification_code);
                                kotlin.jvm.internal.h.f(string2, "getString(...)");
                                changePasswordActivity.runOnUiThread(new com.ugreen.iot.base.e(changePasswordActivity, string2, 1));
                                changePasswordActivity.I().f29242b.d(Long.valueOf(System.currentTimeMillis()), "key_code_sent_at_ms");
                                long j = changePasswordActivity.I().c;
                                CountDownTimer countDownTimer2 = changePasswordActivity.f28867p;
                                if (countDownTimer2 != null) {
                                    countDownTimer2.cancel();
                                }
                                changePasswordActivity.f28867p = new CountDownTimerC1592l(j, changePasswordActivity, 1).start();
                            } else if (!changePasswordActivity.J(((BaseResponse) success.getData()).getCode())) {
                                if (com.ugreen.iot.utils.b.c(((BaseResponse) success.getData()).getCode()) != 0) {
                                    String string3 = changePasswordActivity.getString(com.ugreen.iot.utils.b.c(((BaseResponse) success.getData()).getCode()));
                                    kotlin.jvm.internal.h.f(string3, "getString(...)");
                                    changePasswordActivity.u(string3);
                                } else {
                                    changePasswordActivity.u(((BaseResponse) success.getData()).getMsg());
                                }
                            }
                        } else {
                            if (!(httpResult instanceof HttpResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String string4 = changePasswordActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string4, "getString(...)");
                            changePasswordActivity.u(string4);
                        }
                        return mVar;
                    default:
                        HttpResult httpResult2 = (HttpResult) obj;
                        int i19 = ChangePasswordActivity.f28864s;
                        if (httpResult2 instanceof HttpResult.Success) {
                            HttpResult.Success success2 = (HttpResult.Success) httpResult2;
                            if (((BaseResponse) success2.getData()).getData() != null && ((BaseResponse) success2.getData()).getCode() == 100000) {
                                String string5 = changePasswordActivity.getString(R.string.reset_password_success);
                                MMKV mmkv2 = changePasswordActivity.f28352b;
                                kotlin.jvm.internal.h.f(string5, "getString(...)");
                                changePasswordActivity.runOnUiThread(new com.ugreen.iot.base.e(changePasswordActivity, string5, 1));
                                User user = (User) ((BaseResponse) success2.getData()).getData();
                                mmkv2.m("token", user != null ? user.getToken() : null);
                                User user2 = (User) ((BaseResponse) success2.getData()).getData();
                                mmkv2.m("refreshToken", user2 != null ? user2.getRefreshToken() : null);
                                changePasswordActivity.finish();
                            } else if (!changePasswordActivity.J(((BaseResponse) success2.getData()).getCode())) {
                                if (com.ugreen.iot.utils.b.c(((BaseResponse) success2.getData()).getCode()) != 0) {
                                    String string6 = changePasswordActivity.getString(com.ugreen.iot.utils.b.c(((BaseResponse) success2.getData()).getCode()));
                                    kotlin.jvm.internal.h.f(string6, "getString(...)");
                                    changePasswordActivity.u(string6);
                                } else {
                                    changePasswordActivity.u(((BaseResponse) success2.getData()).getMsg());
                                }
                            }
                        } else {
                            if (!(httpResult2 instanceof HttpResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String string7 = changePasswordActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string7, "getString(...)");
                            changePasswordActivity.u(string7);
                        }
                        return mVar;
                }
            }
        });
        final int i15 = 1;
        ((C0201d) B()).f1893d.setOnTextChangedListener(new Function1(this) { // from class: com.ugreen.iot.ui.user.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ChangePasswordActivity f29030b;

            {
                this.f29030b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String string;
                int i16 = i15;
                kotlin.m mVar = kotlin.m.f33901a;
                ChangePasswordActivity changePasswordActivity = this.f29030b;
                switch (i16) {
                    case 0:
                        CharSequence charSequence = (CharSequence) obj;
                        int i17 = ChangePasswordActivity.f28864s;
                        C1626k c1626kI2 = changePasswordActivity.I();
                        string = charSequence != null ? charSequence.toString() : null;
                        c1626kI2.f29242b.d(string != null ? string : "", "key_password_text");
                        ChangePasswordActivity.H(((C0201d) changePasswordActivity.B()).f1894e);
                        return mVar;
                    case 1:
                        CharSequence charSequence2 = (CharSequence) obj;
                        int i18 = ChangePasswordActivity.f28864s;
                        C1626k c1626kI3 = changePasswordActivity.I();
                        string = charSequence2 != null ? charSequence2.toString() : null;
                        c1626kI3.f29242b.d(string != null ? string : "", "key_code_text");
                        ChangePasswordActivity.H(((C0201d) changePasswordActivity.B()).f1893d);
                        return mVar;
                    case 2:
                        HttpResult httpResult = (HttpResult) obj;
                        int i19 = ChangePasswordActivity.f28864s;
                        if (httpResult instanceof HttpResult.Success) {
                            HttpResult.Success success = (HttpResult.Success) httpResult;
                            if (((BaseResponse) success.getData()).getCode() == 100000) {
                                String string2 = changePasswordActivity.getString(R.string.successfully_sent_verification_code);
                                kotlin.jvm.internal.h.f(string2, "getString(...)");
                                changePasswordActivity.runOnUiThread(new com.ugreen.iot.base.e(changePasswordActivity, string2, 1));
                                changePasswordActivity.I().f29242b.d(Long.valueOf(System.currentTimeMillis()), "key_code_sent_at_ms");
                                long j = changePasswordActivity.I().c;
                                CountDownTimer countDownTimer2 = changePasswordActivity.f28867p;
                                if (countDownTimer2 != null) {
                                    countDownTimer2.cancel();
                                }
                                changePasswordActivity.f28867p = new CountDownTimerC1592l(j, changePasswordActivity, 1).start();
                            } else if (!changePasswordActivity.J(((BaseResponse) success.getData()).getCode())) {
                                if (com.ugreen.iot.utils.b.c(((BaseResponse) success.getData()).getCode()) != 0) {
                                    String string3 = changePasswordActivity.getString(com.ugreen.iot.utils.b.c(((BaseResponse) success.getData()).getCode()));
                                    kotlin.jvm.internal.h.f(string3, "getString(...)");
                                    changePasswordActivity.u(string3);
                                } else {
                                    changePasswordActivity.u(((BaseResponse) success.getData()).getMsg());
                                }
                            }
                        } else {
                            if (!(httpResult instanceof HttpResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String string4 = changePasswordActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string4, "getString(...)");
                            changePasswordActivity.u(string4);
                        }
                        return mVar;
                    default:
                        HttpResult httpResult2 = (HttpResult) obj;
                        int i110 = ChangePasswordActivity.f28864s;
                        if (httpResult2 instanceof HttpResult.Success) {
                            HttpResult.Success success2 = (HttpResult.Success) httpResult2;
                            if (((BaseResponse) success2.getData()).getData() != null && ((BaseResponse) success2.getData()).getCode() == 100000) {
                                String string5 = changePasswordActivity.getString(R.string.reset_password_success);
                                MMKV mmkv2 = changePasswordActivity.f28352b;
                                kotlin.jvm.internal.h.f(string5, "getString(...)");
                                changePasswordActivity.runOnUiThread(new com.ugreen.iot.base.e(changePasswordActivity, string5, 1));
                                User user = (User) ((BaseResponse) success2.getData()).getData();
                                mmkv2.m("token", user != null ? user.getToken() : null);
                                User user2 = (User) ((BaseResponse) success2.getData()).getData();
                                mmkv2.m("refreshToken", user2 != null ? user2.getRefreshToken() : null);
                                changePasswordActivity.finish();
                            } else if (!changePasswordActivity.J(((BaseResponse) success2.getData()).getCode())) {
                                if (com.ugreen.iot.utils.b.c(((BaseResponse) success2.getData()).getCode()) != 0) {
                                    String string6 = changePasswordActivity.getString(com.ugreen.iot.utils.b.c(((BaseResponse) success2.getData()).getCode()));
                                    kotlin.jvm.internal.h.f(string6, "getString(...)");
                                    changePasswordActivity.u(string6);
                                } else {
                                    changePasswordActivity.u(((BaseResponse) success2.getData()).getMsg());
                                }
                            }
                        } else {
                            if (!(httpResult2 instanceof HttpResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String string7 = changePasswordActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string7, "getString(...)");
                            changePasswordActivity.u(string7);
                        }
                        return mVar;
                }
            }
        });
        ((C0201d) B()).f1893d.getEditText().setOnFocusChangeListener(new ViewOnFocusChangeListenerC1595o(this, 0));
        ((C0201d) B()).f1894e.getEditText().setOnFocusChangeListener(new ViewOnFocusChangeListenerC1595o(this, 1));
    }

    public final C1626k I() {
        return (C1626k) this.f28866o.getValue();
    }

    public final boolean J(int i3) {
        ResultCodeUtil$InputErrorType resultCodeUtil$InputErrorTypeF = com.ugreen.iot.utils.b.f(i3);
        int i10 = resultCodeUtil$InputErrorTypeF == null ? -1 : AbstractC1596p.f29036a[resultCodeUtil$InputErrorTypeF.ordinal()];
        if (i10 == -1) {
            return false;
        }
        if (i10 == 1) {
            UStateInputView uStateInputView = ((C0201d) B()).f1894e;
            String string = getString(com.ugreen.iot.utils.b.e(i3, ResultCodeUtil$PasswordErrorUsage.NEW_PASSWORD));
            kotlin.jvm.internal.h.f(string, "getString(...)");
            uStateInputView.setErrorText(string);
            uStateInputView.setInputState(1);
            return true;
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        UStateInputView uStateInputView2 = ((C0201d) B()).f1893d;
        String string2 = getString(com.ugreen.iot.utils.b.e(i3, ResultCodeUtil$PasswordErrorUsage.LOGIN));
        kotlin.jvm.internal.h.f(string2, "getString(...)");
        uStateInputView2.setErrorText(string2);
        uStateInputView2.setInputState(1);
        return true;
    }

    @Override // com.ugreen.iot.base.k, com.ugreen.iot.base.o, com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
    }

    @Override // com.ugreen.iot.base.f, p107i.AbstractActivityC1757j, androidx.fragment.app.M, android.app.Activity
    public final void onDestroy() {
        CountDownTimer countDownTimer = this.f28867p;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f28867p = null;
        super.onDestroy();
    }

    @Override // com.ugreen.iot.base.o
    public final p015b1.a x() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_change_password, (ViewGroup) null, false);
        int i3 = R.id.tvCompleteReset;
        UButton uButton = (UButton) p095h3.d.t(R.id.tvCompleteReset, viewInflate);
        if (uButton != null) {
            i3 = R.id.tvPhoneEmail;
            TextView textView = (TextView) p095h3.d.t(R.id.tvPhoneEmail, viewInflate);
            if (textView != null) {
                i3 = R.id.usiCode;
                UStateInputView uStateInputView = (UStateInputView) p095h3.d.t(R.id.usiCode, viewInflate);
                if (uStateInputView != null) {
                    i3 = R.id.usiPassword;
                    UStateInputView uStateInputView2 = (UStateInputView) p095h3.d.t(R.id.usiPassword, viewInflate);
                    if (uStateInputView2 != null) {
                        return new C0201d((ConstraintLayout) viewInflate, uButton, textView, uStateInputView, uStateInputView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // com.ugreen.iot.base.o
    public final void C() {
    }
}
