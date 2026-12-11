package com.ugreen.iot.ui.user;

import F9.C0209l;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0910d0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.analytics.pro.az;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.EnvData;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.dev.C1571j;
import com.ugreen.iot.utils.ResultCodeUtil$InputErrorType;
import com.ugreen.iot.utils.ResultCodeUtil$PasswordErrorUsage;
import com.ugreen.iot.viewModel.C1613d0;
import com.ugreen.iot.viewModel.C1617f0;
import com.ugreen.iot.viewModel.C1635t;
import com.ugreen.uikit.widget.UStateInputView;
import com.ugreen.uikit.widget.UTermsView;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/user/LoginActivity;", "Lcom/ugreen/iot/base/f;", "<init>", "()V", "com/ugreen/iot/ui/user/O", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoginActivity extends com.ugreen.iot.base.f {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f28905u = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0209l f28906i;
    public final I2.b j;
    public final I2.b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final I2.b f28907l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f28908m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Lazy f28909n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CountDownTimer f28910o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Lazy f28911p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final androidx.activity.result.f f28912q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Lazy f28913r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f28914s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final androidx.activity.result.f f28915t;

    public LoginActivity() {
        com.ugreen.iot.ui.fragment.datamanager.j jVar = new com.ugreen.iot.ui.fragment.datamanager.j(10);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar = null;
        this.j = new I2.b(lVar.b(C1617f0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.LoginActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, jVar, new p051dc.a() { // from class: com.ugreen.iot.ui.user.LoginActivity$special$$inlined$viewModels$default$3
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
        this.k = new I2.b(lVar.b(C1635t.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.LoginActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, new com.ugreen.iot.ui.fragment.datamanager.j(11), new p051dc.a() { // from class: com.ugreen.iot.ui.user.LoginActivity$special$$inlined$viewModels$default$6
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
        this.f28907l = new I2.b(lVar.b(C1613d0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.LoginActivity$special$$inlined$viewModels$default$8
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.LoginActivity$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.k0 invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.LoginActivity$special$$inlined$viewModels$default$9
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
        this.f28908m = kotlin.d.b(new J(this, 3));
        this.f28909n = kotlin.d.b(new J(this, 6));
        this.f28911p = kotlin.d.b(new J(this, 7));
        this.f28912q = registerForActivityResult(new C0910d0(3), new H(this, 1));
        this.f28913r = kotlin.d.b(new J(this, 8));
        this.f28914s = "";
        this.f28915t = registerForActivityResult(new C0910d0(3), new H(this, 2));
        registerForActivityResult(new C0910d0(3), new H(this, 3));
    }

    public static void x(UStateInputView uStateInputView) {
        uStateInputView.setErrorText(null);
        if (uStateInputView.getInputState() == 1) {
            uStateInputView.setInputState(0);
        }
    }

    public final C1613d0 A() {
        return (C1613d0) this.f28907l.getValue();
    }

    public final C1617f0 B() {
        return (C1617f0) this.j.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    public final void C(String str, String str2) {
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
        String strJ4 = mmkv.j("countryCode", "");
        if (strJ4 == null) {
            strJ4 = "";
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
        String strJ5 = mmkv.j("nickName", "");
        String strJ6 = mmkv.j("account", "");
        String strJ7 = mmkv.j("countryId", "");
        String strJ8 = mmkv.j(ak.f23976a, "");
        String str5 = this.c;
        String str6 = this.f28914s;
        String str7 = this.f28355f;
        String strJ9 = mmkv.j("userId", "");
        StringBuilder sbO = androidx.media3.common.d.o("source=", str, ", nickName=", strJ5, ", account=");
        D0.c.C(sbO, strJ6, ", countryText=", str3, ", country=");
        D0.c.C(sbO, strJ2, ", countryEn=", strJ3, ", countryId=");
        D0.c.C(sbO, strJ7, ", userCountryCode=", strJ4, ", appUrl=");
        D0.c.C(sbO, strJ8, ", language=", strJ, ", mCountryCode=");
        D0.c.C(sbO, str5, ", mCountry=", str6, ", mBaseUrl=");
        D0.c.C(sbO, str7, ", userId=", strJ9, ", ");
        sbO.append(str2);
        Log.d("AccountEnvTrace", sbO.toString());
    }

    public final void D(int i3) {
        com.ugreen.uikit.dialog.P pA = com.ugreen.uikit.dialog.e0.a(getString(R.string.tip), 0, false, 0, 0, y(), 0, getString(R.string.agree_and_continue), 0, getString(R.string.cancel), null, 4191678);
        AbstractC0924k0 supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
        com.ugreen.uikit.dialog.P.H(pA, supportFragmentManager, null, null, new M(this, i3, 0), 14);
    }

    public final void E() {
        C0209l c0209l = this.f28906i;
        if (c0209l == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ((UStateInputView) c0209l.j).setRightText(getString(R.string.resend_verification_code));
        C0209l c0209l2 = this.f28906i;
        if (c0209l2 != null) {
            ((UStateInputView) c0209l2.j).setRightTextDisabled(false);
        } else {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
    }

    public final boolean F(int i3) {
        ResultCodeUtil$InputErrorType resultCodeUtil$InputErrorTypeF = com.ugreen.iot.utils.b.f(i3);
        int i10 = resultCodeUtil$InputErrorTypeF == null ? -1 : P.f28922a[resultCodeUtil$InputErrorTypeF.ordinal()];
        if (i10 == -1) {
            return false;
        }
        if (i10 == 1) {
            C0209l c0209l = this.f28906i;
            if (c0209l == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            UStateInputView uStateInputView = (UStateInputView) c0209l.k;
            String string = getString(com.ugreen.iot.utils.b.e(i3, ResultCodeUtil$PasswordErrorUsage.LOGIN));
            kotlin.jvm.internal.h.f(string, "getString(...)");
            uStateInputView.setErrorText(string);
            uStateInputView.setInputState(1);
            return true;
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        C0209l c0209l2 = this.f28906i;
        if (c0209l2 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        UStateInputView uStateInputView2 = (UStateInputView) c0209l2.j;
        String string2 = getString(com.ugreen.iot.utils.b.e(i3, ResultCodeUtil$PasswordErrorUsage.LOGIN));
        kotlin.jvm.internal.h.f(string2, "getString(...)");
        uStateInputView2.setErrorText(string2);
        uStateInputView2.setInputState(1);
        return true;
    }

    public final boolean G(boolean z10) {
        C0209l c0209l = this.f28906i;
        if (c0209l == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        x((UStateInputView) c0209l.f1950l);
        C0209l c0209l2 = this.f28906i;
        if (c0209l2 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        x((UStateInputView) c0209l2.k);
        C0209l c0209l3 = this.f28906i;
        if (c0209l3 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        x((UStateInputView) c0209l3.j);
        C0209l c0209l4 = this.f28906i;
        if (c0209l4 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        String strM = AbstractC1141j.m((UStateInputView) c0209l4.f1950l);
        C0209l c0209l5 = this.f28906i;
        if (c0209l5 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        String strM2 = AbstractC1141j.m((UStateInputView) c0209l5.k);
        C0209l c0209l6 = this.f28906i;
        if (c0209l6 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        String code = AbstractC1141j.m((UStateInputView) c0209l6.j);
        if (kotlin.text.q.N0(this.c)) {
            C0209l c0209l7 = this.f28906i;
            if (c0209l7 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            UStateInputView uStateInputView = (UStateInputView) c0209l7.f1950l;
            String string = getString(R.string.please_select_country);
            kotlin.jvm.internal.h.f(string, "getString(...)");
            uStateInputView.setErrorText(string);
            uStateInputView.setInputState(1);
            return false;
        }
        if (this.c.equals("CN")) {
            if (kotlin.text.q.N0(strM)) {
                C0209l c0209l8 = this.f28906i;
                if (c0209l8 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                UStateInputView uStateInputView2 = (UStateInputView) c0209l8.f1950l;
                String string2 = getString(R.string.account_cannot_be_empty);
                kotlin.jvm.internal.h.f(string2, "getString(...)");
                uStateInputView2.setErrorText(string2);
                uStateInputView2.setInputState(1);
                return false;
            }
            if (!new Regex("^(1[3-9]\\d{9})$").matches(strM)) {
                C0209l c0209l9 = this.f28906i;
                if (c0209l9 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                UStateInputView uStateInputView3 = (UStateInputView) c0209l9.f1950l;
                String string3 = getString(R.string.login_error_invalid_phone);
                kotlin.jvm.internal.h.f(string3, "getString(...)");
                uStateInputView3.setErrorText(string3);
                uStateInputView3.setInputState(1);
                return false;
            }
            if (A().k() == 0 && kotlin.text.q.N0(strM2)) {
                C0209l c0209l10 = this.f28906i;
                if (c0209l10 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                UStateInputView uStateInputView4 = (UStateInputView) c0209l10.k;
                String string4 = getString(R.string.password_empty);
                kotlin.jvm.internal.h.f(string4, "getString(...)");
                uStateInputView4.setErrorText(string4);
                uStateInputView4.setInputState(1);
                return false;
            }
            if (A().k() == 1 && kotlin.text.q.N0(code) && z10) {
                C0209l c0209l11 = this.f28906i;
                if (c0209l11 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                UStateInputView uStateInputView5 = (UStateInputView) c0209l11.j;
                String string5 = getString(R.string.verification_code_empty);
                kotlin.jvm.internal.h.f(string5, "getString(...)");
                uStateInputView5.setErrorText(string5);
                uStateInputView5.setInputState(1);
                return false;
            }
        } else {
            if (kotlin.text.q.N0(strM)) {
                C0209l c0209l12 = this.f28906i;
                if (c0209l12 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                UStateInputView uStateInputView6 = (UStateInputView) c0209l12.f1950l;
                String string6 = getString(R.string.account_cannot_be_empty);
                kotlin.jvm.internal.h.f(string6, "getString(...)");
                uStateInputView6.setErrorText(string6);
                uStateInputView6.setInputState(1);
                return false;
            }
            if (!new Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$").matches(strM)) {
                C0209l c0209l13 = this.f28906i;
                if (c0209l13 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                UStateInputView uStateInputView7 = (UStateInputView) c0209l13.f1950l;
                String string7 = getString(R.string.login_error_invalid_email);
                kotlin.jvm.internal.h.f(string7, "getString(...)");
                uStateInputView7.setErrorText(string7);
                uStateInputView7.setInputState(1);
                return false;
            }
            if (A().k() == 0 && kotlin.text.q.N0(strM2)) {
                C0209l c0209l14 = this.f28906i;
                if (c0209l14 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                UStateInputView uStateInputView8 = (UStateInputView) c0209l14.k;
                String string8 = getString(R.string.password_empty);
                kotlin.jvm.internal.h.f(string8, "getString(...)");
                uStateInputView8.setErrorText(string8);
                uStateInputView8.setInputState(1);
                return false;
            }
            if (A().k() == 1 && kotlin.text.q.N0(code) && z10) {
                C0209l c0209l15 = this.f28906i;
                if (c0209l15 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                UStateInputView uStateInputView9 = (UStateInputView) c0209l15.j;
                String string9 = getString(R.string.verification_code_empty);
                kotlin.jvm.internal.h.f(string9, "getString(...)");
                uStateInputView9.setErrorText(string9);
                uStateInputView9.setInputState(1);
                return false;
            }
        }
        if (A().k() == 1 && z10) {
            kotlin.jvm.internal.h.g(code, "code");
            int length = code.length();
            if (4 > length || length >= 9) {
                C0209l c0209l16 = this.f28906i;
                if (c0209l16 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                UStateInputView uStateInputView10 = (UStateInputView) c0209l16.j;
                String string10 = getString(R.string.login_error_invalid_verification_code);
                kotlin.jvm.internal.h.f(string10, "getString(...)");
                uStateInputView10.setErrorText(string10);
                uStateInputView10.setInputState(1);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v1, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r23v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
        CharSequence charSequence = null;
        final int i3 = 0;
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_login, (ViewGroup) null, false);
        int i10 = R.id.barrierInput;
        if (((Barrier) p095h3.d.t(R.id.barrierInput, viewInflate)) != null) {
            i10 = R.id.btnBackLogin;
            ImageButton imageButton = (ImageButton) p095h3.d.t(R.id.btnBackLogin, viewInflate);
            if (imageButton != null) {
                i10 = R.id.codeInputLayout;
                UStateInputView uStateInputView = (UStateInputView) p095h3.d.t(R.id.codeInputLayout, viewInflate);
                if (uStateInputView != null) {
                    i10 = R.id.constraintRoot;
                    if (((ConstraintLayout) p095h3.d.t(R.id.constraintRoot, viewInflate)) != null) {
                        i10 = R.id.dividerTryForget;
                        View viewT = p095h3.d.t(R.id.dividerTryForget, viewInflate);
                        if (viewT != null) {
                            i10 = R.id.emailSuggestionDismissLayer;
                            View viewT2 = p095h3.d.t(R.id.emailSuggestionDismissLayer, viewInflate);
                            if (viewT2 != null) {
                                i10 = R.id.flowBottom;
                                if (((Flow) p095h3.d.t(R.id.flowBottom, viewInflate)) != null) {
                                    i10 = R.id.ly_env;
                                    LinearLayout linearLayout = (LinearLayout) p095h3.d.t(R.id.ly_env, viewInflate);
                                    if (linearLayout != null) {
                                        i10 = R.id.passwordInputLayout;
                                        UStateInputView uStateInputView2 = (UStateInputView) p095h3.d.t(R.id.passwordInputLayout, viewInflate);
                                        if (uStateInputView2 != null) {
                                            i10 = R.id.phoneInputLayout;
                                            UStateInputView uStateInputView3 = (UStateInputView) p095h3.d.t(R.id.phoneInputLayout, viewInflate);
                                            if (uStateInputView3 != null) {
                                                i10 = R.id.rvEmailSuffixSuggestion;
                                                RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.rvEmailSuffixSuggestion, viewInflate);
                                                if (recyclerView != null) {
                                                    ScrollView scrollView = (ScrollView) viewInflate;
                                                    i10 = R.id.stTab;
                                                    TabLayout tabLayout = (TabLayout) p095h3.d.t(R.id.stTab, viewInflate);
                                                    if (tabLayout != null) {
                                                        i10 = R.id.termsView;
                                                        UTermsView uTermsView = (UTermsView) p095h3.d.t(R.id.termsView, viewInflate);
                                                        if (uTermsView != null) {
                                                            i10 = R.id.tvAppName;
                                                            TextView textView = (TextView) p095h3.d.t(R.id.tvAppName, viewInflate);
                                                            if (textView != null) {
                                                                i10 = R.id.tv_country;
                                                                TextView textView2 = (TextView) p095h3.d.t(R.id.tv_country, viewInflate);
                                                                if (textView2 != null) {
                                                                    i10 = R.id.tvForgetPassword;
                                                                    TextView textView3 = (TextView) p095h3.d.t(R.id.tvForgetPassword, viewInflate);
                                                                    if (textView3 != null) {
                                                                        i10 = R.id.tvRegister;
                                                                        TextView textView4 = (TextView) p095h3.d.t(R.id.tvRegister, viewInflate);
                                                                        if (textView4 != null) {
                                                                            this.f28906i = new C0209l(scrollView, imageButton, uStateInputView, viewT, viewT2, linearLayout, uStateInputView2, uStateInputView3, recyclerView, tabLayout, uTermsView, textView, textView2, textView3, textView4);
                                                                            kotlin.jvm.internal.h.f(scrollView, "getRoot(...)");
                                                                            com.ugreen.common.utils.g.a(scrollView, 4);
                                                                            C0209l c0209l = this.f28906i;
                                                                            if (c0209l == null) {
                                                                                kotlin.jvm.internal.h.n("binding");
                                                                                throw null;
                                                                            }
                                                                            setContentView((ScrollView) c0209l.f1948h);
                                                                            this.f28352b.n(com.ugreen.common.g.f27624D, false);
                                                                            C0209l c0209l2 = this.f28906i;
                                                                            if (c0209l2 == null) {
                                                                                kotlin.jvm.internal.h.n("binding");
                                                                                throw null;
                                                                            }
                                                                            F0.a.n((ImageButton) c0209l2.f1949i, new L(this, 12));
                                                                            if (Build.VERSION.SDK_INT >= 35) {
                                                                                C0209l c0209l3 = this.f28906i;
                                                                                if (c0209l3 == null) {
                                                                                    kotlin.jvm.internal.h.n("binding");
                                                                                    throw null;
                                                                                }
                                                                                ((UStateInputView) c0209l3.f1950l).getEditText().setLocalePreferredLineHeightForMinimumUsed(false);
                                                                                C0209l c0209l4 = this.f28906i;
                                                                                if (c0209l4 == null) {
                                                                                    kotlin.jvm.internal.h.n("binding");
                                                                                    throw null;
                                                                                }
                                                                                ((UStateInputView) c0209l4.j).getEditText().setLocalePreferredLineHeightForMinimumUsed(false);
                                                                                C0209l c0209l5 = this.f28906i;
                                                                                if (c0209l5 == null) {
                                                                                    kotlin.jvm.internal.h.n("binding");
                                                                                    throw null;
                                                                                }
                                                                                ((UStateInputView) c0209l5.k).getEditText().setLocalePreferredLineHeightForMinimumUsed(false);
                                                                            }
                                                                            Iterator it = kotlin.collections.t.b0(getString(R.string.password_login), getString(R.string.verification_code_login)).iterator();
                                                                            while (true) {
                                                                                final int i11 = 1;
                                                                                if (!it.hasNext()) {
                                                                                    ?? r23 = charSequence;
                                                                                    C0209l c0209l6 = this.f28906i;
                                                                                    if (c0209l6 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw r23;
                                                                                    }
                                                                                    f5.f fVarE = ((TabLayout) c0209l6.f1953o).e(0);
                                                                                    if (fVarE != null) {
                                                                                        fVarE.a();
                                                                                    }
                                                                                    C0209l c0209l7 = this.f28906i;
                                                                                    if (c0209l7 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw r23;
                                                                                    }
                                                                                    TabLayout tabLayout2 = (TabLayout) c0209l7.f1953o;
                                                                                    Q q3 = new Q(this);
                                                                                    ArrayList arrayList = tabLayout2.f21371K;
                                                                                    if (!arrayList.contains(q3)) {
                                                                                        arrayList.add(q3);
                                                                                    }
                                                                                    C0209l c0209l8 = this.f28906i;
                                                                                    if (c0209l8 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw r23;
                                                                                    }
                                                                                    f5.f fVarE2 = ((TabLayout) c0209l8.f1953o).e(A().k());
                                                                                    if (fVarE2 != null) {
                                                                                        fVarE2.a();
                                                                                    }
                                                                                    w(A().k());
                                                                                    if (A().i().length() == 0) {
                                                                                        C1613d0 c1613d0A = A();
                                                                                        Lazy lazy = T.f28953a;
                                                                                        c1613d0A.f29200b.d(T.a(kotlin.jvm.internal.h.b(this.c, "CN")), "key_account_text");
                                                                                    }
                                                                                    C0209l c0209l9 = this.f28906i;
                                                                                    if (c0209l9 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw r23;
                                                                                    }
                                                                                    ((UStateInputView) c0209l9.f1950l).setText(A().i());
                                                                                    C0209l c0209l10 = this.f28906i;
                                                                                    if (c0209l10 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw r23;
                                                                                    }
                                                                                    UStateInputView uStateInputView4 = (UStateInputView) c0209l10.k;
                                                                                    String str = (String) A().f29200b.b("key_password_text");
                                                                                    if (str == null) {
                                                                                        str = "";
                                                                                    }
                                                                                    uStateInputView4.setText(str);
                                                                                    C0209l c0209l11 = this.f28906i;
                                                                                    if (c0209l11 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw r23;
                                                                                    }
                                                                                    UStateInputView uStateInputView5 = (UStateInputView) c0209l11.j;
                                                                                    String str2 = (String) A().f29200b.b("key_code_text");
                                                                                    uStateInputView5.setText(str2 != null ? str2 : "");
                                                                                    Boolean bool = (Boolean) A().f29200b.b("key_is_show_password");
                                                                                    if (bool != null ? bool.booleanValue() : false) {
                                                                                        C0209l c0209l12 = this.f28906i;
                                                                                        if (c0209l12 == null) {
                                                                                            kotlin.jvm.internal.h.n("binding");
                                                                                            throw r23;
                                                                                        }
                                                                                        ((UStateInputView) c0209l12.k).setPasswordHide(false);
                                                                                        C0209l c0209l13 = this.f28906i;
                                                                                        if (c0209l13 == null) {
                                                                                            kotlin.jvm.internal.h.n("binding");
                                                                                            throw r23;
                                                                                        }
                                                                                        ((UStateInputView) c0209l13.k).setRightIconRes(R.drawable.ic_uikit_visible_true);
                                                                                    } else {
                                                                                        C0209l c0209l14 = this.f28906i;
                                                                                        if (c0209l14 == null) {
                                                                                            kotlin.jvm.internal.h.n("binding");
                                                                                            throw r23;
                                                                                        }
                                                                                        ((UStateInputView) c0209l14.k).setPasswordHide(true);
                                                                                        C0209l c0209l15 = this.f28906i;
                                                                                        if (c0209l15 == null) {
                                                                                            kotlin.jvm.internal.h.n("binding");
                                                                                            throw r23;
                                                                                        }
                                                                                        ((UStateInputView) c0209l15.k).setRightIconRes(R.drawable.ic_uikit_visible_false);
                                                                                    }
                                                                                    C0209l c0209l16 = this.f28906i;
                                                                                    if (c0209l16 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw r23;
                                                                                    }
                                                                                    ((UStateInputView) c0209l16.k).setOnRightIconClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.I

                                                                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                                        public final /* synthetic */ LoginActivity f28891b;

                                                                                        {
                                                                                            this.f28891b = this;
                                                                                        }

                                                                                        @Override // android.view.View.OnClickListener
                                                                                        public final void onClick(View view) {
                                                                                            int i12 = i11;
                                                                                            LoginActivity loginActivity = this.f28891b;
                                                                                            switch (i12) {
                                                                                                case 0:
                                                                                                    int i13 = LoginActivity.f28905u;
                                                                                                    if (loginActivity.G(false)) {
                                                                                                        C0209l c0209l17 = loginActivity.f28906i;
                                                                                                        if (c0209l17 == null) {
                                                                                                            kotlin.jvm.internal.h.n("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        if (((UTermsView) c0209l17.f1954p).internalChecked) {
                                                                                                            kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(loginActivity), null, null, new LoginActivity$loginSendMobileEmailCode$1(loginActivity, null), 3);
                                                                                                            return;
                                                                                                        } else {
                                                                                                            loginActivity.D(0);
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                    return;
                                                                                                default:
                                                                                                    int i14 = LoginActivity.f28905u;
                                                                                                    Boolean bool2 = (Boolean) loginActivity.A().f29200b.b("key_is_show_password");
                                                                                                    if (bool2 != null ? bool2.booleanValue() : false) {
                                                                                                        C0209l c0209l18 = loginActivity.f28906i;
                                                                                                        if (c0209l18 == null) {
                                                                                                            kotlin.jvm.internal.h.n("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        ((UStateInputView) c0209l18.k).setPasswordHide(true);
                                                                                                        C0209l c0209l19 = loginActivity.f28906i;
                                                                                                        if (c0209l19 == null) {
                                                                                                            kotlin.jvm.internal.h.n("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        ((UStateInputView) c0209l19.k).setRightIconRes(R.drawable.ic_uikit_visible_false);
                                                                                                    } else {
                                                                                                        C0209l c0209l20 = loginActivity.f28906i;
                                                                                                        if (c0209l20 == null) {
                                                                                                            kotlin.jvm.internal.h.n("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        ((UStateInputView) c0209l20.k).setPasswordHide(false);
                                                                                                        C0209l c0209l21 = loginActivity.f28906i;
                                                                                                        if (c0209l21 == null) {
                                                                                                            kotlin.jvm.internal.h.n("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        ((UStateInputView) c0209l21.k).setRightIconRes(R.drawable.ic_uikit_visible_true);
                                                                                                    }
                                                                                                    C1613d0 c1613d0A2 = loginActivity.A();
                                                                                                    Boolean bool3 = (Boolean) loginActivity.A().f29200b.b("key_is_show_password");
                                                                                                    c1613d0A2.f29200b.d(Boolean.valueOf(!(bool3 != null ? bool3.booleanValue() : false)), "key_is_show_password");
                                                                                                    return;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    C0209l c0209l17 = this.f28906i;
                                                                                    if (c0209l17 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw r23;
                                                                                    }
                                                                                    UTermsView uTermsView2 = (UTermsView) c0209l17.f1954p;
                                                                                    Boolean bool2 = (Boolean) A().f29200b.b("key_is_agree");
                                                                                    uTermsView2.setTermsChecked(bool2 != null ? bool2.booleanValue() : false);
                                                                                    C0209l c0209l18 = this.f28906i;
                                                                                    if (c0209l18 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw r23;
                                                                                    }
                                                                                    ((UTermsView) c0209l18.f1954p).setOnTermsCheckedChangeListener(new H(this, i3));
                                                                                    C0209l c0209l19 = this.f28906i;
                                                                                    if (c0209l19 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw r23;
                                                                                    }
                                                                                    final int i12 = 2;
                                                                                    F0.a.n((LinearLayout) c0209l19.f1951m, new L(this, i12));
                                                                                    C0209l c0209l20 = this.f28906i;
                                                                                    if (c0209l20 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw r23;
                                                                                    }
                                                                                    ((UStateInputView) c0209l20.j).setOnRightTextClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.I

                                                                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                                        public final /* synthetic */ LoginActivity f28891b;

                                                                                        {
                                                                                            this.f28891b = this;
                                                                                        }

                                                                                        @Override // android.view.View.OnClickListener
                                                                                        public final void onClick(View view) {
                                                                                            int i13 = i3;
                                                                                            LoginActivity loginActivity = this.f28891b;
                                                                                            switch (i13) {
                                                                                                case 0:
                                                                                                    int i14 = LoginActivity.f28905u;
                                                                                                    if (loginActivity.G(false)) {
                                                                                                        C0209l c0209l110 = loginActivity.f28906i;
                                                                                                        if (c0209l110 == null) {
                                                                                                            kotlin.jvm.internal.h.n("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        if (((UTermsView) c0209l110.f1954p).internalChecked) {
                                                                                                            kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(loginActivity), null, null, new LoginActivity$loginSendMobileEmailCode$1(loginActivity, null), 3);
                                                                                                            return;
                                                                                                        } else {
                                                                                                            loginActivity.D(0);
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                    return;
                                                                                                default:
                                                                                                    int i15 = LoginActivity.f28905u;
                                                                                                    Boolean bool3 = (Boolean) loginActivity.A().f29200b.b("key_is_show_password");
                                                                                                    if (bool3 != null ? bool3.booleanValue() : false) {
                                                                                                        C0209l c0209l111 = loginActivity.f28906i;
                                                                                                        if (c0209l111 == null) {
                                                                                                            kotlin.jvm.internal.h.n("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        ((UStateInputView) c0209l111.k).setPasswordHide(true);
                                                                                                        C0209l c0209l112 = loginActivity.f28906i;
                                                                                                        if (c0209l112 == null) {
                                                                                                            kotlin.jvm.internal.h.n("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        ((UStateInputView) c0209l112.k).setRightIconRes(R.drawable.ic_uikit_visible_false);
                                                                                                    } else {
                                                                                                        C0209l c0209l21 = loginActivity.f28906i;
                                                                                                        if (c0209l21 == null) {
                                                                                                            kotlin.jvm.internal.h.n("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        ((UStateInputView) c0209l21.k).setPasswordHide(false);
                                                                                                        C0209l c0209l22 = loginActivity.f28906i;
                                                                                                        if (c0209l22 == null) {
                                                                                                            kotlin.jvm.internal.h.n("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        ((UStateInputView) c0209l22.k).setRightIconRes(R.drawable.ic_uikit_visible_true);
                                                                                                    }
                                                                                                    C1613d0 c1613d0A2 = loginActivity.A();
                                                                                                    Boolean bool4 = (Boolean) loginActivity.A().f29200b.b("key_is_show_password");
                                                                                                    c1613d0A2.f29200b.d(Boolean.valueOf(!(bool4 != null ? bool4.booleanValue() : false)), "key_is_show_password");
                                                                                                    return;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    C0209l c0209l21 = this.f28906i;
                                                                                    if (c0209l21 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw r23;
                                                                                    }
                                                                                    int i13 = 3;
                                                                                    F0.a.n(c0209l21.f1947g, new L(this, i13));
                                                                                    C0209l c0209l22 = this.f28906i;
                                                                                    if (c0209l22 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw r23;
                                                                                    }
                                                                                    F0.a.n(c0209l22.f1946f, new L(this, 4));
                                                                                    C0209l c0209l23 = this.f28906i;
                                                                                    if (c0209l23 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw r23;
                                                                                    }
                                                                                    ((UStateInputView) c0209l23.f1950l).setOnTextChangedListener(new L(this, 5));
                                                                                    C0209l c0209l24 = this.f28906i;
                                                                                    if (c0209l24 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw r23;
                                                                                    }
                                                                                    ((UStateInputView) c0209l24.f1950l).getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: com.ugreen.iot.ui.user.G

                                                                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                                        public final /* synthetic */ LoginActivity f28887b;

                                                                                        {
                                                                                            this.f28887b = this;
                                                                                        }

                                                                                        @Override // android.view.View.OnFocusChangeListener
                                                                                        public final void onFocusChange(View view, boolean z10) {
                                                                                            int i14;
                                                                                            int i15 = i12;
                                                                                            LoginActivity loginActivity = this.f28887b;
                                                                                            switch (i15) {
                                                                                                case 0:
                                                                                                    int i16 = LoginActivity.f28905u;
                                                                                                    if (z10 || loginActivity.A().k() != 0) {
                                                                                                        return;
                                                                                                    }
                                                                                                    C0209l c0209l25 = loginActivity.f28906i;
                                                                                                    if (c0209l25 == null) {
                                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    String strM = AbstractC1141j.m((UStateInputView) c0209l25.k);
                                                                                                    if (strM.length() <= 0 || F0.a.K(strM)) {
                                                                                                        return;
                                                                                                    }
                                                                                                    C0209l c0209l26 = loginActivity.f28906i;
                                                                                                    if (c0209l26 == null) {
                                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    UStateInputView uStateInputView6 = (UStateInputView) c0209l26.k;
                                                                                                    String string = loginActivity.getString(R.string.login_error_invalid_password);
                                                                                                    kotlin.jvm.internal.h.f(string, "getString(...)");
                                                                                                    uStateInputView6.setErrorText(string);
                                                                                                    uStateInputView6.setInputState(1);
                                                                                                    return;
                                                                                                case 1:
                                                                                                    int i17 = LoginActivity.f28905u;
                                                                                                    if (z10 || loginActivity.A().k() != 1) {
                                                                                                        return;
                                                                                                    }
                                                                                                    C0209l c0209l27 = loginActivity.f28906i;
                                                                                                    if (c0209l27 == null) {
                                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    String strM2 = AbstractC1141j.m((UStateInputView) c0209l27.j);
                                                                                                    if (strM2.length() > 0) {
                                                                                                        int length = strM2.length();
                                                                                                        if (4 > length || length >= 9) {
                                                                                                            C0209l c0209l28 = loginActivity.f28906i;
                                                                                                            if (c0209l28 == null) {
                                                                                                                kotlin.jvm.internal.h.n("binding");
                                                                                                                throw null;
                                                                                                            }
                                                                                                            UStateInputView uStateInputView7 = (UStateInputView) c0209l28.j;
                                                                                                            String string2 = loginActivity.getString(R.string.login_error_invalid_verification_code);
                                                                                                            kotlin.jvm.internal.h.f(string2, "getString(...)");
                                                                                                            uStateInputView7.setErrorText(string2);
                                                                                                            uStateInputView7.setInputState(1);
                                                                                                            return;
                                                                                                        }
                                                                                                        return;
                                                                                                    }
                                                                                                    return;
                                                                                                default:
                                                                                                    int i18 = LoginActivity.f28905u;
                                                                                                    if (z10) {
                                                                                                        loginActivity.z().c(loginActivity.A().i(), !kotlin.jvm.internal.h.b(loginActivity.c, "CN"));
                                                                                                        return;
                                                                                                    }
                                                                                                    loginActivity.z().b();
                                                                                                    C0209l c0209l29 = loginActivity.f28906i;
                                                                                                    if (c0209l29 == null) {
                                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    String strM3 = AbstractC1141j.m((UStateInputView) c0209l29.f1950l);
                                                                                                    if (strM3.length() == 0 || kotlin.text.q.N0(loginActivity.c)) {
                                                                                                        return;
                                                                                                    }
                                                                                                    if (kotlin.jvm.internal.h.b(loginActivity.c, "CN")) {
                                                                                                        if (new Regex("^(1[3-9]\\d{9})$").matches(strM3)) {
                                                                                                            return;
                                                                                                        } else {
                                                                                                            i14 = R.string.login_error_invalid_phone;
                                                                                                        }
                                                                                                    } else if (new Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$").matches(strM3)) {
                                                                                                        return;
                                                                                                    } else {
                                                                                                        i14 = R.string.login_error_invalid_email;
                                                                                                    }
                                                                                                    C0209l c0209l30 = loginActivity.f28906i;
                                                                                                    if (c0209l30 == null) {
                                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    UStateInputView uStateInputView8 = (UStateInputView) c0209l30.f1950l;
                                                                                                    String string3 = loginActivity.getString(i14);
                                                                                                    kotlin.jvm.internal.h.f(string3, "getString(...)");
                                                                                                    uStateInputView8.setErrorText(string3);
                                                                                                    uStateInputView8.setInputState(1);
                                                                                                    return;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    C0209l c0209l25 = this.f28906i;
                                                                                    if (c0209l25 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw r23;
                                                                                    }
                                                                                    ((UStateInputView) c0209l25.k).setOnTextChangedListener(new L(this, 6));
                                                                                    C0209l c0209l26 = this.f28906i;
                                                                                    if (c0209l26 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw r23;
                                                                                    }
                                                                                    ((UStateInputView) c0209l26.k).getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: com.ugreen.iot.ui.user.G

                                                                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                                        public final /* synthetic */ LoginActivity f28887b;

                                                                                        {
                                                                                            this.f28887b = this;
                                                                                        }

                                                                                        @Override // android.view.View.OnFocusChangeListener
                                                                                        public final void onFocusChange(View view, boolean z10) {
                                                                                            int i14;
                                                                                            int i15 = i3;
                                                                                            LoginActivity loginActivity = this.f28887b;
                                                                                            switch (i15) {
                                                                                                case 0:
                                                                                                    int i16 = LoginActivity.f28905u;
                                                                                                    if (z10 || loginActivity.A().k() != 0) {
                                                                                                        return;
                                                                                                    }
                                                                                                    C0209l c0209l27 = loginActivity.f28906i;
                                                                                                    if (c0209l27 == null) {
                                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    String strM = AbstractC1141j.m((UStateInputView) c0209l27.k);
                                                                                                    if (strM.length() <= 0 || F0.a.K(strM)) {
                                                                                                        return;
                                                                                                    }
                                                                                                    C0209l c0209l28 = loginActivity.f28906i;
                                                                                                    if (c0209l28 == null) {
                                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    UStateInputView uStateInputView6 = (UStateInputView) c0209l28.k;
                                                                                                    String string = loginActivity.getString(R.string.login_error_invalid_password);
                                                                                                    kotlin.jvm.internal.h.f(string, "getString(...)");
                                                                                                    uStateInputView6.setErrorText(string);
                                                                                                    uStateInputView6.setInputState(1);
                                                                                                    return;
                                                                                                case 1:
                                                                                                    int i17 = LoginActivity.f28905u;
                                                                                                    if (z10 || loginActivity.A().k() != 1) {
                                                                                                        return;
                                                                                                    }
                                                                                                    C0209l c0209l29 = loginActivity.f28906i;
                                                                                                    if (c0209l29 == null) {
                                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    String strM2 = AbstractC1141j.m((UStateInputView) c0209l29.j);
                                                                                                    if (strM2.length() > 0) {
                                                                                                        int length = strM2.length();
                                                                                                        if (4 > length || length >= 9) {
                                                                                                            C0209l c0209l210 = loginActivity.f28906i;
                                                                                                            if (c0209l210 == null) {
                                                                                                                kotlin.jvm.internal.h.n("binding");
                                                                                                                throw null;
                                                                                                            }
                                                                                                            UStateInputView uStateInputView7 = (UStateInputView) c0209l210.j;
                                                                                                            String string2 = loginActivity.getString(R.string.login_error_invalid_verification_code);
                                                                                                            kotlin.jvm.internal.h.f(string2, "getString(...)");
                                                                                                            uStateInputView7.setErrorText(string2);
                                                                                                            uStateInputView7.setInputState(1);
                                                                                                            return;
                                                                                                        }
                                                                                                        return;
                                                                                                    }
                                                                                                    return;
                                                                                                default:
                                                                                                    int i18 = LoginActivity.f28905u;
                                                                                                    if (z10) {
                                                                                                        loginActivity.z().c(loginActivity.A().i(), !kotlin.jvm.internal.h.b(loginActivity.c, "CN"));
                                                                                                        return;
                                                                                                    }
                                                                                                    loginActivity.z().b();
                                                                                                    C0209l c0209l211 = loginActivity.f28906i;
                                                                                                    if (c0209l211 == null) {
                                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    String strM3 = AbstractC1141j.m((UStateInputView) c0209l211.f1950l);
                                                                                                    if (strM3.length() == 0 || kotlin.text.q.N0(loginActivity.c)) {
                                                                                                        return;
                                                                                                    }
                                                                                                    if (kotlin.jvm.internal.h.b(loginActivity.c, "CN")) {
                                                                                                        if (new Regex("^(1[3-9]\\d{9})$").matches(strM3)) {
                                                                                                            return;
                                                                                                        } else {
                                                                                                            i14 = R.string.login_error_invalid_phone;
                                                                                                        }
                                                                                                    } else if (new Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$").matches(strM3)) {
                                                                                                        return;
                                                                                                    } else {
                                                                                                        i14 = R.string.login_error_invalid_email;
                                                                                                    }
                                                                                                    C0209l c0209l30 = loginActivity.f28906i;
                                                                                                    if (c0209l30 == null) {
                                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    UStateInputView uStateInputView8 = (UStateInputView) c0209l30.f1950l;
                                                                                                    String string3 = loginActivity.getString(i14);
                                                                                                    kotlin.jvm.internal.h.f(string3, "getString(...)");
                                                                                                    uStateInputView8.setErrorText(string3);
                                                                                                    uStateInputView8.setInputState(1);
                                                                                                    return;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    C0209l c0209l27 = this.f28906i;
                                                                                    if (c0209l27 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw r23;
                                                                                    }
                                                                                    ((UStateInputView) c0209l27.j).setOnTextChangedListener(new L(this, i11));
                                                                                    C0209l c0209l28 = this.f28906i;
                                                                                    if (c0209l28 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw r23;
                                                                                    }
                                                                                    ((UStateInputView) c0209l28.j).getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: com.ugreen.iot.ui.user.G

                                                                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                                        public final /* synthetic */ LoginActivity f28887b;

                                                                                        {
                                                                                            this.f28887b = this;
                                                                                        }

                                                                                        @Override // android.view.View.OnFocusChangeListener
                                                                                        public final void onFocusChange(View view, boolean z10) {
                                                                                            int i14;
                                                                                            int i15 = i11;
                                                                                            LoginActivity loginActivity = this.f28887b;
                                                                                            switch (i15) {
                                                                                                case 0:
                                                                                                    int i16 = LoginActivity.f28905u;
                                                                                                    if (z10 || loginActivity.A().k() != 0) {
                                                                                                        return;
                                                                                                    }
                                                                                                    C0209l c0209l29 = loginActivity.f28906i;
                                                                                                    if (c0209l29 == null) {
                                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    String strM = AbstractC1141j.m((UStateInputView) c0209l29.k);
                                                                                                    if (strM.length() <= 0 || F0.a.K(strM)) {
                                                                                                        return;
                                                                                                    }
                                                                                                    C0209l c0209l210 = loginActivity.f28906i;
                                                                                                    if (c0209l210 == null) {
                                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    UStateInputView uStateInputView6 = (UStateInputView) c0209l210.k;
                                                                                                    String string = loginActivity.getString(R.string.login_error_invalid_password);
                                                                                                    kotlin.jvm.internal.h.f(string, "getString(...)");
                                                                                                    uStateInputView6.setErrorText(string);
                                                                                                    uStateInputView6.setInputState(1);
                                                                                                    return;
                                                                                                case 1:
                                                                                                    int i17 = LoginActivity.f28905u;
                                                                                                    if (z10 || loginActivity.A().k() != 1) {
                                                                                                        return;
                                                                                                    }
                                                                                                    C0209l c0209l211 = loginActivity.f28906i;
                                                                                                    if (c0209l211 == null) {
                                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    String strM2 = AbstractC1141j.m((UStateInputView) c0209l211.j);
                                                                                                    if (strM2.length() > 0) {
                                                                                                        int length = strM2.length();
                                                                                                        if (4 > length || length >= 9) {
                                                                                                            C0209l c0209l212 = loginActivity.f28906i;
                                                                                                            if (c0209l212 == null) {
                                                                                                                kotlin.jvm.internal.h.n("binding");
                                                                                                                throw null;
                                                                                                            }
                                                                                                            UStateInputView uStateInputView7 = (UStateInputView) c0209l212.j;
                                                                                                            String string2 = loginActivity.getString(R.string.login_error_invalid_verification_code);
                                                                                                            kotlin.jvm.internal.h.f(string2, "getString(...)");
                                                                                                            uStateInputView7.setErrorText(string2);
                                                                                                            uStateInputView7.setInputState(1);
                                                                                                            return;
                                                                                                        }
                                                                                                        return;
                                                                                                    }
                                                                                                    return;
                                                                                                default:
                                                                                                    int i18 = LoginActivity.f28905u;
                                                                                                    if (z10) {
                                                                                                        loginActivity.z().c(loginActivity.A().i(), !kotlin.jvm.internal.h.b(loginActivity.c, "CN"));
                                                                                                        return;
                                                                                                    }
                                                                                                    loginActivity.z().b();
                                                                                                    C0209l c0209l213 = loginActivity.f28906i;
                                                                                                    if (c0209l213 == null) {
                                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    String strM3 = AbstractC1141j.m((UStateInputView) c0209l213.f1950l);
                                                                                                    if (strM3.length() == 0 || kotlin.text.q.N0(loginActivity.c)) {
                                                                                                        return;
                                                                                                    }
                                                                                                    if (kotlin.jvm.internal.h.b(loginActivity.c, "CN")) {
                                                                                                        if (new Regex("^(1[3-9]\\d{9})$").matches(strM3)) {
                                                                                                            return;
                                                                                                        } else {
                                                                                                            i14 = R.string.login_error_invalid_phone;
                                                                                                        }
                                                                                                    } else if (new Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$").matches(strM3)) {
                                                                                                        return;
                                                                                                    } else {
                                                                                                        i14 = R.string.login_error_invalid_email;
                                                                                                    }
                                                                                                    C0209l c0209l30 = loginActivity.f28906i;
                                                                                                    if (c0209l30 == null) {
                                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    UStateInputView uStateInputView8 = (UStateInputView) c0209l30.f1950l;
                                                                                                    String string3 = loginActivity.getString(i14);
                                                                                                    kotlin.jvm.internal.h.f(string3, "getString(...)");
                                                                                                    uStateInputView8.setErrorText(string3);
                                                                                                    uStateInputView8.setInputState(1);
                                                                                                    return;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    C1613d0 c1613d0A2 = A();
                                                                                    long jCurrentTimeMillis = c1613d0A2.j() == 0 ? 0L : c1613d0A2.c - (System.currentTimeMillis() - c1613d0A2.j());
                                                                                    if (jCurrentTimeMillis > 0) {
                                                                                        CountDownTimer countDownTimer = this.f28910o;
                                                                                        if (countDownTimer != null) {
                                                                                            countDownTimer.cancel();
                                                                                        }
                                                                                        this.f28910o = new CountDownTimerC1592l(jCurrentTimeMillis, this, i13).start();
                                                                                    } else if (A().j() > 0) {
                                                                                        E();
                                                                                    }
                                                                                    r(B());
                                                                                    com.ugreen.iot.base.f.h(this, B().f29215g, new LoginActivity$initViewModel$1(this, r23));
                                                                                    B().f29210E.e(this, new C1571j(new L(this, 7), 6));
                                                                                    C0209l c0209l29 = this.f28906i;
                                                                                    if (c0209l29 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    ((UTermsView) c0209l29.f1954p).setOnActionClickListener(new K(this, i3));
                                                                                    B().f29217i.e(this, new C1571j(new L(this, i3), 6));
                                                                                    B().k.e(this, new C1571j(new L(this, 8), 6));
                                                                                    B().f29223q.e(this, new C1571j(new L(this, 9), 6));
                                                                                    C0209l c0209l30 = this.f28906i;
                                                                                    if (c0209l30 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    ((UTermsView) c0209l30.f1954p).setTermsText(y());
                                                                                    C0209l c0209l31 = this.f28906i;
                                                                                    if (c0209l31 == null) {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    ScrollView scrollView2 = (ScrollView) c0209l31.f1948h;
                                                                                    kotlin.jvm.internal.h.f(scrollView2, "getRoot(...)");
                                                                                    C0209l c0209l32 = this.f28906i;
                                                                                    if (c0209l32 != null) {
                                                                                        AbstractC0872f0.q(scrollView2, new r9.a(scrollView2, (UTermsView) c0209l32.f1954p));
                                                                                        return;
                                                                                    } else {
                                                                                        kotlin.jvm.internal.h.n("binding");
                                                                                        throw null;
                                                                                    }
                                                                                }
                                                                                String str3 = (String) it.next();
                                                                                C0209l c0209l33 = this.f28906i;
                                                                                if (c0209l33 == null) {
                                                                                    ?? r24 = charSequence;
                                                                                    kotlin.jvm.internal.h.n("binding");
                                                                                    throw r24;
                                                                                }
                                                                                TabLayout tabLayout3 = (TabLayout) c0209l33.f1953o;
                                                                                f5.f fVarF = tabLayout3.f();
                                                                                if (TextUtils.isEmpty(charSequence) && !TextUtils.isEmpty(str3)) {
                                                                                    fVarF.f30326e.setContentDescription(str3);
                                                                                }
                                                                                fVarF.f30323a = str3;
                                                                                f5.g gVar = fVarF.f30326e;
                                                                                if (gVar != null) {
                                                                                    gVar.d();
                                                                                }
                                                                                ArrayList arrayList2 = tabLayout3.f21375b;
                                                                                boolean zIsEmpty = arrayList2.isEmpty();
                                                                                int size = arrayList2.size();
                                                                                if (fVarF.f30325d != tabLayout3) {
                                                                                    throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
                                                                                }
                                                                                fVarF.f30324b = size;
                                                                                arrayList2.add(size, fVarF);
                                                                                int size2 = arrayList2.size();
                                                                                int i14 = size + 1;
                                                                                int i15 = -1;
                                                                                while (i14 < size2) {
                                                                                    CharSequence charSequence2 = charSequence;
                                                                                    if (((f5.f) arrayList2.get(i14)).f30324b == tabLayout3.f21374a) {
                                                                                        i15 = i14;
                                                                                    }
                                                                                    ((f5.f) arrayList2.get(i14)).f30324b = i14;
                                                                                    i14++;
                                                                                    charSequence = charSequence2;
                                                                                }
                                                                                CharSequence charSequence3 = charSequence;
                                                                                tabLayout3.f21374a = i15;
                                                                                f5.g gVar2 = fVarF.f30326e;
                                                                                gVar2.setSelected(false);
                                                                                gVar2.setActivated(false);
                                                                                f5.e eVar = tabLayout3.f21376d;
                                                                                int i16 = fVarF.f30324b;
                                                                                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
                                                                                if (tabLayout3.f21362B == 1 && tabLayout3.f21393y == 0) {
                                                                                    layoutParams.width = 0;
                                                                                    layoutParams.weight = 1.0f;
                                                                                } else {
                                                                                    layoutParams.width = -2;
                                                                                    layoutParams.weight = CropImageView.DEFAULT_ASPECT_RATIO;
                                                                                }
                                                                                eVar.addView(gVar2, i16, layoutParams);
                                                                                if (zIsEmpty) {
                                                                                    fVarF.a();
                                                                                }
                                                                                charSequence = charSequence3;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    @Override // com.ugreen.iot.base.f, p107i.AbstractActivityC1757j, androidx.fragment.app.M, android.app.Activity
    public final void onDestroy() {
        if (this.f28906i != null) {
            z().a();
        }
        CountDownTimer countDownTimer = this.f28910o;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f28910o = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public final void onResume() throws JSONException {
        Locale locale;
        EnvData envData;
        Object next;
        super.onResume();
        MMKV mmkv = this.f28352b;
        this.f28914s = String.valueOf(mmkv.j(az.f24035O, ""));
        String strJ = mmkv.j("countryEn", "");
        String strJ2 = mmkv.j(com.ugreen.common.g.f27622B, Locale.getDefault().getLanguage());
        Locale locale2 = Locale.getDefault();
        String displayCountry = locale2.getDisplayCountry();
        if (this.f28914s.equals("")) {
            String country = locale2.getCountry();
            String country2 = locale2.getCountry();
            kotlin.jvm.internal.h.f(country2, "getCountry(...)");
            this.f28914s = country2;
            String strM = m();
            if (strM != null && strM.length() != 0) {
                JSONObject jSONObject = new JSONObject(strM);
                jSONObject.getJSONArray("dev");
                List list = (List) new Gson().fromJson(jSONObject.getJSONArray("product").toString(), new S().getType());
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            locale = locale2;
                            next = null;
                            break;
                        }
                        next = it.next();
                        EnvData envData2 = (EnvData) next;
                        Iterator it2 = it;
                        String country3 = envData2.getCountry();
                        kotlin.jvm.internal.h.d(displayCountry);
                        locale = locale2;
                        if (kotlin.text.q.z0(country3, displayCountry, false)) {
                            break;
                        }
                        String countryId = envData2.getCountryId();
                        kotlin.jvm.internal.h.d(country);
                        if (kotlin.text.q.z0(countryId, country, false)) {
                            break;
                        }
                        it = it2;
                        locale2 = locale;
                    }
                    envData = (EnvData) next;
                } else {
                    locale = locale2;
                    envData = null;
                }
                if (envData != null) {
                    kotlin.jvm.internal.h.d(strJ2);
                    this.f28914s = (kotlin.text.q.z0(strJ2, "zh", false) || kotlin.text.q.z0(strJ2, "zh-Hans", false)) ? envData.getCountry() : envData.getCountryEn();
                    mmkv.m("countryId", envData.getCountryId());
                    mmkv.m(ak.f23976a, envData.getAppUrl());
                    mmkv.m(az.f24035O, this.f28914s);
                    mmkv.m("countryEn", envData.getCountryEn());
                    String country4 = envData.getCountry();
                    String countryEn = envData.getCountryEn();
                    String countryId2 = envData.getCountryId();
                    String appUrl = envData.getAppUrl();
                    StringBuilder sbO = androidx.media3.common.d.o("candidateCountry=", country4, ", candidateCountryEn=", countryEn, ", candidateCountryId=");
                    D0.c.C(sbO, countryId2, ", candidateAppUrl=", appUrl, ", localeCountryName=");
                    C("Login.onResume.autoMatch.afterWriteEnv", androidx.compose.foundation.text.o.u(sbO, displayCountry, ", localeCountryCode=", country));
                    String countryId3 = envData.getCountryId();
                    String language = locale.getLanguage();
                    kotlin.jvm.internal.h.f(language, "getLanguage(...)");
                    s(countryId3, language, envData.getAppUrl());
                }
            }
            C0209l c0209l = this.f28906i;
            if (c0209l == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0209l.f1945e.setText(this.f28914s);
        } else {
            String strJ3 = mmkv.j(ak.f23976a, "");
            String strJ4 = mmkv.j("countryId", "");
            C("Login.onResume.restoreEnv.beforeSetEnv", androidx.compose.foundation.text.o.u(androidx.media3.common.d.o("countryCode=", strJ4, ", baseUrl=", strJ3, ", country="), this.f28914s, ", countryEn=", strJ));
            kotlin.jvm.internal.h.d(strJ4);
            String language2 = locale2.getLanguage();
            kotlin.jvm.internal.h.f(language2, "getLanguage(...)");
            s(strJ4, language2, strJ3);
            kotlin.jvm.internal.h.d(strJ2);
            if (kotlin.text.q.z0(strJ2, "zh", false) || kotlin.text.q.z0(strJ2, "zh-Hans", false)) {
                C0209l c0209l2 = this.f28906i;
                if (c0209l2 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                c0209l2.f1945e.setText(this.f28914s);
            } else {
                C0209l c0209l3 = this.f28906i;
                if (c0209l3 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                c0209l3.f1945e.setText(strJ);
            }
        }
        ((C1635t) this.k.getValue()).l();
        B().p();
        if (kotlin.jvm.internal.h.b(this.c, "CN")) {
            C0209l c0209l4 = this.f28906i;
            if (c0209l4 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            ((UStateInputView) c0209l4.f1950l).setHint(getString(R.string.phone_placeholder));
            C0209l c0209l5 = this.f28906i;
            if (c0209l5 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            ((UStateInputView) c0209l5.f1950l).setInputType(2);
        } else {
            C0209l c0209l6 = this.f28906i;
            if (c0209l6 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            ((UStateInputView) c0209l6.f1950l).setHint(getString(R.string.email_placeholder));
            C0209l c0209l7 = this.f28906i;
            if (c0209l7 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            ((UStateInputView) c0209l7.f1950l).setInputType(1);
        }
        Lazy lazy = T.f28953a;
        String strA = T.a(kotlin.jvm.internal.h.b(this.c, "CN"));
        if (!strA.equals(A().i())) {
            A().f29200b.d(strA, "key_account_text");
            C0209l c0209l8 = this.f28906i;
            if (c0209l8 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            ((UStateInputView) c0209l8.f1950l).setText(strA);
            C0209l c0209l9 = this.f28906i;
            if (c0209l9 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            ((UStateInputView) c0209l9.f1950l).getEditText().setSelection(strA.length());
        }
        z().c(A().i(), !kotlin.jvm.internal.h.b(this.c, "CN"));
        B().r();
    }

    public final void w(int i3) {
        if (i3 == 0) {
            C0209l c0209l = this.f28906i;
            if (c0209l == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            ((UStateInputView) c0209l.k).setVisibility(0);
            C0209l c0209l2 = this.f28906i;
            if (c0209l2 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0209l2.f1946f.setVisibility(0);
            C0209l c0209l3 = this.f28906i;
            if (c0209l3 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0209l3.f1943b.setVisibility(0);
            C0209l c0209l4 = this.f28906i;
            if (c0209l4 != null) {
                ((UStateInputView) c0209l4.j).setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
        }
        if (i3 != 1) {
            return;
        }
        C0209l c0209l5 = this.f28906i;
        if (c0209l5 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ((UStateInputView) c0209l5.k).setVisibility(4);
        C0209l c0209l6 = this.f28906i;
        if (c0209l6 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        c0209l6.f1946f.setVisibility(8);
        C0209l c0209l7 = this.f28906i;
        if (c0209l7 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        c0209l7.f1943b.setVisibility(8);
        C0209l c0209l8 = this.f28906i;
        if (c0209l8 != null) {
            ((UStateInputView) c0209l8.j).setVisibility(0);
        } else {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
    }

    public final SpannableString y() {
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
        for (Pair pair : kotlin.collections.t.b0(new Pair(string, new J(this, 0)), new Pair(string2, new J(this, 1)), new Pair(string3, new J(this, 2)))) {
            Object objComponent1 = pair.component1();
            kotlin.jvm.internal.h.f(objComponent1, "component1(...)");
            String str = (String) objComponent1;
            p051dc.a aVar = (p051dc.a) pair.component2();
            int iL0 = kotlin.text.q.L0(string4, str, 0, false, 6);
            if (iL0 >= 0) {
                int length = str.length() + iL0;
                spannableString.setSpan(new ForegroundColorSpan(color2), iL0, length, 33);
                spannableString.setSpan(new com.ugreen.iot.ui.f(aVar, color2, 3), iL0, length, 33);
            }
        }
        return spannableString;
    }

    public final C1603x z() {
        return (C1603x) this.f28911p.getValue();
    }
}
