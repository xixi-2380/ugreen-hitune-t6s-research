package com.ugreen.iot.ui.user;

import F9.C0218v;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0910d0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.AbstractC1141j;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.analytics.pro.az;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.dev.C1571j;
import com.ugreen.iot.utils.ResultCodeUtil$InputErrorType;
import com.ugreen.iot.utils.ResultCodeUtil$PasswordErrorUsage;
import com.ugreen.iot.viewModel.C1617f0;
import com.ugreen.iot.viewModel.s0;
import com.ugreen.uikit.widget.UListItemView;
import com.ugreen.uikit.widget.UStateInputView;
import com.ugreen.uikit.widget.UTermsView;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/user/RegisterActivity;", "Lcom/ugreen/iot/base/k;", "LF9/v;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RegisterActivity extends com.ugreen.iot.base.k {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f28943v = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final I2.b f28944n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Lazy f28945o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final I2.b f28946p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Lazy f28947q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Lazy f28948r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CountDownTimer f28949s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Lazy f28950t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final androidx.activity.result.f f28951u;

    public RegisterActivity() {
        super(1);
        com.ugreen.iot.ui.fragment.datamanager.j jVar = new com.ugreen.iot.ui.fragment.datamanager.j(15);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar = null;
        this.f28944n = new I2.b(lVar.b(C1617f0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.RegisterActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, jVar, new p051dc.a() { // from class: com.ugreen.iot.ui.user.RegisterActivity$special$$inlined$viewModels$default$3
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
        this.f28945o = kotlin.d.b(new f0(this, 0));
        this.f28946p = new I2.b(lVar.b(s0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.RegisterActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.RegisterActivity$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.k0 invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.RegisterActivity$special$$inlined$viewModels$default$6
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
        this.f28947q = kotlin.d.b(new f0(this, 2));
        this.f28948r = kotlin.d.b(new f0(this, 3));
        this.f28950t = kotlin.d.b(new f0(this, 4));
        this.f28951u = registerForActivityResult(new C0910d0(3), new d0(this));
    }

    public static void H(UStateInputView uStateInputView) {
        uStateInputView.setErrorText(null);
        if (uStateInputView.getInputState() == 1) {
            uStateInputView.setInputState(0);
        }
    }

    @Override // com.ugreen.iot.base.o
    public final void C() {
        K().f29221o.e(this, new C1571j(new g0(this, 5), 9));
        K().f29223q.e(this, new C1571j(new g0(this, 6), 9));
        K().f29217i.e(this, new C1571j(new g0(this, 0), 9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.ugreen.iot.base.o
    public final void D(Bundle bundle) {
        setTitle(getString(R.string.register_account));
        ((C0218v) B()).f2031e.setTermsText(I());
        s0 s0VarJ = J();
        long jCurrentTimeMillis = s0VarJ.j() == 0 ? 0L : s0VarJ.c - (System.currentTimeMillis() - s0VarJ.j());
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (jCurrentTimeMillis > 0) {
            CountDownTimer countDownTimer = this.f28949s;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.f28949s = new CountDownTimerC1592l(jCurrentTimeMillis, this, 4).start();
        } else if (J().j() > 0) {
            ((C0218v) B()).f2034h.setRightText(getString(R.string.resend_verification_code));
            ((C0218v) B()).f2034h.setInputState(0);
        }
        if (J().i().length() == 0) {
            s0 s0VarJ2 = J();
            Lazy lazy = T.f28953a;
            s0VarJ2.f29266b.d(T.a(kotlin.jvm.internal.h.b(this.c, "CN")), "key_account_text");
        }
        ((C0218v) B()).f2033g.setText(J().i());
        UStateInputView uStateInputView = ((C0218v) B()).f2034h;
        String str = (String) J().f29266b.b("key_code_text");
        if (str == null) {
            str = "";
        }
        uStateInputView.setText(str);
        UStateInputView uStateInputView2 = ((C0218v) B()).f2035i;
        String str2 = (String) J().f29266b.b("key_password_text");
        uStateInputView2.setText(str2 != null ? str2 : "");
        Boolean bool = (Boolean) J().f29266b.b("key_is_show_password");
        final int i3 = 1;
        if (bool != null ? bool.booleanValue() : false) {
            ((C0218v) B()).f2035i.setPasswordHide(false);
            ((C0218v) B()).f2035i.setRightIconRes(R.drawable.ic_uikit_visible_true);
        } else {
            ((C0218v) B()).f2035i.setPasswordHide(true);
            ((C0218v) B()).f2035i.setRightIconRes(R.drawable.ic_uikit_visible_false);
        }
        final int i10 = 2;
        ((C0218v) B()).c.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.e0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ RegisterActivity f28996b;

            {
                this.f28996b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                RegisterActivity registerActivity = this.f28996b;
                switch (i11) {
                    case 0:
                        int i12 = RegisterActivity.f28943v;
                        if (registerActivity.O(false)) {
                            if (!((C0218v) registerActivity.B()).f2031e.internalChecked) {
                                registerActivity.M(0);
                            } else {
                                registerActivity.K().y(registerActivity.c, kotlin.text.q.l1(String.valueOf(((C0218v) registerActivity.B()).f2033g.getText())).toString());
                            }
                        }
                        break;
                    case 1:
                        int i13 = RegisterActivity.f28943v;
                        Boolean bool2 = (Boolean) registerActivity.J().f29266b.b("key_is_show_password");
                        if (bool2 != null ? bool2.booleanValue() : false) {
                            ((C0218v) registerActivity.B()).f2035i.setPasswordHide(true);
                            ((C0218v) registerActivity.B()).f2035i.setRightIconRes(R.drawable.ic_uikit_visible_false);
                        } else {
                            ((C0218v) registerActivity.B()).f2035i.setPasswordHide(false);
                            ((C0218v) registerActivity.B()).f2035i.setRightIconRes(R.drawable.ic_uikit_visible_true);
                        }
                        s0 s0VarJ3 = registerActivity.J();
                        Boolean bool3 = (Boolean) registerActivity.J().f29266b.b("key_is_show_password");
                        s0VarJ3.f29266b.d(Boolean.valueOf(!(bool3 != null ? bool3.booleanValue() : false)), "key_is_show_password");
                        break;
                    default:
                        ((com.ugreen.iot.ui.dialog.u) registerActivity.f28945o.getValue()).b();
                        break;
                }
            }
        });
        UTermsView uTermsView = ((C0218v) B()).f2031e;
        Boolean bool2 = (Boolean) J().f29266b.b("key_is_agree");
        uTermsView.setTermsChecked(bool2 != null ? bool2.booleanValue() : false);
        ((C0218v) B()).f2031e.setOnTermsCheckedChangeListener(new d0(this));
        UStateInputView uStateInputView3 = ((C0218v) B()).f2034h;
        final Object[] objArr3 = objArr2 == true ? 1 : 0;
        uStateInputView3.setOnRightTextClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.e0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ RegisterActivity f28996b;

            {
                this.f28996b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = objArr3;
                RegisterActivity registerActivity = this.f28996b;
                switch (i11) {
                    case 0:
                        int i12 = RegisterActivity.f28943v;
                        if (registerActivity.O(false)) {
                            if (!((C0218v) registerActivity.B()).f2031e.internalChecked) {
                                registerActivity.M(0);
                            } else {
                                registerActivity.K().y(registerActivity.c, kotlin.text.q.l1(String.valueOf(((C0218v) registerActivity.B()).f2033g.getText())).toString());
                            }
                        }
                        break;
                    case 1:
                        int i13 = RegisterActivity.f28943v;
                        Boolean bool3 = (Boolean) registerActivity.J().f29266b.b("key_is_show_password");
                        if (bool3 != null ? bool3.booleanValue() : false) {
                            ((C0218v) registerActivity.B()).f2035i.setPasswordHide(true);
                            ((C0218v) registerActivity.B()).f2035i.setRightIconRes(R.drawable.ic_uikit_visible_false);
                        } else {
                            ((C0218v) registerActivity.B()).f2035i.setPasswordHide(false);
                            ((C0218v) registerActivity.B()).f2035i.setRightIconRes(R.drawable.ic_uikit_visible_true);
                        }
                        s0 s0VarJ3 = registerActivity.J();
                        Boolean bool4 = (Boolean) registerActivity.J().f29266b.b("key_is_show_password");
                        s0VarJ3.f29266b.d(Boolean.valueOf(!(bool4 != null ? bool4.booleanValue() : false)), "key_is_show_password");
                        break;
                    default:
                        ((com.ugreen.iot.ui.dialog.u) registerActivity.f28945o.getValue()).b();
                        break;
                }
            }
        });
        ((C0218v) B()).f2035i.setOnRightIconClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.e0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ RegisterActivity f28996b;

            {
                this.f28996b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i3;
                RegisterActivity registerActivity = this.f28996b;
                switch (i11) {
                    case 0:
                        int i12 = RegisterActivity.f28943v;
                        if (registerActivity.O(false)) {
                            if (!((C0218v) registerActivity.B()).f2031e.internalChecked) {
                                registerActivity.M(0);
                            } else {
                                registerActivity.K().y(registerActivity.c, kotlin.text.q.l1(String.valueOf(((C0218v) registerActivity.B()).f2033g.getText())).toString());
                            }
                        }
                        break;
                    case 1:
                        int i13 = RegisterActivity.f28943v;
                        Boolean bool3 = (Boolean) registerActivity.J().f29266b.b("key_is_show_password");
                        if (bool3 != null ? bool3.booleanValue() : false) {
                            ((C0218v) registerActivity.B()).f2035i.setPasswordHide(true);
                            ((C0218v) registerActivity.B()).f2035i.setRightIconRes(R.drawable.ic_uikit_visible_false);
                        } else {
                            ((C0218v) registerActivity.B()).f2035i.setPasswordHide(false);
                            ((C0218v) registerActivity.B()).f2035i.setRightIconRes(R.drawable.ic_uikit_visible_true);
                        }
                        s0 s0VarJ3 = registerActivity.J();
                        Boolean bool4 = (Boolean) registerActivity.J().f29266b.b("key_is_show_password");
                        s0VarJ3.f29266b.d(Boolean.valueOf(!(bool4 != null ? bool4.booleanValue() : false)), "key_is_show_password");
                        break;
                    default:
                        ((com.ugreen.iot.ui.dialog.u) registerActivity.f28945o.getValue()).b();
                        break;
                }
            }
        });
        ((C0218v) B()).f2031e.setOnActionClickListener(new K(this, 1));
        ((C0218v) B()).f2033g.setOnTextChangedListener(new g0(this, i3));
        ((C0218v) B()).f2033g.getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: com.ugreen.iot.ui.user.c0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ RegisterActivity f28989b;

            {
                this.f28989b = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                int i11;
                int i12 = i3;
                RegisterActivity registerActivity = this.f28989b;
                switch (i12) {
                    case 0:
                        int i13 = RegisterActivity.f28943v;
                        if (!z10) {
                            String strM = AbstractC1141j.m(((C0218v) registerActivity.B()).f2035i);
                            if (strM.length() > 0 && !F0.a.K(strM)) {
                                UStateInputView uStateInputView4 = ((C0218v) registerActivity.B()).f2035i;
                                String string = registerActivity.getString(R.string.password_requirements);
                                kotlin.jvm.internal.h.f(string, "getString(...)");
                                uStateInputView4.setErrorText(string);
                                uStateInputView4.setInputState(1);
                                break;
                            }
                        }
                        break;
                    case 1:
                        Lazy lazy2 = registerActivity.f28950t;
                        int i14 = RegisterActivity.f28943v;
                        if (!z10) {
                            ((C1603x) lazy2.getValue()).b();
                            String strM2 = AbstractC1141j.m(((C0218v) registerActivity.B()).f2033g);
                            if (strM2.length() != 0 && !kotlin.text.q.N0(registerActivity.c)) {
                                if (kotlin.jvm.internal.h.b(registerActivity.c, "CN")) {
                                    if (!new Regex("^(1[3-9]\\d{9})$").matches(strM2)) {
                                        i11 = R.string.login_error_invalid_phone;
                                    }
                                } else if (!new Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$").matches(strM2)) {
                                    i11 = R.string.login_error_invalid_email;
                                }
                                UStateInputView uStateInputView5 = ((C0218v) registerActivity.B()).f2033g;
                                String string2 = registerActivity.getString(i11);
                                kotlin.jvm.internal.h.f(string2, "getString(...)");
                                uStateInputView5.setErrorText(string2);
                                uStateInputView5.setInputState(1);
                            }
                        } else {
                            ((C1603x) lazy2.getValue()).c(registerActivity.J().i(), !kotlin.jvm.internal.h.b(registerActivity.c, "CN"));
                        }
                        break;
                    default:
                        int i15 = RegisterActivity.f28943v;
                        if (!z10) {
                            String strM3 = AbstractC1141j.m(((C0218v) registerActivity.B()).f2034h);
                            if (strM3.length() > 0) {
                                int length = strM3.length();
                                if (4 > length || length >= 9) {
                                    UStateInputView usiCode = ((C0218v) registerActivity.B()).f2034h;
                                    kotlin.jvm.internal.h.f(usiCode, "usiCode");
                                    String string3 = registerActivity.getString(R.string.login_error_invalid_verification_code);
                                    kotlin.jvm.internal.h.f(string3, "getString(...)");
                                    usiCode.setErrorText(string3);
                                    usiCode.setInputState(1);
                                }
                            }
                        }
                        break;
                }
            }
        });
        ((C0218v) B()).f2035i.setOnTextChangedListener(new g0(this, i10));
        ((C0218v) B()).f2034h.setOnTextChangedListener(new g0(this, 3));
        ((C0218v) B()).f2034h.getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: com.ugreen.iot.ui.user.c0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ RegisterActivity f28989b;

            {
                this.f28989b = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                int i11;
                int i12 = i10;
                RegisterActivity registerActivity = this.f28989b;
                switch (i12) {
                    case 0:
                        int i13 = RegisterActivity.f28943v;
                        if (!z10) {
                            String strM = AbstractC1141j.m(((C0218v) registerActivity.B()).f2035i);
                            if (strM.length() > 0 && !F0.a.K(strM)) {
                                UStateInputView uStateInputView4 = ((C0218v) registerActivity.B()).f2035i;
                                String string = registerActivity.getString(R.string.password_requirements);
                                kotlin.jvm.internal.h.f(string, "getString(...)");
                                uStateInputView4.setErrorText(string);
                                uStateInputView4.setInputState(1);
                                break;
                            }
                        }
                        break;
                    case 1:
                        Lazy lazy2 = registerActivity.f28950t;
                        int i14 = RegisterActivity.f28943v;
                        if (!z10) {
                            ((C1603x) lazy2.getValue()).b();
                            String strM2 = AbstractC1141j.m(((C0218v) registerActivity.B()).f2033g);
                            if (strM2.length() != 0 && !kotlin.text.q.N0(registerActivity.c)) {
                                if (kotlin.jvm.internal.h.b(registerActivity.c, "CN")) {
                                    if (!new Regex("^(1[3-9]\\d{9})$").matches(strM2)) {
                                        i11 = R.string.login_error_invalid_phone;
                                    }
                                } else if (!new Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$").matches(strM2)) {
                                    i11 = R.string.login_error_invalid_email;
                                }
                                UStateInputView uStateInputView5 = ((C0218v) registerActivity.B()).f2033g;
                                String string2 = registerActivity.getString(i11);
                                kotlin.jvm.internal.h.f(string2, "getString(...)");
                                uStateInputView5.setErrorText(string2);
                                uStateInputView5.setInputState(1);
                            }
                        } else {
                            ((C1603x) lazy2.getValue()).c(registerActivity.J().i(), !kotlin.jvm.internal.h.b(registerActivity.c, "CN"));
                        }
                        break;
                    default:
                        int i15 = RegisterActivity.f28943v;
                        if (!z10) {
                            String strM3 = AbstractC1141j.m(((C0218v) registerActivity.B()).f2034h);
                            if (strM3.length() > 0) {
                                int length = strM3.length();
                                if (4 > length || length >= 9) {
                                    UStateInputView usiCode = ((C0218v) registerActivity.B()).f2034h;
                                    kotlin.jvm.internal.h.f(usiCode, "usiCode");
                                    String string3 = registerActivity.getString(R.string.login_error_invalid_verification_code);
                                    kotlin.jvm.internal.h.f(string3, "getString(...)");
                                    usiCode.setErrorText(string3);
                                    usiCode.setInputState(1);
                                }
                            }
                        }
                        break;
                }
            }
        });
        EditText editText = ((C0218v) B()).f2035i.getEditText();
        final Object[] objArr4 = objArr == true ? 1 : 0;
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: com.ugreen.iot.ui.user.c0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ RegisterActivity f28989b;

            {
                this.f28989b = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                int i11;
                int i12 = objArr4;
                RegisterActivity registerActivity = this.f28989b;
                switch (i12) {
                    case 0:
                        int i13 = RegisterActivity.f28943v;
                        if (!z10) {
                            String strM = AbstractC1141j.m(((C0218v) registerActivity.B()).f2035i);
                            if (strM.length() > 0 && !F0.a.K(strM)) {
                                UStateInputView uStateInputView4 = ((C0218v) registerActivity.B()).f2035i;
                                String string = registerActivity.getString(R.string.password_requirements);
                                kotlin.jvm.internal.h.f(string, "getString(...)");
                                uStateInputView4.setErrorText(string);
                                uStateInputView4.setInputState(1);
                                break;
                            }
                        }
                        break;
                    case 1:
                        Lazy lazy2 = registerActivity.f28950t;
                        int i14 = RegisterActivity.f28943v;
                        if (!z10) {
                            ((C1603x) lazy2.getValue()).b();
                            String strM2 = AbstractC1141j.m(((C0218v) registerActivity.B()).f2033g);
                            if (strM2.length() != 0 && !kotlin.text.q.N0(registerActivity.c)) {
                                if (kotlin.jvm.internal.h.b(registerActivity.c, "CN")) {
                                    if (!new Regex("^(1[3-9]\\d{9})$").matches(strM2)) {
                                        i11 = R.string.login_error_invalid_phone;
                                    }
                                } else if (!new Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$").matches(strM2)) {
                                    i11 = R.string.login_error_invalid_email;
                                }
                                UStateInputView uStateInputView5 = ((C0218v) registerActivity.B()).f2033g;
                                String string2 = registerActivity.getString(i11);
                                kotlin.jvm.internal.h.f(string2, "getString(...)");
                                uStateInputView5.setErrorText(string2);
                                uStateInputView5.setInputState(1);
                            }
                        } else {
                            ((C1603x) lazy2.getValue()).c(registerActivity.J().i(), !kotlin.jvm.internal.h.b(registerActivity.c, "CN"));
                        }
                        break;
                    default:
                        int i15 = RegisterActivity.f28943v;
                        if (!z10) {
                            String strM3 = AbstractC1141j.m(((C0218v) registerActivity.B()).f2034h);
                            if (strM3.length() > 0) {
                                int length = strM3.length();
                                if (4 > length || length >= 9) {
                                    UStateInputView usiCode = ((C0218v) registerActivity.B()).f2034h;
                                    kotlin.jvm.internal.h.f(usiCode, "usiCode");
                                    String string3 = registerActivity.getString(R.string.login_error_invalid_verification_code);
                                    kotlin.jvm.internal.h.f(string3, "getString(...)");
                                    usiCode.setErrorText(string3);
                                    usiCode.setInputState(1);
                                }
                            }
                        }
                        break;
                }
            }
        });
        if (Build.VERSION.SDK_INT >= 35) {
            ((C0218v) B()).f2033g.getEditText().setLocalePreferredLineHeightForMinimumUsed(false);
            ((C0218v) B()).f2034h.getEditText().setLocalePreferredLineHeightForMinimumUsed(false);
            ((C0218v) B()).f2035i.getEditText().setLocalePreferredLineHeightForMinimumUsed(false);
        }
        UTermsView uTermsView2 = ((C0218v) B()).f2031e;
        Boolean bool3 = (Boolean) J().f29266b.b("key_is_agree");
        uTermsView2.setTermsChecked(bool3 != null ? bool3.booleanValue() : false);
    }

    public final SpannableString I() {
        String string = getString(R.string.user_agreement);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        String string2 = getString(R.string.privacy_policy);
        kotlin.jvm.internal.h.f(string2, "getString(...)");
        String string3 = getString(R.string.personal_info_collection);
        kotlin.jvm.internal.h.f(string3, "getString(...)");
        String string4 = getString(R.string.read_and_continue, string, string2, string3);
        kotlin.jvm.internal.h.f(string4, "getString(...)");
        SpannableString spannableString = new SpannableString(string4);
        int color = getColor(R.color.color_font_secondary);
        int color2 = getColor(R.color.color_font_primary);
        spannableString.setSpan(new ForegroundColorSpan(color), 0, string4.length(), 33);
        for (Pair pair : kotlin.collections.t.b0(new Pair(string, new f0(this, 5)), new Pair(string2, new f0(this, 6)), new Pair(string3, new f0(this, 7)))) {
            Object objComponent1 = pair.component1();
            kotlin.jvm.internal.h.f(objComponent1, "component1(...)");
            String str = (String) objComponent1;
            p051dc.a aVar = (p051dc.a) pair.component2();
            int iL0 = kotlin.text.q.L0(string4, str, 0, false, 6);
            if (iL0 >= 0) {
                int length = str.length() + iL0;
                spannableString.setSpan(new ForegroundColorSpan(color2), iL0, length, 33);
                spannableString.setSpan(new com.ugreen.iot.ui.f(aVar, color2, 4), iL0, length, 33);
            }
        }
        return spannableString;
    }

    public final s0 J() {
        return (s0) this.f28946p.getValue();
    }

    public final C1617f0 K() {
        return (C1617f0) this.f28944n.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    public final void L(String str, String str2) {
        String str3;
        String str4 = com.ugreen.common.g.f27622B;
        String language = Locale.getDefault().getLanguage();
        MMKV mmkv = this.f28352b;
        String strJ = mmkv.j(str4, language);
        String strJ2 = mmkv.j(az.f24035O, "");
        if (strJ2 == null) {
            strJ2 = "";
        }
        String strJ3 = mmkv.j("countryEn", "");
        if (strJ3 == null) {
            strJ3 = "";
        }
        if (kotlin.text.q.z0(strJ == null ? "zh" : strJ, "zh", false)) {
            str3 = strJ2;
        } else {
            if (kotlin.text.q.z0(strJ != null ? strJ : "zh", "zh-Hans", false)) {
                str3 = strJ2;
            } else {
                str3 = strJ3;
            }
        }
        boolean z10 = com.ugreen.common.l.f27667a;
        String strJ4 = mmkv.j("nickName", "");
        String strJ5 = mmkv.j("account", "");
        String strJ6 = mmkv.j("countryId", "");
        String strJ7 = mmkv.j("countryCode", "");
        String strJ8 = mmkv.j(ak.f23976a, "");
        String str5 = this.c;
        String str6 = this.f28353d;
        String str7 = this.f28355f;
        String strJ9 = mmkv.j("userId", "");
        StringBuilder sbO = androidx.media3.common.d.o("source=", str, ", nickName=", strJ4, ", account=");
        D0.c.C(sbO, strJ5, ", countryText=", str3, ", country=");
        D0.c.C(sbO, strJ2, ", countryEn=", strJ3, ", countryId=");
        D0.c.C(sbO, strJ6, ", countryCode=", strJ7, ", appUrl=");
        D0.c.C(sbO, strJ8, ", language=", strJ, ", mCountryCode=");
        D0.c.C(sbO, str5, ", mLanguage=", str6, ", mBaseUrl=");
        D0.c.C(sbO, str7, ", userId=", strJ9, ", ");
        sbO.append(str2);
        Log.d("AccountEnvTrace", sbO.toString());
    }

    public final void M(int i3) {
        com.ugreen.uikit.dialog.P pA = com.ugreen.uikit.dialog.e0.a(getString(R.string.tip), 0, false, 0, 0, I(), 0, getString(R.string.agree_and_continue), 0, getString(R.string.cancel), null, 4191678);
        AbstractC0924k0 supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
        com.ugreen.uikit.dialog.P.H(pA, supportFragmentManager, null, null, new M(this, i3, 1), 14);
    }

    public final boolean N(int i3) {
        ResultCodeUtil$InputErrorType resultCodeUtil$InputErrorTypeF = com.ugreen.iot.utils.b.f(i3);
        int i10 = resultCodeUtil$InputErrorTypeF == null ? -1 : h0.f29007a[resultCodeUtil$InputErrorTypeF.ordinal()];
        if (i10 == -1) {
            return false;
        }
        if (i10 == 1) {
            UStateInputView uStateInputView = ((C0218v) B()).f2035i;
            String string = getString(com.ugreen.iot.utils.b.e(i3, ResultCodeUtil$PasswordErrorUsage.NEW_PASSWORD));
            kotlin.jvm.internal.h.f(string, "getString(...)");
            uStateInputView.setErrorText(string);
            uStateInputView.setInputState(1);
            return true;
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        UStateInputView uStateInputView2 = ((C0218v) B()).f2034h;
        String string2 = getString(com.ugreen.iot.utils.b.e(i3, ResultCodeUtil$PasswordErrorUsage.LOGIN));
        kotlin.jvm.internal.h.f(string2, "getString(...)");
        uStateInputView2.setErrorText(string2);
        uStateInputView2.setInputState(1);
        return true;
    }

    public final boolean O(boolean z10) {
        int length;
        H(((C0218v) B()).f2033g);
        H(((C0218v) B()).f2034h);
        H(((C0218v) B()).f2035i);
        String strM = AbstractC1141j.m(((C0218v) B()).f2033g);
        String strM2 = AbstractC1141j.m(((C0218v) B()).f2035i);
        String strM3 = AbstractC1141j.m(((C0218v) B()).f2034h);
        if (kotlin.text.q.N0(this.c)) {
            UStateInputView uStateInputView = ((C0218v) B()).f2033g;
            String string = getString(R.string.please_select_country);
            kotlin.jvm.internal.h.f(string, "getString(...)");
            uStateInputView.setErrorText(string);
            uStateInputView.setInputState(1);
            return false;
        }
        if (this.c.equals("CN")) {
            if (kotlin.text.q.N0(strM)) {
                UStateInputView uStateInputView2 = ((C0218v) B()).f2033g;
                String string2 = getString(R.string.account_cannot_be_empty);
                kotlin.jvm.internal.h.f(string2, "getString(...)");
                uStateInputView2.setErrorText(string2);
                uStateInputView2.setInputState(1);
                return false;
            }
            if (!new Regex("^(1[3-9]\\d{9})$").matches(strM)) {
                UStateInputView uStateInputView3 = ((C0218v) B()).f2033g;
                String string3 = getString(R.string.login_error_invalid_phone);
                kotlin.jvm.internal.h.f(string3, "getString(...)");
                uStateInputView3.setErrorText(string3);
                uStateInputView3.setInputState(1);
                return false;
            }
        } else {
            if (kotlin.text.q.N0(strM)) {
                UStateInputView uStateInputView4 = ((C0218v) B()).f2033g;
                String string4 = getString(R.string.account_cannot_be_empty);
                kotlin.jvm.internal.h.f(string4, "getString(...)");
                uStateInputView4.setErrorText(string4);
                uStateInputView4.setInputState(1);
                return false;
            }
            if (!new Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$").matches(strM)) {
                UStateInputView uStateInputView5 = ((C0218v) B()).f2033g;
                String string5 = getString(R.string.login_error_invalid_email);
                kotlin.jvm.internal.h.f(string5, "getString(...)");
                uStateInputView5.setErrorText(string5);
                uStateInputView5.setInputState(1);
                return false;
            }
        }
        if (kotlin.text.q.N0(strM3) && z10) {
            UStateInputView uStateInputView6 = ((C0218v) B()).f2034h;
            String string6 = getString(R.string.verification_code_empty);
            kotlin.jvm.internal.h.f(string6, "getString(...)");
            uStateInputView6.setErrorText(string6);
            uStateInputView6.setInputState(1);
            return false;
        }
        if (z10 && (4 > (length = strM3.length()) || length >= 9)) {
            UStateInputView uStateInputView7 = ((C0218v) B()).f2034h;
            String string7 = getString(R.string.login_error_invalid_verification_code);
            kotlin.jvm.internal.h.f(string7, "getString(...)");
            uStateInputView7.setErrorText(string7);
            uStateInputView7.setInputState(1);
            return false;
        }
        if (kotlin.text.q.N0(strM2) && z10) {
            UStateInputView uStateInputView8 = ((C0218v) B()).f2035i;
            String string8 = getString(R.string.password_empty);
            kotlin.jvm.internal.h.f(string8, "getString(...)");
            uStateInputView8.setErrorText(string8);
            uStateInputView8.setInputState(1);
            return false;
        }
        if (!z10 || F0.a.K(strM2)) {
            return true;
        }
        UStateInputView uStateInputView9 = ((C0218v) B()).f2035i;
        String string9 = getString(R.string.password_requirements);
        kotlin.jvm.internal.h.f(string9, "getString(...)");
        uStateInputView9.setErrorText(string9);
        uStateInputView9.setInputState(1);
        return false;
    }

    @Override // com.ugreen.iot.base.k, com.ugreen.iot.base.o, com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
    }

    @Override // com.ugreen.iot.base.f, p107i.AbstractActivityC1757j, androidx.fragment.app.M, android.app.Activity
    public final void onDestroy() {
        ((C1603x) this.f28950t.getValue()).a();
        CountDownTimer countDownTimer = this.f28949s;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f28949s = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public final void onResume() {
        super.onResume();
        MMKV mmkv = this.f28352b;
        String strJ = mmkv.j(az.f24035O, "");
        String strJ2 = mmkv.j("countryEn", "");
        String strJ3 = mmkv.j(com.ugreen.common.g.f27622B, Locale.getDefault().getLanguage());
        String displayCountry = Locale.getDefault().getDisplayCountry();
        if (kotlin.text.x.n0(strJ, "", false)) {
            ((C0218v) B()).c.setTitle(displayCountry);
        } else {
            kotlin.jvm.internal.h.d(strJ3);
            if (kotlin.text.q.z0(strJ3, "zh", false) || kotlin.text.q.z0(strJ3, "zh-Hans", false)) {
                ((C0218v) B()).c.setTitle(strJ);
            } else {
                ((C0218v) B()).c.setTitle(strJ2);
            }
        }
        o();
        if (this.c.equals("CN")) {
            ((C0218v) B()).f2033g.setHint(getString(R.string.phone_placeholder));
            ((C0218v) B()).f2033g.setInputType(2);
        } else {
            ((C0218v) B()).f2033g.setHint(getString(R.string.email_placeholder));
            ((C0218v) B()).f2033g.setInputType(1);
        }
        Lazy lazy = T.f28953a;
        String strA = T.a(kotlin.jvm.internal.h.b(this.c, "CN"));
        if (!strA.equals(J().i())) {
            J().f29266b.d(strA, "key_account_text");
            ((C0218v) B()).f2033g.setText(strA);
            ((C0218v) B()).f2033g.getEditText().setSelection(strA.length());
        }
        ((C1603x) this.f28950t.getValue()).c(J().i(), !kotlin.jvm.internal.h.b(this.c, "CN"));
    }

    @Override // com.ugreen.iot.base.o
    public final p015b1.a x() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_register, (ViewGroup) null, false);
        int i3 = R.id.emailSuggestionDismissLayer;
        View viewT = p095h3.d.t(R.id.emailSuggestionDismissLayer, viewInflate);
        if (viewT != null) {
            i3 = R.id.livCountryRegion;
            UListItemView uListItemView = (UListItemView) p095h3.d.t(R.id.livCountryRegion, viewInflate);
            if (uListItemView != null) {
                i3 = R.id.rvEmailSuffixSuggestion;
                RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.rvEmailSuffixSuggestion, viewInflate);
                if (recyclerView != null) {
                    i3 = R.id.termsRegister;
                    UTermsView uTermsView = (UTermsView) p095h3.d.t(R.id.termsRegister, viewInflate);
                    if (uTermsView != null) {
                        i3 = R.id.tvTipStorage;
                        TextView textView = (TextView) p095h3.d.t(R.id.tvTipStorage, viewInflate);
                        if (textView != null) {
                            i3 = R.id.usiAccount;
                            UStateInputView uStateInputView = (UStateInputView) p095h3.d.t(R.id.usiAccount, viewInflate);
                            if (uStateInputView != null) {
                                i3 = R.id.usiCode;
                                UStateInputView uStateInputView2 = (UStateInputView) p095h3.d.t(R.id.usiCode, viewInflate);
                                if (uStateInputView2 != null) {
                                    i3 = R.id.usiPassword;
                                    UStateInputView uStateInputView3 = (UStateInputView) p095h3.d.t(R.id.usiPassword, viewInflate);
                                    if (uStateInputView3 != null) {
                                        return new C0218v((ConstraintLayout) viewInflate, viewT, uListItemView, recyclerView, uTermsView, textView, uStateInputView, uStateInputView2, uStateInputView3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }
}
