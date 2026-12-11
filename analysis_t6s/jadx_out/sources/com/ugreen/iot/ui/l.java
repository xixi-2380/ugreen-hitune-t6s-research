package com.ugreen.iot.ui;

import android.content.Intent;
import com.tencent.mmkv.MMKV;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.user.UserWebViewActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WelcomeActivity f28789b;

    public /* synthetic */ l(WelcomeActivity welcomeActivity, int i3) {
        this.f28788a = i3;
        this.f28789b = welcomeActivity;
    }

    @Override // p051dc.a
    public final Object invoke() {
        boolean booleanExtra;
        int i3 = this.f28788a;
        kotlin.m mVar = kotlin.m.f33901a;
        WelcomeActivity welcomeActivity = this.f28789b;
        switch (i3) {
            case 0:
                int i10 = WelcomeActivity.f28454o;
                Intent intent = welcomeActivity.getIntent();
                kotlin.jvm.internal.h.f(intent, "getIntent(...)");
                booleanExtra = intent.getBooleanExtra("login_flow_can_return_to_entry", false);
                break;
            case 1:
                int i11 = WelcomeActivity.f28454o;
                String countryCode = welcomeActivity.c;
                String string = welcomeActivity.getString(R.string.userAgreement);
                kotlin.jvm.internal.h.f(string, "getString(...)");
                kotlin.jvm.internal.h.g(countryCode, "countryCode");
                Intent intent2 = new Intent(welcomeActivity, (Class<?>) UserWebViewActivity.class);
                intent2.putExtra("type", 1);
                intent2.putExtra("countryId", countryCode);
                intent2.putExtra("title", string);
                welcomeActivity.startActivity(intent2);
                return mVar;
            case 2:
                int i12 = WelcomeActivity.f28454o;
                String countryCode2 = welcomeActivity.c;
                String string2 = welcomeActivity.getString(R.string.privacy_policy_str);
                kotlin.jvm.internal.h.f(string2, "getString(...)");
                kotlin.jvm.internal.h.g(countryCode2, "countryCode");
                Intent intent3 = new Intent(welcomeActivity, (Class<?>) UserWebViewActivity.class);
                intent3.putExtra("type", 2);
                intent3.putExtra("countryId", countryCode2);
                intent3.putExtra("title", string2);
                welcomeActivity.startActivity(intent3);
                return mVar;
            case 3:
                int i13 = WelcomeActivity.f28454o;
                String countryCode3 = welcomeActivity.c;
                String string3 = welcomeActivity.getString(R.string.personal_info_collection_str);
                kotlin.jvm.internal.h.f(string3, "getString(...)");
                kotlin.jvm.internal.h.g(countryCode3, "countryCode");
                Intent intent4 = new Intent(welcomeActivity, (Class<?>) UserWebViewActivity.class);
                intent4.putExtra("type", 3);
                intent4.putExtra("countryId", countryCode3);
                intent4.putExtra("title", string3);
                welcomeActivity.startActivity(intent4);
                return mVar;
            case 4:
                int i14 = WelcomeActivity.f28454o;
                String countryCode4 = welcomeActivity.c;
                String string4 = welcomeActivity.getString(R.string.userAgreement);
                kotlin.jvm.internal.h.f(string4, "getString(...)");
                kotlin.jvm.internal.h.g(countryCode4, "countryCode");
                Intent intent5 = new Intent(welcomeActivity, (Class<?>) UserWebViewActivity.class);
                intent5.putExtra("type", 1);
                intent5.putExtra("countryId", countryCode4);
                intent5.putExtra("title", string4);
                welcomeActivity.startActivity(intent5);
                return mVar;
            case 5:
                int i15 = WelcomeActivity.f28454o;
                String countryCode5 = welcomeActivity.c;
                String string5 = welcomeActivity.getString(R.string.privacy_policy_str);
                kotlin.jvm.internal.h.f(string5, "getString(...)");
                kotlin.jvm.internal.h.g(countryCode5, "countryCode");
                Intent intent6 = new Intent(welcomeActivity, (Class<?>) UserWebViewActivity.class);
                intent6.putExtra("type", 2);
                intent6.putExtra("countryId", countryCode5);
                intent6.putExtra("title", string5);
                welcomeActivity.startActivity(intent6);
                return mVar;
            case 6:
                welcomeActivity.f28457m = false;
                MMKV mmkv = welcomeActivity.f28352b;
                List list = com.ugreen.common.g.f27641a;
                mmkv.n("privacy_consent_granted", true);
                welcomeActivity.w();
                return mVar;
            case 7:
                welcomeActivity.f28457m = false;
                return mVar;
            case 8:
                welcomeActivity.f28457m = false;
                return mVar;
            case 9:
                welcomeActivity.f28457m = false;
                MMKV mmkv2 = welcomeActivity.f28352b;
                List list2 = com.ugreen.common.g.f27641a;
                mmkv2.n("isAgreed", true);
                mmkv2.n("privacy_consent_granted", true);
                return mVar;
            case 10:
                welcomeActivity.f28457m = false;
                welcomeActivity.finish();
                return mVar;
            case 11:
                int i16 = WelcomeActivity.f28454o;
                Intent intent7 = welcomeActivity.getIntent();
                kotlin.jvm.internal.h.f(intent7, "getIntent(...)");
                booleanExtra = intent7.getBooleanExtra("login_flow_open_mine", false);
                break;
            default:
                welcomeActivity.f28457m = false;
                welcomeActivity.finish();
                return mVar;
        }
        return Boolean.valueOf(booleanExtra);
    }
}
