package com.ugreen.iot.ui;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.AbstractC0880j0;
import androidx.core.view.B;
import androidx.core.view.L0;
import androidx.core.view.M0;
import androidx.core.view.N0;
import androidx.core.view.O0;
import androidx.core.view.P0;
import androidx.core.view.W;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0910d0;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.EnvData;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.user.LoginActivity;
import com.ugreen.iot.ui.user.T;
import com.ugreen.iot.ui.user.U;
import com.ugreen.iot.ui.user.V;
import com.ugreen.iot.viewModel.J0;
import com.ugreen.uikit.dialog.P;
import com.ugreen.uikit.dialog.e0;
import com.ugreen.uikit.widget.UButton;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.t;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/iot/ui/WelcomeActivity;", "Lcom/ugreen/iot/base/f;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WelcomeActivity extends com.ugreen.iot.base.f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f28454o = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Eb.k f28455i;
    public final I2.b j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f28457m;
    public final Lazy k = kotlin.d.b(new l(this, 0));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f28456l = kotlin.d.b(new l(this, 11));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final androidx.activity.result.f f28458n = registerForActivityResult(new C0910d0(3), new D4.k(this, 26));

    public WelcomeActivity() {
        final p051dc.a aVar = null;
        this.j = new I2.b(kotlin.jvm.internal.k.f33897a.b(J0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.WelcomeActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return this.getViewModelStore();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.WelcomeActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.WelcomeActivity$special$$inlined$viewModels$default$3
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

    @Override // com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AbstractC0880j0 n6;
        super.onCreate(bundle);
        final int i3 = 0;
        AbstractC0880j0.k(getWindow(), false);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        if (Build.VERSION.SDK_INT >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
        }
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_welcome, (ViewGroup) null, false);
        int i10 = R.id.btnBack;
        ImageButton imageButton = (ImageButton) p095h3.d.t(R.id.btnBack, viewInflate);
        if (imageButton != null) {
            i10 = R.id.btnGuestExperience;
            UButton uButton = (UButton) p095h3.d.t(R.id.btnGuestExperience, viewInflate);
            if (uButton != null) {
                i10 = R.id.btnLoginRegister;
                UButton uButton2 = (UButton) p095h3.d.t(R.id.btnLoginRegister, viewInflate);
                if (uButton2 != null) {
                    i10 = R.id.ivWelcomeBrand;
                    if (((ImageView) p095h3.d.t(R.id.ivWelcomeBrand, viewInflate)) != null) {
                        i10 = R.id.tvWelcomeBrand;
                        TextView textView = (TextView) p095h3.d.t(R.id.tvWelcomeBrand, viewInflate);
                        if (textView != null) {
                            i10 = R.id.tvWelcomeSlogan;
                            TextView textView2 = (TextView) p095h3.d.t(R.id.tvWelcomeSlogan, viewInflate);
                            if (textView2 != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                                this.f28455i = new Eb.k(constraintLayout, imageButton, uButton, uButton2, textView, textView2);
                                setContentView(constraintLayout);
                                if (bundle == null) {
                                    T.f28954b = null;
                                    T.c = null;
                                }
                                List list = com.ugreen.common.g.f27641a;
                                MMKV mmkv = this.f28352b;
                                if (!mmkv.d("privacy_consent_granted")) {
                                    mmkv.n("privacy_consent_granted", mmkv.e("isAgreed", false));
                                }
                                Window window = getWindow();
                                Eb.k kVar = this.f28455i;
                                if (kVar == null) {
                                    kotlin.jvm.internal.h.n("binding");
                                    throw null;
                                }
                                G1.b bVar = new G1.b((ConstraintLayout) kVar.f1398b);
                                int i11 = Build.VERSION.SDK_INT;
                                if (i11 >= 35) {
                                    n6 = new P0(window, bVar);
                                } else if (i11 >= 30) {
                                    n6 = new O0(window, bVar);
                                } else {
                                    n6 = i11 >= 26 ? new N0(window, bVar) : new M0(window, bVar);
                                }
                                final int i12 = 1;
                                n6.j(true);
                                n6.i(false);
                                Eb.k kVar2 = this.f28455i;
                                if (kVar2 == null) {
                                    kotlin.jvm.internal.h.n("binding");
                                    throw null;
                                }
                                ((UButton) kVar2.f1401f).setBackground(kotlin.reflect.full.a.v(R.drawable.selector_bg_btn_welcome_guest, this));
                                Eb.k kVar3 = this.f28455i;
                                if (kVar3 == null) {
                                    kotlin.jvm.internal.h.n("binding");
                                    throw null;
                                }
                                ((UButton) kVar3.f1401f).setTextColor(getColor(R.color.color_font_inverse_primary));
                                Eb.k kVar4 = this.f28455i;
                                if (kVar4 == null) {
                                    kotlin.jvm.internal.h.n("binding");
                                    throw null;
                                }
                                ((ImageButton) kVar4.f1400e).setVisibility(((Boolean) this.k.getValue()).booleanValue() ? 0 : 8);
                                Eb.k kVar5 = this.f28455i;
                                if (kVar5 == null) {
                                    kotlin.jvm.internal.h.n("binding");
                                    throw null;
                                }
                                ((ImageButton) kVar5.f1400e).setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.m

                                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                                    public final /* synthetic */ WelcomeActivity f28791b;

                                    {
                                        this.f28791b = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        U uB;
                                        int i13 = i3;
                                        WelcomeActivity welcomeActivity = this.f28791b;
                                        switch (i13) {
                                            case 0:
                                                int i14 = WelcomeActivity.f28454o;
                                                welcomeActivity.finish();
                                                break;
                                            case 1:
                                                androidx.activity.result.f fVar = welcomeActivity.f28458n;
                                                boolean zBooleanValue = ((Boolean) welcomeActivity.k.getValue()).booleanValue();
                                                boolean zBooleanValue2 = ((Boolean) welcomeActivity.f28456l.getValue()).booleanValue();
                                                Intent intent = new Intent(welcomeActivity, (Class<?>) LoginActivity.class);
                                                intent.putExtra("login_flow_can_return_to_entry", zBooleanValue);
                                                intent.putExtra("login_flow_open_mine", zBooleanValue2);
                                                Intent intent2 = welcomeActivity.getIntent();
                                                if (intent2 == null || (uB = V.c(intent2)) == null) {
                                                    uB = V.b();
                                                }
                                                V.d(intent, uB);
                                                fVar.a(intent);
                                                break;
                                            default:
                                                int i15 = WelcomeActivity.f28454o;
                                                WelcomeActivity welcomeActivity2 = this.f28791b;
                                                MMKV mmkv2 = welcomeActivity2.f28352b;
                                                List list2 = com.ugreen.common.g.f27641a;
                                                int i16 = 0;
                                                if (mmkv2.e("privacy_consent_granted", false)) {
                                                    welcomeActivity2.w();
                                                    break;
                                                } else if (!welcomeActivity2.f28457m && !welcomeActivity2.isFinishing() && !welcomeActivity2.isDestroyed()) {
                                                    welcomeActivity2.f28457m = true;
                                                    String string = welcomeActivity2.getString(R.string.tip);
                                                    String string2 = welcomeActivity2.getString(R.string.user_agreement);
                                                    kotlin.jvm.internal.h.f(string2, "getString(...)");
                                                    String string3 = welcomeActivity2.getString(R.string.privacy_policy);
                                                    kotlin.jvm.internal.h.f(string3, "getString(...)");
                                                    String string4 = welcomeActivity2.getString(R.string.personal_info_collection);
                                                    kotlin.jvm.internal.h.f(string4, "getString(...)");
                                                    String string5 = welcomeActivity2.getString(R.string.read_and_continue, string2, string3, string4);
                                                    kotlin.jvm.internal.h.f(string5, "getString(...)");
                                                    SpannableString spannableString = new SpannableString(string5);
                                                    int color = welcomeActivity2.getColor(R.color.color_font_secondary);
                                                    int color2 = welcomeActivity2.getColor(R.color.color_font_primary);
                                                    spannableString.setSpan(new ForegroundColorSpan(color), 0, string5.length(), 33);
                                                    for (Pair pair : t.b0(new Pair(string2, new l(welcomeActivity2, 1)), new Pair(string3, new l(welcomeActivity2, 2)), new Pair(string4, new l(welcomeActivity2, 3)))) {
                                                        Object objComponent1 = pair.component1();
                                                        kotlin.jvm.internal.h.f(objComponent1, "component1(...)");
                                                        String str = (String) objComponent1;
                                                        p051dc.a aVar = (p051dc.a) pair.component2();
                                                        int iL0 = q.L0(string5, str, 0, false, 6);
                                                        if (iL0 >= 0) {
                                                            int length = str.length() + iL0;
                                                            spannableString.setSpan(new ForegroundColorSpan(color2), iL0, length, 33);
                                                            spannableString.setSpan(new f(aVar, color2, 1), iL0, length, 33);
                                                        }
                                                    }
                                                    P pA = e0.a(string, 0, false, 0, 0, spannableString, 0, welcomeActivity2.getString(R.string.agree_and_continue), 0, welcomeActivity2.getString(R.string.cancel), null, 4191674);
                                                    AbstractC0924k0 supportFragmentManager = welcomeActivity2.getSupportFragmentManager();
                                                    kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
                                                    P.H(pA, supportFragmentManager, null, welcomeActivity2, new n(welcomeActivity2, i16), 10);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                Eb.k kVar6 = this.f28455i;
                                if (kVar6 == null) {
                                    kotlin.jvm.internal.h.n("binding");
                                    throw null;
                                }
                                ((UButton) kVar6.f1402g).setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.m

                                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                                    public final /* synthetic */ WelcomeActivity f28791b;

                                    {
                                        this.f28791b = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        U uB;
                                        int i13 = i12;
                                        WelcomeActivity welcomeActivity = this.f28791b;
                                        switch (i13) {
                                            case 0:
                                                int i14 = WelcomeActivity.f28454o;
                                                welcomeActivity.finish();
                                                break;
                                            case 1:
                                                androidx.activity.result.f fVar = welcomeActivity.f28458n;
                                                boolean zBooleanValue = ((Boolean) welcomeActivity.k.getValue()).booleanValue();
                                                boolean zBooleanValue2 = ((Boolean) welcomeActivity.f28456l.getValue()).booleanValue();
                                                Intent intent = new Intent(welcomeActivity, (Class<?>) LoginActivity.class);
                                                intent.putExtra("login_flow_can_return_to_entry", zBooleanValue);
                                                intent.putExtra("login_flow_open_mine", zBooleanValue2);
                                                Intent intent2 = welcomeActivity.getIntent();
                                                if (intent2 == null || (uB = V.c(intent2)) == null) {
                                                    uB = V.b();
                                                }
                                                V.d(intent, uB);
                                                fVar.a(intent);
                                                break;
                                            default:
                                                int i15 = WelcomeActivity.f28454o;
                                                WelcomeActivity welcomeActivity2 = this.f28791b;
                                                MMKV mmkv2 = welcomeActivity2.f28352b;
                                                List list2 = com.ugreen.common.g.f27641a;
                                                int i16 = 0;
                                                if (mmkv2.e("privacy_consent_granted", false)) {
                                                    welcomeActivity2.w();
                                                    break;
                                                } else if (!welcomeActivity2.f28457m && !welcomeActivity2.isFinishing() && !welcomeActivity2.isDestroyed()) {
                                                    welcomeActivity2.f28457m = true;
                                                    String string = welcomeActivity2.getString(R.string.tip);
                                                    String string2 = welcomeActivity2.getString(R.string.user_agreement);
                                                    kotlin.jvm.internal.h.f(string2, "getString(...)");
                                                    String string3 = welcomeActivity2.getString(R.string.privacy_policy);
                                                    kotlin.jvm.internal.h.f(string3, "getString(...)");
                                                    String string4 = welcomeActivity2.getString(R.string.personal_info_collection);
                                                    kotlin.jvm.internal.h.f(string4, "getString(...)");
                                                    String string5 = welcomeActivity2.getString(R.string.read_and_continue, string2, string3, string4);
                                                    kotlin.jvm.internal.h.f(string5, "getString(...)");
                                                    SpannableString spannableString = new SpannableString(string5);
                                                    int color = welcomeActivity2.getColor(R.color.color_font_secondary);
                                                    int color2 = welcomeActivity2.getColor(R.color.color_font_primary);
                                                    spannableString.setSpan(new ForegroundColorSpan(color), 0, string5.length(), 33);
                                                    for (Pair pair : t.b0(new Pair(string2, new l(welcomeActivity2, 1)), new Pair(string3, new l(welcomeActivity2, 2)), new Pair(string4, new l(welcomeActivity2, 3)))) {
                                                        Object objComponent1 = pair.component1();
                                                        kotlin.jvm.internal.h.f(objComponent1, "component1(...)");
                                                        String str = (String) objComponent1;
                                                        p051dc.a aVar = (p051dc.a) pair.component2();
                                                        int iL0 = q.L0(string5, str, 0, false, 6);
                                                        if (iL0 >= 0) {
                                                            int length = str.length() + iL0;
                                                            spannableString.setSpan(new ForegroundColorSpan(color2), iL0, length, 33);
                                                            spannableString.setSpan(new f(aVar, color2, 1), iL0, length, 33);
                                                        }
                                                    }
                                                    P pA = e0.a(string, 0, false, 0, 0, spannableString, 0, welcomeActivity2.getString(R.string.agree_and_continue), 0, welcomeActivity2.getString(R.string.cancel), null, 4191674);
                                                    AbstractC0924k0 supportFragmentManager = welcomeActivity2.getSupportFragmentManager();
                                                    kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
                                                    P.H(pA, supportFragmentManager, null, welcomeActivity2, new n(welcomeActivity2, i16), 10);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                Eb.k kVar7 = this.f28455i;
                                if (kVar7 == null) {
                                    kotlin.jvm.internal.h.n("binding");
                                    throw null;
                                }
                                final int i13 = 2;
                                ((UButton) kVar7.f1401f).setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.m

                                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                                    public final /* synthetic */ WelcomeActivity f28791b;

                                    {
                                        this.f28791b = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        U uB;
                                        int i14 = i13;
                                        WelcomeActivity welcomeActivity = this.f28791b;
                                        switch (i14) {
                                            case 0:
                                                int i15 = WelcomeActivity.f28454o;
                                                welcomeActivity.finish();
                                                break;
                                            case 1:
                                                androidx.activity.result.f fVar = welcomeActivity.f28458n;
                                                boolean zBooleanValue = ((Boolean) welcomeActivity.k.getValue()).booleanValue();
                                                boolean zBooleanValue2 = ((Boolean) welcomeActivity.f28456l.getValue()).booleanValue();
                                                Intent intent = new Intent(welcomeActivity, (Class<?>) LoginActivity.class);
                                                intent.putExtra("login_flow_can_return_to_entry", zBooleanValue);
                                                intent.putExtra("login_flow_open_mine", zBooleanValue2);
                                                Intent intent2 = welcomeActivity.getIntent();
                                                if (intent2 == null || (uB = V.c(intent2)) == null) {
                                                    uB = V.b();
                                                }
                                                V.d(intent, uB);
                                                fVar.a(intent);
                                                break;
                                            default:
                                                int i16 = WelcomeActivity.f28454o;
                                                WelcomeActivity welcomeActivity2 = this.f28791b;
                                                MMKV mmkv2 = welcomeActivity2.f28352b;
                                                List list2 = com.ugreen.common.g.f27641a;
                                                int i17 = 0;
                                                if (mmkv2.e("privacy_consent_granted", false)) {
                                                    welcomeActivity2.w();
                                                    break;
                                                } else if (!welcomeActivity2.f28457m && !welcomeActivity2.isFinishing() && !welcomeActivity2.isDestroyed()) {
                                                    welcomeActivity2.f28457m = true;
                                                    String string = welcomeActivity2.getString(R.string.tip);
                                                    String string2 = welcomeActivity2.getString(R.string.user_agreement);
                                                    kotlin.jvm.internal.h.f(string2, "getString(...)");
                                                    String string3 = welcomeActivity2.getString(R.string.privacy_policy);
                                                    kotlin.jvm.internal.h.f(string3, "getString(...)");
                                                    String string4 = welcomeActivity2.getString(R.string.personal_info_collection);
                                                    kotlin.jvm.internal.h.f(string4, "getString(...)");
                                                    String string5 = welcomeActivity2.getString(R.string.read_and_continue, string2, string3, string4);
                                                    kotlin.jvm.internal.h.f(string5, "getString(...)");
                                                    SpannableString spannableString = new SpannableString(string5);
                                                    int color = welcomeActivity2.getColor(R.color.color_font_secondary);
                                                    int color2 = welcomeActivity2.getColor(R.color.color_font_primary);
                                                    spannableString.setSpan(new ForegroundColorSpan(color), 0, string5.length(), 33);
                                                    for (Pair pair : t.b0(new Pair(string2, new l(welcomeActivity2, 1)), new Pair(string3, new l(welcomeActivity2, 2)), new Pair(string4, new l(welcomeActivity2, 3)))) {
                                                        Object objComponent1 = pair.component1();
                                                        kotlin.jvm.internal.h.f(objComponent1, "component1(...)");
                                                        String str = (String) objComponent1;
                                                        p051dc.a aVar = (p051dc.a) pair.component2();
                                                        int iL0 = q.L0(string5, str, 0, false, 6);
                                                        if (iL0 >= 0) {
                                                            int length = str.length() + iL0;
                                                            spannableString.setSpan(new ForegroundColorSpan(color2), iL0, length, 33);
                                                            spannableString.setSpan(new f(aVar, color2, 1), iL0, length, 33);
                                                        }
                                                    }
                                                    P pA = e0.a(string, 0, false, 0, 0, spannableString, 0, welcomeActivity2.getString(R.string.agree_and_continue), 0, welcomeActivity2.getString(R.string.cancel), null, 4191674);
                                                    AbstractC0924k0 supportFragmentManager = welcomeActivity2.getSupportFragmentManager();
                                                    kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
                                                    P.H(pA, supportFragmentManager, null, welcomeActivity2, new n(welcomeActivity2, i17), 10);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                final int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dp_24);
                                Eb.k kVar8 = this.f28455i;
                                if (kVar8 == null) {
                                    kotlin.jvm.internal.h.n("binding");
                                    throw null;
                                }
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) kVar8.f1398b;
                                B b10 = new B() { // from class: com.ugreen.iot.ui.o
                                    @Override // androidx.core.view.B
                                    public final L0 onApplyWindowInsets(View view, L0 l3) {
                                        int i14 = WelcomeActivity.f28454o;
                                        kotlin.jvm.internal.h.g(view, "<unused var>");
                                        p093h0.c cVarG = l3.f12715a.g(519);
                                        kotlin.jvm.internal.h.f(cVarG, "getInsets(...)");
                                        WelcomeActivity welcomeActivity = this.f28815a;
                                        Eb.k kVar9 = welcomeActivity.f28455i;
                                        if (kVar9 == null) {
                                            kotlin.jvm.internal.h.n("binding");
                                            throw null;
                                        }
                                        ViewGroup.LayoutParams layoutParams = ((UButton) kVar9.f1401f).getLayoutParams();
                                        kotlin.jvm.internal.h.e(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                                        p001a0.e eVar = (p001a0.e) layoutParams;
                                        ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = dimensionPixelSize + cVarG.f30717d;
                                        Eb.k kVar10 = welcomeActivity.f28455i;
                                        if (kVar10 == null) {
                                            kotlin.jvm.internal.h.n("binding");
                                            throw null;
                                        }
                                        ((UButton) kVar10.f1401f).setLayoutParams(eVar);
                                        Eb.k kVar11 = welcomeActivity.f28455i;
                                        if (kVar11 == null) {
                                            kotlin.jvm.internal.h.n("binding");
                                            throw null;
                                        }
                                        ViewGroup.LayoutParams layoutParams2 = ((ImageButton) kVar11.f1400e).getLayoutParams();
                                        kotlin.jvm.internal.h.e(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                                        p001a0.e eVar2 = (p001a0.e) layoutParams2;
                                        ((ViewGroup.MarginLayoutParams) eVar2).topMargin = cVarG.f30716b;
                                        Eb.k kVar12 = welcomeActivity.f28455i;
                                        if (kVar12 != null) {
                                            ((ImageButton) kVar12.f1400e).setLayoutParams(eVar2);
                                            return l3;
                                        }
                                        kotlin.jvm.internal.h.n("binding");
                                        throw null;
                                    }
                                };
                                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                                W.m(constraintLayout2, b10);
                                Eb.k kVar9 = this.f28455i;
                                if (kVar9 == null) {
                                    kotlin.jvm.internal.h.n("binding");
                                    throw null;
                                }
                                androidx.core.view.U.c((ConstraintLayout) kVar9.f1398b);
                                EnvData envData = (EnvData) p087g9.c.f30625a.e().d().getValue();
                                if (envData != null) {
                                    String countryId = envData.getCountryId();
                                    String language = Locale.getDefault().getLanguage();
                                    kotlin.jvm.internal.h.f(language, "getLanguage(...)");
                                    s(countryId, language, envData.getAppUrl());
                                }
                                if (!getIntent().getBooleanExtra("login_flow_show_privacy_on_start", false) || mmkv.e("isAgreed", false)) {
                                    return;
                                }
                                Eb.k kVar10 = this.f28455i;
                                if (kVar10 != null) {
                                    ((ConstraintLayout) kVar10.f1398b).post(new com.facebook.react.packagerconnection.a(this, 23));
                                    return;
                                } else {
                                    kotlin.jvm.internal.h.n("binding");
                                    throw null;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    public final void w() {
        EnvData envData = (EnvData) p087g9.c.f30625a.e().d().getValue();
        if (envData == null) {
            envData = null;
        } else {
            Lazy lazy = com.ugreen.common.session.c.f27675e;
            com.ugreen.common.session.c cVarM = p000a.a.M();
            if (!cVarM.b() || !cVarM.c()) {
                cVarM.d(envData, "", "", null);
            }
        }
        if (envData == null) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.e("WelcomeActivity", "Cannot enter guest mode because no environment is selected");
            return;
        }
        String str = com.ugreen.common.g.f27624D;
        MMKV mmkv = this.f28352b;
        mmkv.n(str, true);
        mmkv.m("userId", "");
        mmkv.m("token", "");
        String countryId = envData.getCountryId();
        String language = Locale.getDefault().getLanguage();
        kotlin.jvm.internal.h.f(language, "getLanguage(...)");
        s(countryId, language, envData.getAppUrl());
        V.a(this, ((Boolean) this.k.getValue()).booleanValue(), ((Boolean) this.f28456l.getValue()).booleanValue());
    }
}
