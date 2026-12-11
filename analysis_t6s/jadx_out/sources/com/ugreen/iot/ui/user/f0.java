package com.ugreen.iot.ui.user;

import F9.C0218v;
import android.content.Intent;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f0 implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RegisterActivity f29001b;

    public /* synthetic */ f0(RegisterActivity registerActivity, int i3) {
        this.f29000a = i3;
        this.f29001b = registerActivity;
    }

    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f29000a;
        int i10 = 1;
        kotlin.m mVar = kotlin.m.f33901a;
        RegisterActivity registerActivity = this.f29001b;
        switch (i3) {
            case 0:
                int i11 = RegisterActivity.f28943v;
                return new com.ugreen.iot.ui.dialog.u(registerActivity, new f0(registerActivity, i10));
            case 1:
                int i12 = RegisterActivity.f28943v;
                registerActivity.J().f29266b.d("", "key_account_text");
                registerActivity.J().f29266b.d("", "key_code_text");
                registerActivity.J().f29266b.d("", "key_password_text");
                ((C0218v) registerActivity.B()).f2033g.setText(null);
                ((C0218v) registerActivity.B()).f2034h.setText(null);
                ((C0218v) registerActivity.B()).f2035i.setText(null);
                registerActivity.L("Register.envDialog.onEnvSet.afterEnvWrite", "");
                registerActivity.onResume();
                return mVar;
            case 2:
                int i13 = RegisterActivity.f28943v;
                Intent intent = registerActivity.getIntent();
                kotlin.jvm.internal.h.f(intent, "getIntent(...)");
                return Boolean.valueOf(intent.getBooleanExtra("login_flow_can_return_to_entry", false));
            case 3:
                int i14 = RegisterActivity.f28943v;
                Intent intent2 = registerActivity.getIntent();
                kotlin.jvm.internal.h.f(intent2, "getIntent(...)");
                return Boolean.valueOf(intent2.getBooleanExtra("login_flow_open_mine", false));
            case 4:
                int i15 = RegisterActivity.f28943v;
                return new C1603x(((C0218v) registerActivity.B()).f2033g, ((C0218v) registerActivity.B()).f2030d, ((C0218v) registerActivity.B()).f2029b, new g0(registerActivity, 4));
            case 5:
                int i16 = RegisterActivity.f28943v;
                String countryCode = registerActivity.c;
                String string = registerActivity.getString(R.string.userAgreement);
                kotlin.jvm.internal.h.f(string, "getString(...)");
                kotlin.jvm.internal.h.g(countryCode, "countryCode");
                Intent intent3 = new Intent(registerActivity, (Class<?>) UserWebViewActivity.class);
                intent3.putExtra("type", 1);
                intent3.putExtra("countryId", countryCode);
                intent3.putExtra("title", string);
                registerActivity.startActivity(intent3);
                return mVar;
            case 6:
                int i17 = RegisterActivity.f28943v;
                String countryCode2 = registerActivity.c;
                String string2 = registerActivity.getString(R.string.privacy_policy_str);
                kotlin.jvm.internal.h.f(string2, "getString(...)");
                kotlin.jvm.internal.h.g(countryCode2, "countryCode");
                Intent intent4 = new Intent(registerActivity, (Class<?>) UserWebViewActivity.class);
                intent4.putExtra("type", 2);
                intent4.putExtra("countryId", countryCode2);
                intent4.putExtra("title", string2);
                registerActivity.startActivity(intent4);
                return mVar;
            default:
                int i18 = RegisterActivity.f28943v;
                String countryCode3 = registerActivity.c;
                String string3 = registerActivity.getString(R.string.personal_info_collection_str);
                kotlin.jvm.internal.h.f(string3, "getString(...)");
                kotlin.jvm.internal.h.g(countryCode3, "countryCode");
                Intent intent5 = new Intent(registerActivity, (Class<?>) UserWebViewActivity.class);
                intent5.putExtra("type", 3);
                intent5.putExtra("countryId", countryCode3);
                intent5.putExtra("title", string3);
                registerActivity.startActivity(intent5);
                return mVar;
        }
    }
}
