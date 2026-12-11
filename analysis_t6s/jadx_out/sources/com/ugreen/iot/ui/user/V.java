package com.ugreen.iot.ui.user;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.ugreen.data.EnvData;
import com.ugreen.iot.ui.MainActivity;
import com.ugreen.iot.ui.WelcomeActivity;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class V {
    public static void a(Activity activity, boolean z10, boolean z11) {
        kotlin.jvm.internal.h.g(activity, "activity");
        Intent intent = activity.getIntent();
        kotlin.jvm.internal.h.f(intent, "getIntent(...)");
        U uC = c(intent);
        if (z10 && kotlin.jvm.internal.h.b(uC, b())) {
            activity.setResult(-1);
            activity.finish();
            return;
        }
        Intent intent2 = new Intent(activity, (Class<?>) MainActivity.class);
        intent2.putExtra("login_flow_open_mine", z11);
        intent2.addFlags(268468224);
        activity.startActivity(intent2);
        activity.finish();
    }

    public static U b() {
        LoginFlowNavigator$AccountType loginFlowNavigator$AccountType;
        EnvData envData = (EnvData) p087g9.c.f30625a.e().d().getValue();
        Lazy lazy = com.ugreen.common.session.c.f27675e;
        com.ugreen.common.session.c cVarM = p000a.a.M();
        if (cVarM.b()) {
            loginFlowNavigator$AccountType = cVarM.c() ? LoginFlowNavigator$AccountType.TOURIST : LoginFlowNavigator$AccountType.USER;
        } else {
            loginFlowNavigator$AccountType = LoginFlowNavigator$AccountType.NONE;
        }
        String countryId = envData != null ? envData.getCountryId() : null;
        String string = "";
        if (countryId == null) {
            countryId = "";
        }
        String string2 = kotlin.text.q.l1(countryId).toString();
        Locale ROOT = Locale.ROOT;
        kotlin.jvm.internal.h.f(ROOT, "ROOT");
        String upperCase = string2.toUpperCase(ROOT);
        kotlin.jvm.internal.h.f(upperCase, "toUpperCase(...)");
        String appUrl = envData != null ? envData.getAppUrl() : null;
        if (appUrl == null) {
            appUrl = "";
        }
        String strM1 = kotlin.text.q.m1(kotlin.text.q.l1(appUrl).toString(), '/');
        if (loginFlowNavigator$AccountType == LoginFlowNavigator$AccountType.USER) {
            String strA = cVarM.a();
            string = kotlin.text.q.l1(strA != null ? strA : "").toString();
        }
        return new U(upperCase, strM1, loginFlowNavigator$AccountType, string);
    }

    public static U c(Intent intent) {
        String stringExtra;
        Object objM708constructorimpl;
        if (intent.hasExtra("login_flow_entry_scope_account_type") && (stringExtra = intent.getStringExtra("login_flow_entry_scope_account_type")) != null) {
            try {
                objM708constructorimpl = Result.m708constructorimpl(LoginFlowNavigator$AccountType.valueOf(stringExtra));
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            if (Result.m714isFailureimpl(objM708constructorimpl)) {
                objM708constructorimpl = null;
            }
            LoginFlowNavigator$AccountType loginFlowNavigator$AccountType = (LoginFlowNavigator$AccountType) objM708constructorimpl;
            if (loginFlowNavigator$AccountType != null) {
                String stringExtra2 = intent.getStringExtra("login_flow_entry_scope_country_id");
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                String stringExtra3 = intent.getStringExtra("login_flow_entry_scope_app_url");
                if (stringExtra3 == null) {
                    stringExtra3 = "";
                }
                String stringExtra4 = intent.getStringExtra("login_flow_entry_scope_user_id");
                return new U(stringExtra2, stringExtra3, loginFlowNavigator$AccountType, stringExtra4 != null ? stringExtra4 : "");
            }
        }
        return null;
    }

    public static void d(Intent intent, U u3) {
        intent.putExtra("login_flow_entry_scope_country_id", u3.f28955a);
        intent.putExtra("login_flow_entry_scope_app_url", u3.f28956b);
        intent.putExtra("login_flow_entry_scope_account_type", u3.c.name());
        intent.putExtra("login_flow_entry_scope_user_id", u3.f28957d);
    }

    public static Intent e(Context context, boolean z10, boolean z11, int i3) {
        if ((i3 & 4) != 0) {
            z11 = false;
        }
        boolean z12 = (i3 & 8) == 0;
        boolean z13 = (i3 & 16) == 0;
        kotlin.jvm.internal.h.g(context, "context");
        Intent intent = new Intent(context, (Class<?>) WelcomeActivity.class);
        intent.putExtra("login_flow_can_return_to_entry", z10);
        intent.putExtra("login_flow_show_privacy_on_start", z11);
        intent.putExtra("login_flow_open_mine", z13);
        d(intent, b());
        if (z12) {
            intent.addFlags(268468224);
        }
        return intent;
    }
}
