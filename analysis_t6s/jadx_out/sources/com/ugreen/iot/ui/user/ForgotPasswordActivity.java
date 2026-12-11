package com.ugreen.iot.ui.user;

import F9.C0206i;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.dev.C1571j;
import com.ugreen.iot.utils.ResultCodeUtil$InputErrorType;
import com.ugreen.iot.utils.ResultCodeUtil$PasswordErrorUsage;
import com.ugreen.iot.viewModel.C1617f0;
import com.ugreen.uikit.widget.UButton;
import com.ugreen.uikit.widget.UStateInputView;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/user/ForgotPasswordActivity;", "Lcom/ugreen/iot/base/k;", "LF9/i;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ForgotPasswordActivity extends com.ugreen.iot.base.k {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f28881r = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final I2.b f28882n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final I2.b f28883o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CountDownTimer f28884p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Lazy f28885q;

    public ForgotPasswordActivity() {
        super(1);
        com.ugreen.iot.ui.fragment.datamanager.j jVar = new com.ugreen.iot.ui.fragment.datamanager.j(9);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar = null;
        this.f28882n = new I2.b(lVar.b(C1617f0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.ForgotPasswordActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, jVar, new p051dc.a() { // from class: com.ugreen.iot.ui.user.ForgotPasswordActivity$special$$inlined$viewModels$default$3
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
        this.f28883o = new I2.b(lVar.b(com.ugreen.iot.viewModel.A.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.ForgotPasswordActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.ForgotPasswordActivity$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.k0 invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.ForgotPasswordActivity$special$$inlined$viewModels$default$6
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
        this.f28885q = kotlin.d.b(new C1585e(this, 1));
    }

    public static void H(UStateInputView uStateInputView) {
        uStateInputView.setErrorText(null);
        if (uStateInputView.getInputState() == 1) {
            uStateInputView.setInputState(0);
        }
    }

    @Override // com.ugreen.iot.base.o
    public final void D(Bundle bundle) {
        setTitle(getString(R.string.reset_password));
        final int i3 = 0;
        if (Build.VERSION.SDK_INT >= 35) {
            ((C0206i) B()).f1930e.getEditText().setLocalePreferredLineHeightForMinimumUsed(false);
            ((C0206i) B()).f1931f.getEditText().setLocalePreferredLineHeightForMinimumUsed(false);
            ((C0206i) B()).f1932g.getEditText().setLocalePreferredLineHeightForMinimumUsed(false);
        }
        com.ugreen.iot.viewModel.A aI = I();
        long jCurrentTimeMillis = aI.j() == 0 ? 0L : aI.c - (System.currentTimeMillis() - aI.j());
        final int i10 = 2;
        if (jCurrentTimeMillis > 0) {
            CountDownTimer countDownTimer = this.f28884p;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.f28884p = new CountDownTimerC1592l(jCurrentTimeMillis, this, 2).start();
        } else if (I().j() > 0) {
            ((C0206i) B()).f1931f.setRightText(getString(R.string.resend_verification_code));
            ((C0206i) B()).f1931f.setRightTextDisabled(false);
        }
        if (I().i().length() == 0) {
            com.ugreen.iot.viewModel.A aI2 = I();
            Lazy lazy = T.f28953a;
            aI2.f29099b.d(T.a(kotlin.jvm.internal.h.b(this.c, "CN")), "key_account_text");
        }
        ((C0206i) B()).f1930e.setText(I().i());
        UStateInputView uStateInputView = ((C0206i) B()).f1931f;
        String str = (String) I().f29099b.b("key_code_text");
        if (str == null) {
            str = "";
        }
        uStateInputView.setText(str);
        UStateInputView uStateInputView2 = ((C0206i) B()).f1932g;
        String str2 = (String) I().f29099b.b("key_password_text");
        uStateInputView2.setText(str2 != null ? str2 : "");
        Boolean bool = (Boolean) I().f29099b.b("key_is_show_password");
        final int i11 = 1;
        if (bool != null ? bool.booleanValue() : false) {
            ((C0206i) B()).f1932g.setPasswordHide(false);
            ((C0206i) B()).f1932g.setRightIconRes(R.drawable.ic_uikit_visible_true);
        } else {
            ((C0206i) B()).f1932g.setPasswordHide(true);
            ((C0206i) B()).f1932g.setRightIconRes(R.drawable.ic_uikit_visible_false);
        }
        ((C0206i) B()).f1931f.setOnRightTextClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.A

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ForgotPasswordActivity f28842b;

            {
                this.f28842b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = i11;
                ForgotPasswordActivity forgotPasswordActivity = this.f28842b;
                switch (i12) {
                    case 0:
                        int i13 = ForgotPasswordActivity.f28881r;
                        if (forgotPasswordActivity.K(true)) {
                            ((C1617f0) forgotPasswordActivity.f28882n.getValue()).n(forgotPasswordActivity.c, AbstractC1141j.m(((C0206i) forgotPasswordActivity.B()).f1930e), AbstractC1141j.m(((C0206i) forgotPasswordActivity.B()).f1931f), kotlin.text.q.l1(String.valueOf(((C0206i) forgotPasswordActivity.B()).f1932g.getText())).toString());
                        }
                        break;
                    case 1:
                        int i14 = ForgotPasswordActivity.f28881r;
                        if (forgotPasswordActivity.K(false)) {
                            ((C1617f0) forgotPasswordActivity.f28882n.getValue()).o(forgotPasswordActivity.c, kotlin.text.q.l1(String.valueOf(((C0206i) forgotPasswordActivity.B()).f1930e.getText())).toString());
                        }
                        break;
                    default:
                        int i15 = ForgotPasswordActivity.f28881r;
                        Boolean bool2 = (Boolean) forgotPasswordActivity.I().f29099b.b("key_is_show_password");
                        if (bool2 != null ? bool2.booleanValue() : false) {
                            ((C0206i) forgotPasswordActivity.B()).f1932g.setPasswordHide(true);
                            ((C0206i) forgotPasswordActivity.B()).f1932g.setRightIconRes(R.drawable.ic_uikit_visible_false);
                        } else {
                            ((C0206i) forgotPasswordActivity.B()).f1932g.setPasswordHide(false);
                            ((C0206i) forgotPasswordActivity.B()).f1932g.setRightIconRes(R.drawable.ic_uikit_visible_true);
                        }
                        com.ugreen.iot.viewModel.A aI3 = forgotPasswordActivity.I();
                        Boolean bool3 = (Boolean) forgotPasswordActivity.I().f29099b.b("key_is_show_password");
                        aI3.f29099b.d(Boolean.valueOf(true ^ (bool3 != null ? bool3.booleanValue() : false)), "key_is_show_password");
                        break;
                }
            }
        });
        ((C0206i) B()).f1932g.setOnRightIconClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.A

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ForgotPasswordActivity f28842b;

            {
                this.f28842b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = i10;
                ForgotPasswordActivity forgotPasswordActivity = this.f28842b;
                switch (i12) {
                    case 0:
                        int i13 = ForgotPasswordActivity.f28881r;
                        if (forgotPasswordActivity.K(true)) {
                            ((C1617f0) forgotPasswordActivity.f28882n.getValue()).n(forgotPasswordActivity.c, AbstractC1141j.m(((C0206i) forgotPasswordActivity.B()).f1930e), AbstractC1141j.m(((C0206i) forgotPasswordActivity.B()).f1931f), kotlin.text.q.l1(String.valueOf(((C0206i) forgotPasswordActivity.B()).f1932g.getText())).toString());
                        }
                        break;
                    case 1:
                        int i14 = ForgotPasswordActivity.f28881r;
                        if (forgotPasswordActivity.K(false)) {
                            ((C1617f0) forgotPasswordActivity.f28882n.getValue()).o(forgotPasswordActivity.c, kotlin.text.q.l1(String.valueOf(((C0206i) forgotPasswordActivity.B()).f1930e.getText())).toString());
                        }
                        break;
                    default:
                        int i15 = ForgotPasswordActivity.f28881r;
                        Boolean bool2 = (Boolean) forgotPasswordActivity.I().f29099b.b("key_is_show_password");
                        if (bool2 != null ? bool2.booleanValue() : false) {
                            ((C0206i) forgotPasswordActivity.B()).f1932g.setPasswordHide(true);
                            ((C0206i) forgotPasswordActivity.B()).f1932g.setRightIconRes(R.drawable.ic_uikit_visible_false);
                        } else {
                            ((C0206i) forgotPasswordActivity.B()).f1932g.setPasswordHide(false);
                            ((C0206i) forgotPasswordActivity.B()).f1932g.setRightIconRes(R.drawable.ic_uikit_visible_true);
                        }
                        com.ugreen.iot.viewModel.A aI3 = forgotPasswordActivity.I();
                        Boolean bool3 = (Boolean) forgotPasswordActivity.I().f29099b.b("key_is_show_password");
                        aI3.f29099b.d(Boolean.valueOf(true ^ (bool3 != null ? bool3.booleanValue() : false)), "key_is_show_password");
                        break;
                }
            }
        });
        ((C0206i) B()).f1930e.setOnTextChangedListener(new B(this, 3));
        ((C0206i) B()).f1930e.getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: com.ugreen.iot.ui.user.C

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ForgotPasswordActivity f28857b;

            {
                this.f28857b = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                int i12;
                int i13 = i3;
                ForgotPasswordActivity forgotPasswordActivity = this.f28857b;
                switch (i13) {
                    case 0:
                        Lazy lazy2 = forgotPasswordActivity.f28885q;
                        int i14 = ForgotPasswordActivity.f28881r;
                        if (!z10) {
                            ((C1603x) lazy2.getValue()).b();
                            String strM = AbstractC1141j.m(((C0206i) forgotPasswordActivity.B()).f1930e);
                            if (strM.length() != 0 && !kotlin.text.q.N0(forgotPasswordActivity.c)) {
                                if (kotlin.jvm.internal.h.b(forgotPasswordActivity.c, "CN")) {
                                    if (!new Regex("^(1[3-9]\\d{9})$").matches(strM)) {
                                        i12 = R.string.login_error_invalid_phone;
                                    }
                                } else if (!new Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$").matches(strM)) {
                                    i12 = R.string.login_error_invalid_email;
                                }
                                UStateInputView uStateInputView3 = ((C0206i) forgotPasswordActivity.B()).f1930e;
                                String string = forgotPasswordActivity.getString(i12);
                                kotlin.jvm.internal.h.f(string, "getString(...)");
                                uStateInputView3.setErrorText(string);
                                uStateInputView3.setInputState(1);
                            }
                        } else {
                            ((C1603x) lazy2.getValue()).c(forgotPasswordActivity.I().i(), true ^ kotlin.jvm.internal.h.b(forgotPasswordActivity.c, "CN"));
                        }
                        break;
                    case 1:
                        int i15 = ForgotPasswordActivity.f28881r;
                        if (!z10) {
                            String strM2 = AbstractC1141j.m(((C0206i) forgotPasswordActivity.B()).f1931f);
                            if (strM2.length() > 0) {
                                int length = strM2.length();
                                if (4 > length || length >= 9) {
                                    UStateInputView usiCode = ((C0206i) forgotPasswordActivity.B()).f1931f;
                                    kotlin.jvm.internal.h.f(usiCode, "usiCode");
                                    String string2 = forgotPasswordActivity.getString(R.string.login_error_invalid_verification_code);
                                    kotlin.jvm.internal.h.f(string2, "getString(...)");
                                    usiCode.setErrorText(string2);
                                    usiCode.setInputState(1);
                                }
                            }
                        }
                        break;
                    default:
                        int i16 = ForgotPasswordActivity.f28881r;
                        if (!z10) {
                            String strM3 = AbstractC1141j.m(((C0206i) forgotPasswordActivity.B()).f1932g);
                            if (strM3.length() > 0 && !F0.a.K(strM3)) {
                                UStateInputView uStateInputView4 = ((C0206i) forgotPasswordActivity.B()).f1932g;
                                String string3 = forgotPasswordActivity.getString(R.string.password_requirements);
                                kotlin.jvm.internal.h.f(string3, "getString(...)");
                                uStateInputView4.setErrorText(string3);
                                uStateInputView4.setInputState(1);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        ((C0206i) B()).f1932g.setOnTextChangedListener(new B(this, 4));
        ((C0206i) B()).f1931f.setOnTextChangedListener(new B(this, 5));
        ((C0206i) B()).f1931f.getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: com.ugreen.iot.ui.user.C

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ForgotPasswordActivity f28857b;

            {
                this.f28857b = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                int i12;
                int i13 = i11;
                ForgotPasswordActivity forgotPasswordActivity = this.f28857b;
                switch (i13) {
                    case 0:
                        Lazy lazy2 = forgotPasswordActivity.f28885q;
                        int i14 = ForgotPasswordActivity.f28881r;
                        if (!z10) {
                            ((C1603x) lazy2.getValue()).b();
                            String strM = AbstractC1141j.m(((C0206i) forgotPasswordActivity.B()).f1930e);
                            if (strM.length() != 0 && !kotlin.text.q.N0(forgotPasswordActivity.c)) {
                                if (kotlin.jvm.internal.h.b(forgotPasswordActivity.c, "CN")) {
                                    if (!new Regex("^(1[3-9]\\d{9})$").matches(strM)) {
                                        i12 = R.string.login_error_invalid_phone;
                                    }
                                } else if (!new Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$").matches(strM)) {
                                    i12 = R.string.login_error_invalid_email;
                                }
                                UStateInputView uStateInputView3 = ((C0206i) forgotPasswordActivity.B()).f1930e;
                                String string = forgotPasswordActivity.getString(i12);
                                kotlin.jvm.internal.h.f(string, "getString(...)");
                                uStateInputView3.setErrorText(string);
                                uStateInputView3.setInputState(1);
                            }
                        } else {
                            ((C1603x) lazy2.getValue()).c(forgotPasswordActivity.I().i(), true ^ kotlin.jvm.internal.h.b(forgotPasswordActivity.c, "CN"));
                        }
                        break;
                    case 1:
                        int i15 = ForgotPasswordActivity.f28881r;
                        if (!z10) {
                            String strM2 = AbstractC1141j.m(((C0206i) forgotPasswordActivity.B()).f1931f);
                            if (strM2.length() > 0) {
                                int length = strM2.length();
                                if (4 > length || length >= 9) {
                                    UStateInputView usiCode = ((C0206i) forgotPasswordActivity.B()).f1931f;
                                    kotlin.jvm.internal.h.f(usiCode, "usiCode");
                                    String string2 = forgotPasswordActivity.getString(R.string.login_error_invalid_verification_code);
                                    kotlin.jvm.internal.h.f(string2, "getString(...)");
                                    usiCode.setErrorText(string2);
                                    usiCode.setInputState(1);
                                }
                            }
                        }
                        break;
                    default:
                        int i16 = ForgotPasswordActivity.f28881r;
                        if (!z10) {
                            String strM3 = AbstractC1141j.m(((C0206i) forgotPasswordActivity.B()).f1932g);
                            if (strM3.length() > 0 && !F0.a.K(strM3)) {
                                UStateInputView uStateInputView4 = ((C0206i) forgotPasswordActivity.B()).f1932g;
                                String string3 = forgotPasswordActivity.getString(R.string.password_requirements);
                                kotlin.jvm.internal.h.f(string3, "getString(...)");
                                uStateInputView4.setErrorText(string3);
                                uStateInputView4.setInputState(1);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        ((C0206i) B()).f1932g.getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: com.ugreen.iot.ui.user.C

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ForgotPasswordActivity f28857b;

            {
                this.f28857b = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                int i12;
                int i13 = i10;
                ForgotPasswordActivity forgotPasswordActivity = this.f28857b;
                switch (i13) {
                    case 0:
                        Lazy lazy2 = forgotPasswordActivity.f28885q;
                        int i14 = ForgotPasswordActivity.f28881r;
                        if (!z10) {
                            ((C1603x) lazy2.getValue()).b();
                            String strM = AbstractC1141j.m(((C0206i) forgotPasswordActivity.B()).f1930e);
                            if (strM.length() != 0 && !kotlin.text.q.N0(forgotPasswordActivity.c)) {
                                if (kotlin.jvm.internal.h.b(forgotPasswordActivity.c, "CN")) {
                                    if (!new Regex("^(1[3-9]\\d{9})$").matches(strM)) {
                                        i12 = R.string.login_error_invalid_phone;
                                    }
                                } else if (!new Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$").matches(strM)) {
                                    i12 = R.string.login_error_invalid_email;
                                }
                                UStateInputView uStateInputView3 = ((C0206i) forgotPasswordActivity.B()).f1930e;
                                String string = forgotPasswordActivity.getString(i12);
                                kotlin.jvm.internal.h.f(string, "getString(...)");
                                uStateInputView3.setErrorText(string);
                                uStateInputView3.setInputState(1);
                            }
                        } else {
                            ((C1603x) lazy2.getValue()).c(forgotPasswordActivity.I().i(), true ^ kotlin.jvm.internal.h.b(forgotPasswordActivity.c, "CN"));
                        }
                        break;
                    case 1:
                        int i15 = ForgotPasswordActivity.f28881r;
                        if (!z10) {
                            String strM2 = AbstractC1141j.m(((C0206i) forgotPasswordActivity.B()).f1931f);
                            if (strM2.length() > 0) {
                                int length = strM2.length();
                                if (4 > length || length >= 9) {
                                    UStateInputView usiCode = ((C0206i) forgotPasswordActivity.B()).f1931f;
                                    kotlin.jvm.internal.h.f(usiCode, "usiCode");
                                    String string2 = forgotPasswordActivity.getString(R.string.login_error_invalid_verification_code);
                                    kotlin.jvm.internal.h.f(string2, "getString(...)");
                                    usiCode.setErrorText(string2);
                                    usiCode.setInputState(1);
                                }
                            }
                        }
                        break;
                    default:
                        int i16 = ForgotPasswordActivity.f28881r;
                        if (!z10) {
                            String strM3 = AbstractC1141j.m(((C0206i) forgotPasswordActivity.B()).f1932g);
                            if (strM3.length() > 0 && !F0.a.K(strM3)) {
                                UStateInputView uStateInputView4 = ((C0206i) forgotPasswordActivity.B()).f1932g;
                                String string3 = forgotPasswordActivity.getString(R.string.password_requirements);
                                kotlin.jvm.internal.h.f(string3, "getString(...)");
                                uStateInputView4.setErrorText(string3);
                                uStateInputView4.setInputState(1);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        ((C0206i) B()).f1929d.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.A

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ForgotPasswordActivity f28842b;

            {
                this.f28842b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = i3;
                ForgotPasswordActivity forgotPasswordActivity = this.f28842b;
                switch (i12) {
                    case 0:
                        int i13 = ForgotPasswordActivity.f28881r;
                        if (forgotPasswordActivity.K(true)) {
                            ((C1617f0) forgotPasswordActivity.f28882n.getValue()).n(forgotPasswordActivity.c, AbstractC1141j.m(((C0206i) forgotPasswordActivity.B()).f1930e), AbstractC1141j.m(((C0206i) forgotPasswordActivity.B()).f1931f), kotlin.text.q.l1(String.valueOf(((C0206i) forgotPasswordActivity.B()).f1932g.getText())).toString());
                        }
                        break;
                    case 1:
                        int i14 = ForgotPasswordActivity.f28881r;
                        if (forgotPasswordActivity.K(false)) {
                            ((C1617f0) forgotPasswordActivity.f28882n.getValue()).o(forgotPasswordActivity.c, kotlin.text.q.l1(String.valueOf(((C0206i) forgotPasswordActivity.B()).f1930e.getText())).toString());
                        }
                        break;
                    default:
                        int i15 = ForgotPasswordActivity.f28881r;
                        Boolean bool2 = (Boolean) forgotPasswordActivity.I().f29099b.b("key_is_show_password");
                        if (bool2 != null ? bool2.booleanValue() : false) {
                            ((C0206i) forgotPasswordActivity.B()).f1932g.setPasswordHide(true);
                            ((C0206i) forgotPasswordActivity.B()).f1932g.setRightIconRes(R.drawable.ic_uikit_visible_false);
                        } else {
                            ((C0206i) forgotPasswordActivity.B()).f1932g.setPasswordHide(false);
                            ((C0206i) forgotPasswordActivity.B()).f1932g.setRightIconRes(R.drawable.ic_uikit_visible_true);
                        }
                        com.ugreen.iot.viewModel.A aI3 = forgotPasswordActivity.I();
                        Boolean bool3 = (Boolean) forgotPasswordActivity.I().f29099b.b("key_is_show_password");
                        aI3.f29099b.d(Boolean.valueOf(true ^ (bool3 != null ? bool3.booleanValue() : false)), "key_is_show_password");
                        break;
                }
            }
        });
        I2.b bVar = this.f28882n;
        ((C1617f0) bVar.getValue()).f29223q.e(this, new C1571j(new B(this, 1), 5));
        ((C1617f0) bVar.getValue()).f29225s.e(this, new C1571j(new B(this, 2), 5));
    }

    public final com.ugreen.iot.viewModel.A I() {
        return (com.ugreen.iot.viewModel.A) this.f28883o.getValue();
    }

    public final boolean J(int i3) {
        ResultCodeUtil$InputErrorType resultCodeUtil$InputErrorTypeF = com.ugreen.iot.utils.b.f(i3);
        int i10 = resultCodeUtil$InputErrorTypeF == null ? -1 : D.f28875a[resultCodeUtil$InputErrorTypeF.ordinal()];
        if (i10 == -1) {
            return false;
        }
        if (i10 == 1) {
            UStateInputView uStateInputView = ((C0206i) B()).f1932g;
            String string = getString(com.ugreen.iot.utils.b.e(i3, ResultCodeUtil$PasswordErrorUsage.NEW_PASSWORD));
            kotlin.jvm.internal.h.f(string, "getString(...)");
            uStateInputView.setErrorText(string);
            uStateInputView.setInputState(1);
            return true;
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        UStateInputView uStateInputView2 = ((C0206i) B()).f1931f;
        String string2 = getString(com.ugreen.iot.utils.b.e(i3, ResultCodeUtil$PasswordErrorUsage.LOGIN));
        kotlin.jvm.internal.h.f(string2, "getString(...)");
        uStateInputView2.setErrorText(string2);
        uStateInputView2.setInputState(1);
        return true;
    }

    public final boolean K(boolean z10) {
        int length;
        H(((C0206i) B()).f1930e);
        H(((C0206i) B()).f1931f);
        H(((C0206i) B()).f1932g);
        String strM = AbstractC1141j.m(((C0206i) B()).f1930e);
        String strM2 = AbstractC1141j.m(((C0206i) B()).f1932g);
        String strM3 = AbstractC1141j.m(((C0206i) B()).f1931f);
        if (kotlin.jvm.internal.h.b(this.c, "CN")) {
            if (kotlin.text.q.N0(strM)) {
                UStateInputView uStateInputView = ((C0206i) B()).f1930e;
                String string = getString(R.string.account_cannot_be_empty);
                kotlin.jvm.internal.h.f(string, "getString(...)");
                uStateInputView.setErrorText(string);
                uStateInputView.setInputState(1);
                return false;
            }
            if (!new Regex("^(1[3-9]\\d{9})$").matches(strM)) {
                UStateInputView uStateInputView2 = ((C0206i) B()).f1930e;
                String string2 = getString(R.string.login_error_invalid_phone);
                kotlin.jvm.internal.h.f(string2, "getString(...)");
                uStateInputView2.setErrorText(string2);
                uStateInputView2.setInputState(1);
                return false;
            }
        } else {
            if (kotlin.text.q.N0(strM)) {
                UStateInputView uStateInputView3 = ((C0206i) B()).f1930e;
                String string3 = getString(R.string.account_cannot_be_empty);
                kotlin.jvm.internal.h.f(string3, "getString(...)");
                uStateInputView3.setErrorText(string3);
                uStateInputView3.setInputState(1);
                return false;
            }
            if (!new Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$").matches(strM)) {
                UStateInputView uStateInputView4 = ((C0206i) B()).f1930e;
                String string4 = getString(R.string.login_error_invalid_email);
                kotlin.jvm.internal.h.f(string4, "getString(...)");
                uStateInputView4.setErrorText(string4);
                uStateInputView4.setInputState(1);
                return false;
            }
        }
        if (kotlin.text.q.N0(strM3) && z10) {
            UStateInputView uStateInputView5 = ((C0206i) B()).f1931f;
            String string5 = getString(R.string.verification_code_empty);
            kotlin.jvm.internal.h.f(string5, "getString(...)");
            uStateInputView5.setErrorText(string5);
            uStateInputView5.setInputState(1);
            return false;
        }
        if (z10 && (4 > (length = strM3.length()) || length >= 9)) {
            UStateInputView uStateInputView6 = ((C0206i) B()).f1931f;
            String string6 = getString(R.string.login_error_invalid_verification_code);
            kotlin.jvm.internal.h.f(string6, "getString(...)");
            uStateInputView6.setErrorText(string6);
            uStateInputView6.setInputState(1);
            return false;
        }
        if (kotlin.text.q.N0(strM2) && z10) {
            UStateInputView uStateInputView7 = ((C0206i) B()).f1932g;
            String string7 = getString(R.string.password_empty);
            kotlin.jvm.internal.h.f(string7, "getString(...)");
            uStateInputView7.setErrorText(string7);
            uStateInputView7.setInputState(1);
            return false;
        }
        if (!z10 || F0.a.K(strM2)) {
            return true;
        }
        UStateInputView uStateInputView8 = ((C0206i) B()).f1932g;
        String string8 = getString(R.string.password_requirements);
        kotlin.jvm.internal.h.f(string8, "getString(...)");
        uStateInputView8.setErrorText(string8);
        uStateInputView8.setInputState(1);
        return false;
    }

    @Override // com.ugreen.iot.base.k, com.ugreen.iot.base.o, com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
    }

    @Override // com.ugreen.iot.base.f, p107i.AbstractActivityC1757j, androidx.fragment.app.M, android.app.Activity
    public final void onDestroy() {
        ((C1603x) this.f28885q.getValue()).a();
        CountDownTimer countDownTimer = this.f28884p;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f28884p = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public final void onResume() {
        super.onResume();
        o();
        if (kotlin.jvm.internal.h.b(this.c, "CN")) {
            ((C0206i) B()).f1930e.setHint(getString(R.string.phone_placeholder));
            ((C0206i) B()).f1930e.setInputType(2);
        } else {
            ((C0206i) B()).f1930e.setHint(getString(R.string.email_placeholder));
            ((C0206i) B()).f1930e.setInputType(1);
        }
        Lazy lazy = T.f28953a;
        String strA = T.a(kotlin.jvm.internal.h.b(this.c, "CN"));
        if (!strA.equals(I().i())) {
            I().f29099b.d(strA, "key_account_text");
            ((C0206i) B()).f1930e.setText(strA);
            ((C0206i) B()).f1930e.getEditText().setSelection(strA.length());
        }
        ((C1603x) this.f28885q.getValue()).c(I().i(), !kotlin.jvm.internal.h.b(this.c, "CN"));
    }

    @Override // com.ugreen.iot.base.o
    public final p015b1.a x() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_forgot_password, (ViewGroup) null, false);
        int i3 = R.id.emailSuggestionDismissLayer;
        View viewT = p095h3.d.t(R.id.emailSuggestionDismissLayer, viewInflate);
        if (viewT != null) {
            i3 = R.id.rvEmailSuffixSuggestion;
            RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.rvEmailSuffixSuggestion, viewInflate);
            if (recyclerView != null) {
                i3 = R.id.tvCompleteReset;
                UButton uButton = (UButton) p095h3.d.t(R.id.tvCompleteReset, viewInflate);
                if (uButton != null) {
                    i3 = R.id.usiAccount;
                    UStateInputView uStateInputView = (UStateInputView) p095h3.d.t(R.id.usiAccount, viewInflate);
                    if (uStateInputView != null) {
                        i3 = R.id.usiCode;
                        UStateInputView uStateInputView2 = (UStateInputView) p095h3.d.t(R.id.usiCode, viewInflate);
                        if (uStateInputView2 != null) {
                            i3 = R.id.usiPassword;
                            UStateInputView uStateInputView3 = (UStateInputView) p095h3.d.t(R.id.usiPassword, viewInflate);
                            if (uStateInputView3 != null) {
                                return new C0206i((ConstraintLayout) viewInflate, viewT, recyclerView, uButton, uStateInputView, uStateInputView2, uStateInputView3);
                            }
                        }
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
