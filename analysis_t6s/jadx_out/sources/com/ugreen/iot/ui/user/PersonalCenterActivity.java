package com.ugreen.iot.ui.user;

import F9.C0215s;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.hermes.intl.Constants;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.care.domain.model.SelectorItemType;
import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.C1617f0;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/iot/ui/user/PersonalCenterActivity;", "Lcom/ugreen/iot/base/f;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PersonalCenterActivity extends com.ugreen.iot.base.f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f28925m = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0215s f28926i;
    public String j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f28927l;

    public PersonalCenterActivity() {
        kotlin.jvm.internal.k.f33897a.b(C1617f0.class);
        new p051dc.a() { // from class: com.ugreen.iot.ui.user.PersonalCenterActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        };
        final p051dc.a aVar = null;
        new p051dc.a() { // from class: com.ugreen.iot.ui.user.PersonalCenterActivity$special$$inlined$viewModels$default$3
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
        };
        this.j = "";
        this.k = "";
        this.f28927l = "";
    }

    @Override // com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_personal_center, (ViewGroup) null, false);
        int i3 = R.id.include_title;
        View viewT = p095h3.d.t(R.id.include_title, viewInflate);
        if (viewT != null) {
            Eb.b bVarD = Eb.b.d(viewT);
            i3 = R.id.iv_user_icon;
            ImageView imageView = (ImageView) p095h3.d.t(R.id.iv_user_icon, viewInflate);
            if (imageView != null) {
                i3 = R.id.ll_about;
                LinearLayout linearLayout = (LinearLayout) p095h3.d.t(R.id.ll_about, viewInflate);
                if (linearLayout != null) {
                    i3 = R.id.ll_account_security;
                    LinearLayout linearLayout2 = (LinearLayout) p095h3.d.t(R.id.ll_account_security, viewInflate);
                    if (linearLayout2 != null) {
                        i3 = R.id.ll_data_management;
                        LinearLayout linearLayout3 = (LinearLayout) p095h3.d.t(R.id.ll_data_management, viewInflate);
                        if (linearLayout3 != null) {
                            i3 = R.id.ll_information_protection;
                            LinearLayout linearLayout4 = (LinearLayout) p095h3.d.t(R.id.ll_information_protection, viewInflate);
                            if (linearLayout4 != null) {
                                i3 = R.id.ll_language_setting;
                                LinearLayout linearLayout5 = (LinearLayout) p095h3.d.t(R.id.ll_language_setting, viewInflate);
                                if (linearLayout5 != null) {
                                    i3 = R.id.ll_personal_information;
                                    LinearLayout linearLayout6 = (LinearLayout) p095h3.d.t(R.id.ll_personal_information, viewInflate);
                                    if (linearLayout6 != null) {
                                        i3 = R.id.tv_language;
                                        TextView textView = (TextView) p095h3.d.t(R.id.tv_language, viewInflate);
                                        if (textView != null) {
                                            i3 = R.id.tv_user_name;
                                            TextView textView2 = (TextView) p095h3.d.t(R.id.tv_user_name, viewInflate);
                                            if (textView2 != null) {
                                                i3 = R.id.tv_user_phone;
                                                TextView textView3 = (TextView) p095h3.d.t(R.id.tv_user_phone, viewInflate);
                                                if (textView3 != null) {
                                                    LinearLayout linearLayout7 = (LinearLayout) viewInflate;
                                                    this.f28926i = new C0215s(linearLayout7, bVarD, imageView, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, linearLayout6, textView, textView2, textView3);
                                                    setContentView(linearLayout7);
                                                    C0215s c0215s = this.f28926i;
                                                    if (c0215s == null) {
                                                        kotlin.jvm.internal.h.n("binding");
                                                        throw null;
                                                    }
                                                    final int i10 = 0;
                                                    ((ImageView) c0215s.f2011b.f1359d).setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.W

                                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                        public final /* synthetic */ PersonalCenterActivity f28971b;

                                                        {
                                                            this.f28971b = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            int i11 = i10;
                                                            PersonalCenterActivity personalCenterActivity = this.f28971b;
                                                            switch (i11) {
                                                                case 0:
                                                                    int i12 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.finish();
                                                                    break;
                                                                case 1:
                                                                    int i13 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else {
                                                                        personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) PersonalInformationActivity.class));
                                                                    }
                                                                    break;
                                                                case 2:
                                                                    int i14 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else {
                                                                        personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) AccountSecurityActivity.class));
                                                                    }
                                                                    break;
                                                                case 3:
                                                                    int i15 = PersonalCenterActivity.f28925m;
                                                                    SelectorItemType type = SelectorItemType.Single;
                                                                    kotlin.jvm.internal.h.g(type, "type");
                                                                    com.ugreen.iot.ui.dialog.k kVar = new com.ugreen.iot.ui.dialog.k();
                                                                    Bundle bundle2 = new Bundle();
                                                                    bundle2.putString("type", type.name());
                                                                    kVar.setArguments(bundle2);
                                                                    kVar.f28624g = new r(personalCenterActivity, 2);
                                                                    String language = Locale.getDefault().getLanguage();
                                                                    String[] strArr = {"zh-Hans", "en", "ja", "es", "ru", "tr", "th", "vi", "in", "id"};
                                                                    if (!kotlin.collections.p.c0(personalCenterActivity.f28354e, strArr) && !kotlin.collections.p.c0(language, strArr) && !kotlin.collections.p.c0("zh-Hans", strArr)) {
                                                                        personalCenterActivity.f28354e = "en";
                                                                    }
                                                                    String str = (kotlin.jvm.internal.h.b(personalCenterActivity.f28354e, "zh") || kotlin.jvm.internal.h.b(personalCenterActivity.f28354e, "zh-Hans")) ? "zh-Hans" : personalCenterActivity.f28354e;
                                                                    List items = kotlin.collections.t.b0(new p022b9.i("zh-Hans", new com.ugreen.common.dbmigr.e(22), kotlin.jvm.internal.h.b(str, "zh-Hans")), new p022b9.i("en", new com.ugreen.common.dbmigr.e(23), kotlin.jvm.internal.h.b(str, "en")), new p022b9.i("ru", new com.ugreen.common.dbmigr.e(15), kotlin.jvm.internal.h.b(str, "ru")), new p022b9.i("ja", new com.ugreen.common.dbmigr.e(16), kotlin.jvm.internal.h.b(str, "ja")), new p022b9.i("es", new com.ugreen.common.dbmigr.e(17), kotlin.jvm.internal.h.b(str, "es")), new p022b9.i("tr", new com.ugreen.common.dbmigr.e(18), kotlin.jvm.internal.h.b(str, "tr")), new p022b9.i("th", new com.ugreen.common.dbmigr.e(19), kotlin.jvm.internal.h.b(str, "th")), new p022b9.i("vi", new com.ugreen.common.dbmigr.e(20), kotlin.jvm.internal.h.b(str, "vi")), new p022b9.i("in", new com.ugreen.common.dbmigr.e(21), kotlin.jvm.internal.h.b(str, "in")));
                                                                    kotlin.jvm.internal.h.g(items, "items");
                                                                    U0 u3 = kVar.f28625h;
                                                                    u3.getClass();
                                                                    u3.l(null, items);
                                                                    kVar.f28602e.k(personalCenterActivity.getString(R.string.language_settings));
                                                                    break;
                                                                case 4:
                                                                    int i16 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else if (Build.VERSION.SDK_INT <= 27) {
                                                                        String string = personalCenterActivity.getString(R.string.the_system_version_is_too_low_to_use);
                                                                        kotlin.jvm.internal.h.f(string, "getString(...)");
                                                                        personalCenterActivity.v(string);
                                                                    } else {
                                                                        Intent intentN = personalCenterActivity.n();
                                                                        intentN.putExtra("type", "");
                                                                        intentN.putExtra("name", "");
                                                                        intentN.putExtra("address", "");
                                                                        intentN.putExtra("classicState", 0);
                                                                        intentN.putExtra("productType", 0);
                                                                        intentN.putExtra("pageType", 1);
                                                                        personalCenterActivity.startActivity(intentN);
                                                                    }
                                                                    break;
                                                                case 5:
                                                                    int i17 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) InformationProtectionActivity.class));
                                                                    break;
                                                                default:
                                                                    int i18 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) AboutActivity.class));
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    C0215s c0215s2 = this.f28926i;
                                                    if (c0215s2 == null) {
                                                        kotlin.jvm.internal.h.n("binding");
                                                        throw null;
                                                    }
                                                    ((TextView) c0215s2.f2011b.c).setText(getString(R.string.user_info));
                                                    o();
                                                    MMKV mmkv = this.f28352b;
                                                    this.j = String.valueOf(mmkv.j("userId", ""));
                                                    this.k = String.valueOf(mmkv.j("token", ""));
                                                    this.f28927l = String.valueOf(mmkv.j(ak.f23976a, ""));
                                                    C0215s c0215s3 = this.f28926i;
                                                    if (c0215s3 == null) {
                                                        kotlin.jvm.internal.h.n("binding");
                                                        throw null;
                                                    }
                                                    final int i11 = 1;
                                                    c0215s3.f2017i.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.W

                                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                        public final /* synthetic */ PersonalCenterActivity f28971b;

                                                        {
                                                            this.f28971b = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            int i12 = i11;
                                                            PersonalCenterActivity personalCenterActivity = this.f28971b;
                                                            switch (i12) {
                                                                case 0:
                                                                    int i13 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.finish();
                                                                    break;
                                                                case 1:
                                                                    int i14 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else {
                                                                        personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) PersonalInformationActivity.class));
                                                                    }
                                                                    break;
                                                                case 2:
                                                                    int i15 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else {
                                                                        personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) AccountSecurityActivity.class));
                                                                    }
                                                                    break;
                                                                case 3:
                                                                    int i16 = PersonalCenterActivity.f28925m;
                                                                    SelectorItemType type = SelectorItemType.Single;
                                                                    kotlin.jvm.internal.h.g(type, "type");
                                                                    com.ugreen.iot.ui.dialog.k kVar = new com.ugreen.iot.ui.dialog.k();
                                                                    Bundle bundle2 = new Bundle();
                                                                    bundle2.putString("type", type.name());
                                                                    kVar.setArguments(bundle2);
                                                                    kVar.f28624g = new r(personalCenterActivity, 2);
                                                                    String language = Locale.getDefault().getLanguage();
                                                                    String[] strArr = {"zh-Hans", "en", "ja", "es", "ru", "tr", "th", "vi", "in", "id"};
                                                                    if (!kotlin.collections.p.c0(personalCenterActivity.f28354e, strArr) && !kotlin.collections.p.c0(language, strArr) && !kotlin.collections.p.c0("zh-Hans", strArr)) {
                                                                        personalCenterActivity.f28354e = "en";
                                                                    }
                                                                    String str = (kotlin.jvm.internal.h.b(personalCenterActivity.f28354e, "zh") || kotlin.jvm.internal.h.b(personalCenterActivity.f28354e, "zh-Hans")) ? "zh-Hans" : personalCenterActivity.f28354e;
                                                                    List items = kotlin.collections.t.b0(new p022b9.i("zh-Hans", new com.ugreen.common.dbmigr.e(22), kotlin.jvm.internal.h.b(str, "zh-Hans")), new p022b9.i("en", new com.ugreen.common.dbmigr.e(23), kotlin.jvm.internal.h.b(str, "en")), new p022b9.i("ru", new com.ugreen.common.dbmigr.e(15), kotlin.jvm.internal.h.b(str, "ru")), new p022b9.i("ja", new com.ugreen.common.dbmigr.e(16), kotlin.jvm.internal.h.b(str, "ja")), new p022b9.i("es", new com.ugreen.common.dbmigr.e(17), kotlin.jvm.internal.h.b(str, "es")), new p022b9.i("tr", new com.ugreen.common.dbmigr.e(18), kotlin.jvm.internal.h.b(str, "tr")), new p022b9.i("th", new com.ugreen.common.dbmigr.e(19), kotlin.jvm.internal.h.b(str, "th")), new p022b9.i("vi", new com.ugreen.common.dbmigr.e(20), kotlin.jvm.internal.h.b(str, "vi")), new p022b9.i("in", new com.ugreen.common.dbmigr.e(21), kotlin.jvm.internal.h.b(str, "in")));
                                                                    kotlin.jvm.internal.h.g(items, "items");
                                                                    U0 u3 = kVar.f28625h;
                                                                    u3.getClass();
                                                                    u3.l(null, items);
                                                                    kVar.f28602e.k(personalCenterActivity.getString(R.string.language_settings));
                                                                    break;
                                                                case 4:
                                                                    int i17 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else if (Build.VERSION.SDK_INT <= 27) {
                                                                        String string = personalCenterActivity.getString(R.string.the_system_version_is_too_low_to_use);
                                                                        kotlin.jvm.internal.h.f(string, "getString(...)");
                                                                        personalCenterActivity.v(string);
                                                                    } else {
                                                                        Intent intentN = personalCenterActivity.n();
                                                                        intentN.putExtra("type", "");
                                                                        intentN.putExtra("name", "");
                                                                        intentN.putExtra("address", "");
                                                                        intentN.putExtra("classicState", 0);
                                                                        intentN.putExtra("productType", 0);
                                                                        intentN.putExtra("pageType", 1);
                                                                        personalCenterActivity.startActivity(intentN);
                                                                    }
                                                                    break;
                                                                case 5:
                                                                    int i18 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) InformationProtectionActivity.class));
                                                                    break;
                                                                default:
                                                                    int i19 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) AboutActivity.class));
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    C0215s c0215s4 = this.f28926i;
                                                    if (c0215s4 == null) {
                                                        kotlin.jvm.internal.h.n("binding");
                                                        throw null;
                                                    }
                                                    final int i12 = 2;
                                                    c0215s4.f2013e.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.W

                                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                        public final /* synthetic */ PersonalCenterActivity f28971b;

                                                        {
                                                            this.f28971b = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            int i13 = i12;
                                                            PersonalCenterActivity personalCenterActivity = this.f28971b;
                                                            switch (i13) {
                                                                case 0:
                                                                    int i14 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.finish();
                                                                    break;
                                                                case 1:
                                                                    int i15 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else {
                                                                        personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) PersonalInformationActivity.class));
                                                                    }
                                                                    break;
                                                                case 2:
                                                                    int i16 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else {
                                                                        personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) AccountSecurityActivity.class));
                                                                    }
                                                                    break;
                                                                case 3:
                                                                    int i17 = PersonalCenterActivity.f28925m;
                                                                    SelectorItemType type = SelectorItemType.Single;
                                                                    kotlin.jvm.internal.h.g(type, "type");
                                                                    com.ugreen.iot.ui.dialog.k kVar = new com.ugreen.iot.ui.dialog.k();
                                                                    Bundle bundle2 = new Bundle();
                                                                    bundle2.putString("type", type.name());
                                                                    kVar.setArguments(bundle2);
                                                                    kVar.f28624g = new r(personalCenterActivity, 2);
                                                                    String language = Locale.getDefault().getLanguage();
                                                                    String[] strArr = {"zh-Hans", "en", "ja", "es", "ru", "tr", "th", "vi", "in", "id"};
                                                                    if (!kotlin.collections.p.c0(personalCenterActivity.f28354e, strArr) && !kotlin.collections.p.c0(language, strArr) && !kotlin.collections.p.c0("zh-Hans", strArr)) {
                                                                        personalCenterActivity.f28354e = "en";
                                                                    }
                                                                    String str = (kotlin.jvm.internal.h.b(personalCenterActivity.f28354e, "zh") || kotlin.jvm.internal.h.b(personalCenterActivity.f28354e, "zh-Hans")) ? "zh-Hans" : personalCenterActivity.f28354e;
                                                                    List items = kotlin.collections.t.b0(new p022b9.i("zh-Hans", new com.ugreen.common.dbmigr.e(22), kotlin.jvm.internal.h.b(str, "zh-Hans")), new p022b9.i("en", new com.ugreen.common.dbmigr.e(23), kotlin.jvm.internal.h.b(str, "en")), new p022b9.i("ru", new com.ugreen.common.dbmigr.e(15), kotlin.jvm.internal.h.b(str, "ru")), new p022b9.i("ja", new com.ugreen.common.dbmigr.e(16), kotlin.jvm.internal.h.b(str, "ja")), new p022b9.i("es", new com.ugreen.common.dbmigr.e(17), kotlin.jvm.internal.h.b(str, "es")), new p022b9.i("tr", new com.ugreen.common.dbmigr.e(18), kotlin.jvm.internal.h.b(str, "tr")), new p022b9.i("th", new com.ugreen.common.dbmigr.e(19), kotlin.jvm.internal.h.b(str, "th")), new p022b9.i("vi", new com.ugreen.common.dbmigr.e(20), kotlin.jvm.internal.h.b(str, "vi")), new p022b9.i("in", new com.ugreen.common.dbmigr.e(21), kotlin.jvm.internal.h.b(str, "in")));
                                                                    kotlin.jvm.internal.h.g(items, "items");
                                                                    U0 u3 = kVar.f28625h;
                                                                    u3.getClass();
                                                                    u3.l(null, items);
                                                                    kVar.f28602e.k(personalCenterActivity.getString(R.string.language_settings));
                                                                    break;
                                                                case 4:
                                                                    int i18 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else if (Build.VERSION.SDK_INT <= 27) {
                                                                        String string = personalCenterActivity.getString(R.string.the_system_version_is_too_low_to_use);
                                                                        kotlin.jvm.internal.h.f(string, "getString(...)");
                                                                        personalCenterActivity.v(string);
                                                                    } else {
                                                                        Intent intentN = personalCenterActivity.n();
                                                                        intentN.putExtra("type", "");
                                                                        intentN.putExtra("name", "");
                                                                        intentN.putExtra("address", "");
                                                                        intentN.putExtra("classicState", 0);
                                                                        intentN.putExtra("productType", 0);
                                                                        intentN.putExtra("pageType", 1);
                                                                        personalCenterActivity.startActivity(intentN);
                                                                    }
                                                                    break;
                                                                case 5:
                                                                    int i19 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) InformationProtectionActivity.class));
                                                                    break;
                                                                default:
                                                                    int i110 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) AboutActivity.class));
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    C0215s c0215s5 = this.f28926i;
                                                    if (c0215s5 == null) {
                                                        kotlin.jvm.internal.h.n("binding");
                                                        throw null;
                                                    }
                                                    final int i13 = 3;
                                                    c0215s5.f2016h.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.W

                                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                        public final /* synthetic */ PersonalCenterActivity f28971b;

                                                        {
                                                            this.f28971b = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            int i14 = i13;
                                                            PersonalCenterActivity personalCenterActivity = this.f28971b;
                                                            switch (i14) {
                                                                case 0:
                                                                    int i15 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.finish();
                                                                    break;
                                                                case 1:
                                                                    int i16 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else {
                                                                        personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) PersonalInformationActivity.class));
                                                                    }
                                                                    break;
                                                                case 2:
                                                                    int i17 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else {
                                                                        personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) AccountSecurityActivity.class));
                                                                    }
                                                                    break;
                                                                case 3:
                                                                    int i18 = PersonalCenterActivity.f28925m;
                                                                    SelectorItemType type = SelectorItemType.Single;
                                                                    kotlin.jvm.internal.h.g(type, "type");
                                                                    com.ugreen.iot.ui.dialog.k kVar = new com.ugreen.iot.ui.dialog.k();
                                                                    Bundle bundle2 = new Bundle();
                                                                    bundle2.putString("type", type.name());
                                                                    kVar.setArguments(bundle2);
                                                                    kVar.f28624g = new r(personalCenterActivity, 2);
                                                                    String language = Locale.getDefault().getLanguage();
                                                                    String[] strArr = {"zh-Hans", "en", "ja", "es", "ru", "tr", "th", "vi", "in", "id"};
                                                                    if (!kotlin.collections.p.c0(personalCenterActivity.f28354e, strArr) && !kotlin.collections.p.c0(language, strArr) && !kotlin.collections.p.c0("zh-Hans", strArr)) {
                                                                        personalCenterActivity.f28354e = "en";
                                                                    }
                                                                    String str = (kotlin.jvm.internal.h.b(personalCenterActivity.f28354e, "zh") || kotlin.jvm.internal.h.b(personalCenterActivity.f28354e, "zh-Hans")) ? "zh-Hans" : personalCenterActivity.f28354e;
                                                                    List items = kotlin.collections.t.b0(new p022b9.i("zh-Hans", new com.ugreen.common.dbmigr.e(22), kotlin.jvm.internal.h.b(str, "zh-Hans")), new p022b9.i("en", new com.ugreen.common.dbmigr.e(23), kotlin.jvm.internal.h.b(str, "en")), new p022b9.i("ru", new com.ugreen.common.dbmigr.e(15), kotlin.jvm.internal.h.b(str, "ru")), new p022b9.i("ja", new com.ugreen.common.dbmigr.e(16), kotlin.jvm.internal.h.b(str, "ja")), new p022b9.i("es", new com.ugreen.common.dbmigr.e(17), kotlin.jvm.internal.h.b(str, "es")), new p022b9.i("tr", new com.ugreen.common.dbmigr.e(18), kotlin.jvm.internal.h.b(str, "tr")), new p022b9.i("th", new com.ugreen.common.dbmigr.e(19), kotlin.jvm.internal.h.b(str, "th")), new p022b9.i("vi", new com.ugreen.common.dbmigr.e(20), kotlin.jvm.internal.h.b(str, "vi")), new p022b9.i("in", new com.ugreen.common.dbmigr.e(21), kotlin.jvm.internal.h.b(str, "in")));
                                                                    kotlin.jvm.internal.h.g(items, "items");
                                                                    U0 u3 = kVar.f28625h;
                                                                    u3.getClass();
                                                                    u3.l(null, items);
                                                                    kVar.f28602e.k(personalCenterActivity.getString(R.string.language_settings));
                                                                    break;
                                                                case 4:
                                                                    int i19 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else if (Build.VERSION.SDK_INT <= 27) {
                                                                        String string = personalCenterActivity.getString(R.string.the_system_version_is_too_low_to_use);
                                                                        kotlin.jvm.internal.h.f(string, "getString(...)");
                                                                        personalCenterActivity.v(string);
                                                                    } else {
                                                                        Intent intentN = personalCenterActivity.n();
                                                                        intentN.putExtra("type", "");
                                                                        intentN.putExtra("name", "");
                                                                        intentN.putExtra("address", "");
                                                                        intentN.putExtra("classicState", 0);
                                                                        intentN.putExtra("productType", 0);
                                                                        intentN.putExtra("pageType", 1);
                                                                        personalCenterActivity.startActivity(intentN);
                                                                    }
                                                                    break;
                                                                case 5:
                                                                    int i110 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) InformationProtectionActivity.class));
                                                                    break;
                                                                default:
                                                                    int i111 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) AboutActivity.class));
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    C0215s c0215s6 = this.f28926i;
                                                    if (c0215s6 == null) {
                                                        kotlin.jvm.internal.h.n("binding");
                                                        throw null;
                                                    }
                                                    final int i14 = 4;
                                                    c0215s6.f2014f.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.W

                                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                        public final /* synthetic */ PersonalCenterActivity f28971b;

                                                        {
                                                            this.f28971b = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            int i15 = i14;
                                                            PersonalCenterActivity personalCenterActivity = this.f28971b;
                                                            switch (i15) {
                                                                case 0:
                                                                    int i16 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.finish();
                                                                    break;
                                                                case 1:
                                                                    int i17 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else {
                                                                        personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) PersonalInformationActivity.class));
                                                                    }
                                                                    break;
                                                                case 2:
                                                                    int i18 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else {
                                                                        personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) AccountSecurityActivity.class));
                                                                    }
                                                                    break;
                                                                case 3:
                                                                    int i19 = PersonalCenterActivity.f28925m;
                                                                    SelectorItemType type = SelectorItemType.Single;
                                                                    kotlin.jvm.internal.h.g(type, "type");
                                                                    com.ugreen.iot.ui.dialog.k kVar = new com.ugreen.iot.ui.dialog.k();
                                                                    Bundle bundle2 = new Bundle();
                                                                    bundle2.putString("type", type.name());
                                                                    kVar.setArguments(bundle2);
                                                                    kVar.f28624g = new r(personalCenterActivity, 2);
                                                                    String language = Locale.getDefault().getLanguage();
                                                                    String[] strArr = {"zh-Hans", "en", "ja", "es", "ru", "tr", "th", "vi", "in", "id"};
                                                                    if (!kotlin.collections.p.c0(personalCenterActivity.f28354e, strArr) && !kotlin.collections.p.c0(language, strArr) && !kotlin.collections.p.c0("zh-Hans", strArr)) {
                                                                        personalCenterActivity.f28354e = "en";
                                                                    }
                                                                    String str = (kotlin.jvm.internal.h.b(personalCenterActivity.f28354e, "zh") || kotlin.jvm.internal.h.b(personalCenterActivity.f28354e, "zh-Hans")) ? "zh-Hans" : personalCenterActivity.f28354e;
                                                                    List items = kotlin.collections.t.b0(new p022b9.i("zh-Hans", new com.ugreen.common.dbmigr.e(22), kotlin.jvm.internal.h.b(str, "zh-Hans")), new p022b9.i("en", new com.ugreen.common.dbmigr.e(23), kotlin.jvm.internal.h.b(str, "en")), new p022b9.i("ru", new com.ugreen.common.dbmigr.e(15), kotlin.jvm.internal.h.b(str, "ru")), new p022b9.i("ja", new com.ugreen.common.dbmigr.e(16), kotlin.jvm.internal.h.b(str, "ja")), new p022b9.i("es", new com.ugreen.common.dbmigr.e(17), kotlin.jvm.internal.h.b(str, "es")), new p022b9.i("tr", new com.ugreen.common.dbmigr.e(18), kotlin.jvm.internal.h.b(str, "tr")), new p022b9.i("th", new com.ugreen.common.dbmigr.e(19), kotlin.jvm.internal.h.b(str, "th")), new p022b9.i("vi", new com.ugreen.common.dbmigr.e(20), kotlin.jvm.internal.h.b(str, "vi")), new p022b9.i("in", new com.ugreen.common.dbmigr.e(21), kotlin.jvm.internal.h.b(str, "in")));
                                                                    kotlin.jvm.internal.h.g(items, "items");
                                                                    U0 u3 = kVar.f28625h;
                                                                    u3.getClass();
                                                                    u3.l(null, items);
                                                                    kVar.f28602e.k(personalCenterActivity.getString(R.string.language_settings));
                                                                    break;
                                                                case 4:
                                                                    int i110 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else if (Build.VERSION.SDK_INT <= 27) {
                                                                        String string = personalCenterActivity.getString(R.string.the_system_version_is_too_low_to_use);
                                                                        kotlin.jvm.internal.h.f(string, "getString(...)");
                                                                        personalCenterActivity.v(string);
                                                                    } else {
                                                                        Intent intentN = personalCenterActivity.n();
                                                                        intentN.putExtra("type", "");
                                                                        intentN.putExtra("name", "");
                                                                        intentN.putExtra("address", "");
                                                                        intentN.putExtra("classicState", 0);
                                                                        intentN.putExtra("productType", 0);
                                                                        intentN.putExtra("pageType", 1);
                                                                        personalCenterActivity.startActivity(intentN);
                                                                    }
                                                                    break;
                                                                case 5:
                                                                    int i111 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) InformationProtectionActivity.class));
                                                                    break;
                                                                default:
                                                                    int i112 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) AboutActivity.class));
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    C0215s c0215s7 = this.f28926i;
                                                    if (c0215s7 == null) {
                                                        kotlin.jvm.internal.h.n("binding");
                                                        throw null;
                                                    }
                                                    final int i15 = 5;
                                                    c0215s7.f2015g.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.W

                                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                        public final /* synthetic */ PersonalCenterActivity f28971b;

                                                        {
                                                            this.f28971b = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            int i16 = i15;
                                                            PersonalCenterActivity personalCenterActivity = this.f28971b;
                                                            switch (i16) {
                                                                case 0:
                                                                    int i17 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.finish();
                                                                    break;
                                                                case 1:
                                                                    int i18 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else {
                                                                        personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) PersonalInformationActivity.class));
                                                                    }
                                                                    break;
                                                                case 2:
                                                                    int i19 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else {
                                                                        personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) AccountSecurityActivity.class));
                                                                    }
                                                                    break;
                                                                case 3:
                                                                    int i110 = PersonalCenterActivity.f28925m;
                                                                    SelectorItemType type = SelectorItemType.Single;
                                                                    kotlin.jvm.internal.h.g(type, "type");
                                                                    com.ugreen.iot.ui.dialog.k kVar = new com.ugreen.iot.ui.dialog.k();
                                                                    Bundle bundle2 = new Bundle();
                                                                    bundle2.putString("type", type.name());
                                                                    kVar.setArguments(bundle2);
                                                                    kVar.f28624g = new r(personalCenterActivity, 2);
                                                                    String language = Locale.getDefault().getLanguage();
                                                                    String[] strArr = {"zh-Hans", "en", "ja", "es", "ru", "tr", "th", "vi", "in", "id"};
                                                                    if (!kotlin.collections.p.c0(personalCenterActivity.f28354e, strArr) && !kotlin.collections.p.c0(language, strArr) && !kotlin.collections.p.c0("zh-Hans", strArr)) {
                                                                        personalCenterActivity.f28354e = "en";
                                                                    }
                                                                    String str = (kotlin.jvm.internal.h.b(personalCenterActivity.f28354e, "zh") || kotlin.jvm.internal.h.b(personalCenterActivity.f28354e, "zh-Hans")) ? "zh-Hans" : personalCenterActivity.f28354e;
                                                                    List items = kotlin.collections.t.b0(new p022b9.i("zh-Hans", new com.ugreen.common.dbmigr.e(22), kotlin.jvm.internal.h.b(str, "zh-Hans")), new p022b9.i("en", new com.ugreen.common.dbmigr.e(23), kotlin.jvm.internal.h.b(str, "en")), new p022b9.i("ru", new com.ugreen.common.dbmigr.e(15), kotlin.jvm.internal.h.b(str, "ru")), new p022b9.i("ja", new com.ugreen.common.dbmigr.e(16), kotlin.jvm.internal.h.b(str, "ja")), new p022b9.i("es", new com.ugreen.common.dbmigr.e(17), kotlin.jvm.internal.h.b(str, "es")), new p022b9.i("tr", new com.ugreen.common.dbmigr.e(18), kotlin.jvm.internal.h.b(str, "tr")), new p022b9.i("th", new com.ugreen.common.dbmigr.e(19), kotlin.jvm.internal.h.b(str, "th")), new p022b9.i("vi", new com.ugreen.common.dbmigr.e(20), kotlin.jvm.internal.h.b(str, "vi")), new p022b9.i("in", new com.ugreen.common.dbmigr.e(21), kotlin.jvm.internal.h.b(str, "in")));
                                                                    kotlin.jvm.internal.h.g(items, "items");
                                                                    U0 u3 = kVar.f28625h;
                                                                    u3.getClass();
                                                                    u3.l(null, items);
                                                                    kVar.f28602e.k(personalCenterActivity.getString(R.string.language_settings));
                                                                    break;
                                                                case 4:
                                                                    int i111 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else if (Build.VERSION.SDK_INT <= 27) {
                                                                        String string = personalCenterActivity.getString(R.string.the_system_version_is_too_low_to_use);
                                                                        kotlin.jvm.internal.h.f(string, "getString(...)");
                                                                        personalCenterActivity.v(string);
                                                                    } else {
                                                                        Intent intentN = personalCenterActivity.n();
                                                                        intentN.putExtra("type", "");
                                                                        intentN.putExtra("name", "");
                                                                        intentN.putExtra("address", "");
                                                                        intentN.putExtra("classicState", 0);
                                                                        intentN.putExtra("productType", 0);
                                                                        intentN.putExtra("pageType", 1);
                                                                        personalCenterActivity.startActivity(intentN);
                                                                    }
                                                                    break;
                                                                case 5:
                                                                    int i112 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) InformationProtectionActivity.class));
                                                                    break;
                                                                default:
                                                                    int i113 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) AboutActivity.class));
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    C0215s c0215s8 = this.f28926i;
                                                    if (c0215s8 == null) {
                                                        kotlin.jvm.internal.h.n("binding");
                                                        throw null;
                                                    }
                                                    final int i16 = 6;
                                                    c0215s8.f2012d.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.W

                                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                        public final /* synthetic */ PersonalCenterActivity f28971b;

                                                        {
                                                            this.f28971b = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            int i17 = i16;
                                                            PersonalCenterActivity personalCenterActivity = this.f28971b;
                                                            switch (i17) {
                                                                case 0:
                                                                    int i18 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.finish();
                                                                    break;
                                                                case 1:
                                                                    int i19 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else {
                                                                        personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) PersonalInformationActivity.class));
                                                                    }
                                                                    break;
                                                                case 2:
                                                                    int i110 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else {
                                                                        personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) AccountSecurityActivity.class));
                                                                    }
                                                                    break;
                                                                case 3:
                                                                    int i111 = PersonalCenterActivity.f28925m;
                                                                    SelectorItemType type = SelectorItemType.Single;
                                                                    kotlin.jvm.internal.h.g(type, "type");
                                                                    com.ugreen.iot.ui.dialog.k kVar = new com.ugreen.iot.ui.dialog.k();
                                                                    Bundle bundle2 = new Bundle();
                                                                    bundle2.putString("type", type.name());
                                                                    kVar.setArguments(bundle2);
                                                                    kVar.f28624g = new r(personalCenterActivity, 2);
                                                                    String language = Locale.getDefault().getLanguage();
                                                                    String[] strArr = {"zh-Hans", "en", "ja", "es", "ru", "tr", "th", "vi", "in", "id"};
                                                                    if (!kotlin.collections.p.c0(personalCenterActivity.f28354e, strArr) && !kotlin.collections.p.c0(language, strArr) && !kotlin.collections.p.c0("zh-Hans", strArr)) {
                                                                        personalCenterActivity.f28354e = "en";
                                                                    }
                                                                    String str = (kotlin.jvm.internal.h.b(personalCenterActivity.f28354e, "zh") || kotlin.jvm.internal.h.b(personalCenterActivity.f28354e, "zh-Hans")) ? "zh-Hans" : personalCenterActivity.f28354e;
                                                                    List items = kotlin.collections.t.b0(new p022b9.i("zh-Hans", new com.ugreen.common.dbmigr.e(22), kotlin.jvm.internal.h.b(str, "zh-Hans")), new p022b9.i("en", new com.ugreen.common.dbmigr.e(23), kotlin.jvm.internal.h.b(str, "en")), new p022b9.i("ru", new com.ugreen.common.dbmigr.e(15), kotlin.jvm.internal.h.b(str, "ru")), new p022b9.i("ja", new com.ugreen.common.dbmigr.e(16), kotlin.jvm.internal.h.b(str, "ja")), new p022b9.i("es", new com.ugreen.common.dbmigr.e(17), kotlin.jvm.internal.h.b(str, "es")), new p022b9.i("tr", new com.ugreen.common.dbmigr.e(18), kotlin.jvm.internal.h.b(str, "tr")), new p022b9.i("th", new com.ugreen.common.dbmigr.e(19), kotlin.jvm.internal.h.b(str, "th")), new p022b9.i("vi", new com.ugreen.common.dbmigr.e(20), kotlin.jvm.internal.h.b(str, "vi")), new p022b9.i("in", new com.ugreen.common.dbmigr.e(21), kotlin.jvm.internal.h.b(str, "in")));
                                                                    kotlin.jvm.internal.h.g(items, "items");
                                                                    U0 u3 = kVar.f28625h;
                                                                    u3.getClass();
                                                                    u3.l(null, items);
                                                                    kVar.f28602e.k(personalCenterActivity.getString(R.string.language_settings));
                                                                    break;
                                                                case 4:
                                                                    int i112 = PersonalCenterActivity.f28925m;
                                                                    if (!personalCenterActivity.w()) {
                                                                        personalCenterActivity.x();
                                                                    } else if (Build.VERSION.SDK_INT <= 27) {
                                                                        String string = personalCenterActivity.getString(R.string.the_system_version_is_too_low_to_use);
                                                                        kotlin.jvm.internal.h.f(string, "getString(...)");
                                                                        personalCenterActivity.v(string);
                                                                    } else {
                                                                        Intent intentN = personalCenterActivity.n();
                                                                        intentN.putExtra("type", "");
                                                                        intentN.putExtra("name", "");
                                                                        intentN.putExtra("address", "");
                                                                        intentN.putExtra("classicState", 0);
                                                                        intentN.putExtra("productType", 0);
                                                                        intentN.putExtra("pageType", 1);
                                                                        personalCenterActivity.startActivity(intentN);
                                                                    }
                                                                    break;
                                                                case 5:
                                                                    int i113 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) InformationProtectionActivity.class));
                                                                    break;
                                                                default:
                                                                    int i114 = PersonalCenterActivity.f28925m;
                                                                    personalCenterActivity.startActivity(new Intent(personalCenterActivity, (Class<?>) AboutActivity.class));
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    return;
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
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public final void onResume() {
        super.onResume();
        MMKV mmkv = this.f28352b;
        String strJ = mmkv.j("pic", "");
        String strJ2 = mmkv.j("account", "");
        String strJ3 = mmkv.j("nickName", "");
        String strJ4 = mmkv.j(com.ugreen.common.g.f27622B, "");
        kotlin.jvm.internal.h.d(strJ4);
        if (kotlin.text.q.N0(strJ4)) {
            Locale locale = Locale.getDefault();
            locale.getCountry();
            String language = locale.getLanguage();
            C0215s c0215s = this.f28926i;
            if (c0215s == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            TextView textView = c0215s.j;
            kotlin.jvm.internal.h.d(language);
            textView.setText(com.ugreen.common.utils.g.e(this, language));
        } else {
            C0215s c0215s2 = this.f28926i;
            if (c0215s2 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0215s2.j.setText(com.ugreen.common.utils.g.e(this, strJ4.toString()));
        }
        kotlin.jvm.internal.h.d(strJ3);
        if (kotlin.text.q.N0(strJ3)) {
            C0215s c0215s3 = this.f28926i;
            if (c0215s3 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0215s3.k.setVisibility(8);
        }
        MMKV mmkvB = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
        String strJ5 = mmkvB.j("userId", "");
        String strJ6 = mmkvB.j("token", "");
        String strJ7 = mmkvB.j(ak.f23976a, "");
        if (kotlin.text.x.n0(strJ5, "", false) || kotlin.text.x.n0(strJ6, "", false) || kotlin.text.x.n0(strJ7, "", false)) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.i("isLoginApp", "isLoginApp false");
            C0215s c0215s4 = this.f28926i;
            if (c0215s4 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0215s4.f2018l.setText("");
        } else {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.i("isLoginApp", "isLoginApp true");
            C0215s c0215s5 = this.f28926i;
            if (c0215s5 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0215s5.f2018l.setText(strJ2);
        }
        C0215s c0215s6 = this.f28926i;
        if (c0215s6 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        c0215s6.k.setText(strJ3);
        com.bumptech.glide.i iVar = (com.bumptech.glide.i) com.bumptech.glide.b.b(this).h(this).i(strJ).b(com.bumptech.glide.request.f.t()).f(R.drawable.ic_avatar_default);
        C0215s c0215s7 = this.f28926i;
        if (c0215s7 != null) {
            iVar.x(c0215s7.c);
        } else {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
    }

    public final boolean w() {
        return (this.j.equals("") || this.k.equals("") || this.f28927l.equals("")) ? false : true;
    }

    public final void x() {
        String string = getString(R.string.tip);
        String string2 = getString(R.string.register_experience);
        String string3 = getString(R.string.login_now);
        com.ugreen.iot.ui.dialog.F f10 = new com.ugreen.iot.ui.dialog.F();
        Bundle bundle = new Bundle();
        bundle.putString("title", string);
        bundle.putString("tip", string2);
        bundle.putString(Constants.SENSITIVITY_ACCENT, string3);
        bundle.putString("hint", null);
        f10.setArguments(bundle);
        f10.j = new C1598s(f10, this, 1);
        f10.show(getSupportFragmentManager(), "TipTitleDialog");
    }
}
