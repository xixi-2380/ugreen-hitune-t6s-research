package com.ugreen.iot.ui.user;

import F9.C0200c;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.AbstractC1141j;
import com.tencent.mmkv.MMKV;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.dev.C1571j;
import com.ugreen.iot.utils.ResultCodeUtil$InputErrorType;
import com.ugreen.iot.utils.ResultCodeUtil$PasswordErrorUsage;
import com.ugreen.iot.viewModel.C1617f0;
import com.ugreen.iot.viewModel.C1624j;
import com.ugreen.uikit.widget.UButton;
import com.ugreen.uikit.widget.UStateInputView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/ugreen/iot/ui/user/CancelWithdrawActivity;", "Lcom/ugreen/iot/base/k;", "LF9/c;", "<init>", "()V", "Lcom/ugreen/common/c;", "event", "Lkotlin/m;", "onEvent", "(Lcom/ugreen/common/c;)V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CancelWithdrawActivity extends com.ugreen.iot.base.k {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f28858s = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CountDownTimer f28859n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f28860o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f28861p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final I2.b f28862q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final I2.b f28863r;

    public CancelWithdrawActivity() {
        super(1);
        com.ugreen.iot.ui.fragment.datamanager.j jVar = new com.ugreen.iot.ui.fragment.datamanager.j(5);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar = null;
        this.f28862q = new I2.b(lVar.b(C1617f0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.CancelWithdrawActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, jVar, new p051dc.a() { // from class: com.ugreen.iot.ui.user.CancelWithdrawActivity$special$$inlined$viewModels$default$3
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
        this.f28863r = new I2.b(lVar.b(C1624j.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.CancelWithdrawActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.CancelWithdrawActivity$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.k0 invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.CancelWithdrawActivity$special$$inlined$viewModels$default$6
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

    @Override // com.ugreen.iot.base.o
    public final void C() {
        MMKV mmkv = this.f28352b;
        this.f28860o = mmkv.j("account", "");
        mmkv.j("userId", "");
        String strJ = mmkv.j("countryId", "");
        kotlin.jvm.internal.h.d(strJ);
        this.c = strJ;
        ((C0200c) B()).c.setText(getString(R.string.send_verification_code_to) + this.f28860o);
        K().f29223q.e(this, new C1571j(new C1590j(this, 2), 3));
        K().f29227u.e(this, new C1571j(new C1590j(this, 0), 3));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00db  */
    @Override // com.ugreen.iot.base.o
    public final void D(Bundle bundle) {
        boolean z10;
        o();
        String stringExtra = getIntent().getStringExtra("pageType");
        this.f28861p = stringExtra;
        setTitle(stringExtra);
        if (Build.VERSION.SDK_INT >= 35) {
            ((C0200c) B()).f1887e.getEditText().setLocalePreferredLineHeightForMinimumUsed(false);
        }
        if (kotlin.text.x.n0(this.f28861p, getString(R.string.cancel_account), false)) {
            ((C0200c) B()).f1886d.setText(getString(R.string.account_cancellation_notice_2));
            ((C0200c) B()).f1885b.setText(getString(R.string.cancel_account));
        } else if (kotlin.text.x.n0(this.f28861p, getString(R.string.revoke_consent), false)) {
            ((C0200c) B()).f1886d.setText(getString(R.string.revocation_notice));
            ((C0200c) B()).f1885b.setText(getString(R.string.confirm_revocation));
        }
        UStateInputView uStateInputView = ((C0200c) B()).f1887e;
        String str = (String) J().f29240b.b("key_verification_code_text");
        if (str == null) {
            str = "";
        }
        uStateInputView.setText(str);
        Boolean bool = (Boolean) J().f29240b.b("key_is_verification_step_shown");
        if (bool != null ? bool.booleanValue() : false) {
            z10 = true;
        } else {
            String str2 = (String) J().f29240b.b("key_verification_code_text");
            if (kotlin.text.q.N0(str2 != null ? str2 : "")) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        I(z10);
        H();
        C1624j c1624jJ = J();
        long jCurrentTimeMillis = c1624jJ.i() == 0 ? 0L : c1624jJ.c - (System.currentTimeMillis() - c1624jJ.i());
        if (jCurrentTimeMillis > 0) {
            CountDownTimer countDownTimer = this.f28859n;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.f28859n = new CountDownTimerC1592l(jCurrentTimeMillis, this, 0).start();
        } else if (J().i() > 0) {
            ((C0200c) B()).f1887e.setRightText(getString(R.string.resend_verification_code));
            ((C0200c) B()).f1887e.setRightTextDisabled(false);
        }
        final int i3 = 0;
        ((C0200c) B()).f1885b.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.i

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CancelWithdrawActivity f29009b;

            {
                this.f29009b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i10 = i3;
                CancelWithdrawActivity cancelWithdrawActivity = this.f29009b;
                switch (i10) {
                    case 0:
                        int i11 = CancelWithdrawActivity.f28858s;
                        Boolean bool2 = (Boolean) cancelWithdrawActivity.J().f29240b.b("key_is_verification_step_shown");
                        if (!(bool2 != null ? bool2.booleanValue() : false)) {
                            cancelWithdrawActivity.J().f29240b.d(Boolean.TRUE, "key_is_verification_step_shown");
                            cancelWithdrawActivity.I(true);
                            cancelWithdrawActivity.H();
                        } else {
                            String strM = AbstractC1141j.m(((C0200c) cancelWithdrawActivity.B()).f1887e);
                            UStateInputView uStateInputView2 = ((C0200c) cancelWithdrawActivity.B()).f1887e;
                            uStateInputView2.setErrorText(null);
                            if (uStateInputView2.getInputState() == 1) {
                                uStateInputView2.setInputState(0);
                            }
                            if (!kotlin.text.q.N0(strM)) {
                                int length = strM.length();
                                if (4 > length || length >= 9) {
                                    UStateInputView uStateInputView3 = ((C0200c) cancelWithdrawActivity.B()).f1887e;
                                    String string = cancelWithdrawActivity.getString(R.string.login_error_invalid_verification_code);
                                    kotlin.jvm.internal.h.f(string, "getString(...)");
                                    uStateInputView3.setErrorText(string);
                                    uStateInputView3.setInputState(1);
                                } else if (kotlin.text.x.n0(cancelWithdrawActivity.f28861p, cancelWithdrawActivity.getString(R.string.cancel_account), false)) {
                                    cancelWithdrawActivity.K().l(strM);
                                } else if (kotlin.text.x.n0(cancelWithdrawActivity.f28861p, cancelWithdrawActivity.getString(R.string.revoke_consent), false)) {
                                    cancelWithdrawActivity.K().z(strM);
                                }
                            } else {
                                UStateInputView uStateInputView4 = ((C0200c) cancelWithdrawActivity.B()).f1887e;
                                String string2 = cancelWithdrawActivity.getString(R.string.verification_code_empty);
                                kotlin.jvm.internal.h.f(string2, "getString(...)");
                                uStateInputView4.setErrorText(string2);
                                uStateInputView4.setInputState(1);
                            }
                        }
                        break;
                    default:
                        String str3 = cancelWithdrawActivity.f28860o;
                        kotlin.jvm.internal.h.d(str3);
                        if (!kotlin.text.q.N0(str3)) {
                            if (kotlin.text.x.n0(cancelWithdrawActivity.f28861p, cancelWithdrawActivity.getString(R.string.cancel_account), false)) {
                                cancelWithdrawActivity.K().m();
                            } else if (kotlin.text.x.n0(cancelWithdrawActivity.f28861p, cancelWithdrawActivity.getString(R.string.revoke_consent), false)) {
                                cancelWithdrawActivity.K().A();
                            }
                            ((C0200c) cancelWithdrawActivity.B()).f1887e.setRightTextDisabled(true);
                        } else {
                            String string3 = cancelWithdrawActivity.getString(R.string.account_cannot_be_empty);
                            kotlin.jvm.internal.h.f(string3, "getString(...)");
                            cancelWithdrawActivity.u(string3);
                        }
                        break;
                }
            }
        });
        final int i10 = 1;
        ((C0200c) B()).f1887e.setOnRightTextClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.i

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CancelWithdrawActivity f29009b;

            {
                this.f29009b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                CancelWithdrawActivity cancelWithdrawActivity = this.f29009b;
                switch (i11) {
                    case 0:
                        int i12 = CancelWithdrawActivity.f28858s;
                        Boolean bool2 = (Boolean) cancelWithdrawActivity.J().f29240b.b("key_is_verification_step_shown");
                        if (!(bool2 != null ? bool2.booleanValue() : false)) {
                            cancelWithdrawActivity.J().f29240b.d(Boolean.TRUE, "key_is_verification_step_shown");
                            cancelWithdrawActivity.I(true);
                            cancelWithdrawActivity.H();
                        } else {
                            String strM = AbstractC1141j.m(((C0200c) cancelWithdrawActivity.B()).f1887e);
                            UStateInputView uStateInputView2 = ((C0200c) cancelWithdrawActivity.B()).f1887e;
                            uStateInputView2.setErrorText(null);
                            if (uStateInputView2.getInputState() == 1) {
                                uStateInputView2.setInputState(0);
                            }
                            if (!kotlin.text.q.N0(strM)) {
                                int length = strM.length();
                                if (4 > length || length >= 9) {
                                    UStateInputView uStateInputView3 = ((C0200c) cancelWithdrawActivity.B()).f1887e;
                                    String string = cancelWithdrawActivity.getString(R.string.login_error_invalid_verification_code);
                                    kotlin.jvm.internal.h.f(string, "getString(...)");
                                    uStateInputView3.setErrorText(string);
                                    uStateInputView3.setInputState(1);
                                } else if (kotlin.text.x.n0(cancelWithdrawActivity.f28861p, cancelWithdrawActivity.getString(R.string.cancel_account), false)) {
                                    cancelWithdrawActivity.K().l(strM);
                                } else if (kotlin.text.x.n0(cancelWithdrawActivity.f28861p, cancelWithdrawActivity.getString(R.string.revoke_consent), false)) {
                                    cancelWithdrawActivity.K().z(strM);
                                }
                            } else {
                                UStateInputView uStateInputView4 = ((C0200c) cancelWithdrawActivity.B()).f1887e;
                                String string2 = cancelWithdrawActivity.getString(R.string.verification_code_empty);
                                kotlin.jvm.internal.h.f(string2, "getString(...)");
                                uStateInputView4.setErrorText(string2);
                                uStateInputView4.setInputState(1);
                            }
                        }
                        break;
                    default:
                        String str3 = cancelWithdrawActivity.f28860o;
                        kotlin.jvm.internal.h.d(str3);
                        if (!kotlin.text.q.N0(str3)) {
                            if (kotlin.text.x.n0(cancelWithdrawActivity.f28861p, cancelWithdrawActivity.getString(R.string.cancel_account), false)) {
                                cancelWithdrawActivity.K().m();
                            } else if (kotlin.text.x.n0(cancelWithdrawActivity.f28861p, cancelWithdrawActivity.getString(R.string.revoke_consent), false)) {
                                cancelWithdrawActivity.K().A();
                            }
                            ((C0200c) cancelWithdrawActivity.B()).f1887e.setRightTextDisabled(true);
                        } else {
                            String string3 = cancelWithdrawActivity.getString(R.string.account_cannot_be_empty);
                            kotlin.jvm.internal.h.f(string3, "getString(...)");
                            cancelWithdrawActivity.u(string3);
                        }
                        break;
                }
            }
        });
        ((C0200c) B()).f1887e.setOnTextChangedListener(new C1590j(this, i10));
        ((C0200c) B()).f1887e.getEditText().setOnFocusChangeListener(new ViewOnFocusChangeListenerC1595o(this, 2));
    }

    public final void H() {
        J().f29240b.d(1, "key_tv_is_enabled");
        UButton uButton = ((C0200c) B()).f1885b;
        int i3 = UButton.f29812d;
        uButton.a(2, 0, 0);
        ((C0200c) B()).f1885b.setEnabled(true);
    }

    public final void I(boolean z10) {
        J().f29240b.d(Boolean.valueOf(z10), "key_is_verification_step_shown");
        if (z10) {
            ((C0200c) B()).c.setVisibility(0);
            ((C0200c) B()).f1887e.setVisibility(0);
            ((C0200c) B()).f1886d.setVisibility(8);
        } else {
            ((C0200c) B()).c.setVisibility(8);
            ((C0200c) B()).f1887e.setVisibility(8);
            ((C0200c) B()).f1886d.setVisibility(0);
        }
    }

    public final C1624j J() {
        return (C1624j) this.f28863r.getValue();
    }

    public final C1617f0 K() {
        return (C1617f0) this.f28862q.getValue();
    }

    public final boolean L(int i3) {
        ResultCodeUtil$InputErrorType resultCodeUtil$InputErrorTypeF = com.ugreen.iot.utils.b.f(i3);
        int i10 = resultCodeUtil$InputErrorTypeF == null ? -1 : AbstractC1591k.f29016a[resultCodeUtil$InputErrorTypeF.ordinal()];
        if (i10 == -1) {
            return false;
        }
        if (i10 != 1) {
            if (i10 == 2) {
                return false;
            }
            throw new NoWhenBranchMatchedException();
        }
        UStateInputView uStateInputView = ((C0200c) B()).f1887e;
        String string = getString(com.ugreen.iot.utils.b.e(i3, ResultCodeUtil$PasswordErrorUsage.LOGIN));
        kotlin.jvm.internal.h.f(string, "getString(...)");
        uStateInputView.setErrorText(string);
        uStateInputView.setInputState(1);
        return true;
    }

    @Override // com.ugreen.iot.base.k, com.ugreen.iot.base.o, com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
    }

    @Override // com.ugreen.iot.base.f, p107i.AbstractActivityC1757j, androidx.fragment.app.M, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.f28859n;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f28859n = null;
    }

    @we.j(threadMode = ThreadMode.MAIN)
    public final void onEvent(com.ugreen.common.c event) {
        kotlin.jvm.internal.h.g(event, "event");
        String str = event.f27559a;
        if (kotlin.jvm.internal.h.b(str, "DELETE_AI_FILE_SUCCESS")) {
            p();
        } else {
            kotlin.jvm.internal.h.b(str, "DELETE_AI_FAIL");
        }
    }

    @Override // com.ugreen.iot.base.o
    public final p015b1.a x() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_cancel_account, (ViewGroup) null, false);
        int i3 = R.id.barrier;
        if (((Barrier) p095h3.d.t(R.id.barrier, viewInflate)) != null) {
            i3 = R.id.tvCancelAccount;
            UButton uButton = (UButton) p095h3.d.t(R.id.tvCancelAccount, viewInflate);
            if (uButton != null) {
                i3 = R.id.tvPhoneEmail;
                TextView textView = (TextView) p095h3.d.t(R.id.tvPhoneEmail, viewInflate);
                if (textView != null) {
                    i3 = R.id.tvWarnTip;
                    TextView textView2 = (TextView) p095h3.d.t(R.id.tvWarnTip, viewInflate);
                    if (textView2 != null) {
                        i3 = R.id.usiVerificationCode;
                        UStateInputView uStateInputView = (UStateInputView) p095h3.d.t(R.id.usiVerificationCode, viewInflate);
                        if (uStateInputView != null) {
                            return new C0200c((ConstraintLayout) viewInflate, uButton, textView, textView2, uStateInputView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }
}
