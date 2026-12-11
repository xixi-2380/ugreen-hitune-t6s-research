package com.ugreen.iot.ui.user;

import F9.C0209l;
import android.content.Intent;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0924k0;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.EnvData;
import com.ugreen.data.HttpResult;
import com.ugreen.data.User;
import com.ugreen.data.UserInfo;
import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.C1613d0;
import com.ugreen.iot.viewModel.C1617f0;
import com.ugreen.uikit.dialog.C1713l;
import com.ugreen.uikit.widget.UStateInputView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class L implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LoginActivity f28899b;

    public /* synthetic */ L(LoginActivity loginActivity, int i3) {
        this.f28898a = i3;
        this.f28899b = loginActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        UserInfo userInfo;
        UserInfo userInfo2;
        UserInfo userInfo3;
        UserInfo userInfo4;
        UserInfo userInfo5;
        UserInfo userInfo6;
        UserInfo userInfo7;
        UserInfo userInfo8;
        U uB;
        int i3 = this.f28898a;
        int i10 = 1;
        kotlin.m mVar = kotlin.m.f33901a;
        LoginActivity loginActivity = this.f28899b;
        switch (i3) {
            case 0:
                com.ugreen.iot.utils.b bVar = com.ugreen.iot.utils.b.f29075a;
                HttpResult httpResult = (HttpResult) obj;
                int i11 = LoginActivity.f28905u;
                if (httpResult instanceof HttpResult.Success) {
                    HttpResult.Success success = (HttpResult.Success) httpResult;
                    if (((BaseResponse) success.getData()).getCode() == 100000) {
                        User user = (User) ((BaseResponse) success.getData()).getData();
                        if ((user != null ? user.getToken() : null) == null) {
                            loginActivity.u(((BaseResponse) success.getData()).getMsg());
                        } else {
                            User user2 = (User) ((BaseResponse) success.getData()).getData();
                            Lazy lazy = com.ugreen.common.session.c.f27675e;
                            com.ugreen.common.session.c cVarM = p000a.a.M();
                            C1617f0 c1617f0B = loginActivity.B();
                            MMKV mmkv = loginActivity.f28352b;
                            Object value = c1617f0B.f29215g.getValue();
                            kotlin.jvm.internal.h.d(value);
                            cVarM.d((EnvData) value, user2.getToken(), user2.getRefreshToken(), user2.getUserInfo());
                            User user3 = (User) ((BaseResponse) success.getData()).getData();
                            mmkv.m("token", user3 != null ? user3.getToken() : null);
                            User user4 = (User) ((BaseResponse) success.getData()).getData();
                            mmkv.m("userId", (user4 == null || (userInfo8 = user4.getUserInfo()) == null) ? null : userInfo8.getUserId());
                            User user5 = (User) ((BaseResponse) success.getData()).getData();
                            mmkv.m("account", (user5 == null || (userInfo7 = user5.getUserInfo()) == null) ? null : userInfo7.getAccount());
                            User user6 = (User) ((BaseResponse) success.getData()).getData();
                            mmkv.m("nickName", (user6 == null || (userInfo6 = user6.getUserInfo()) == null) ? null : userInfo6.getNickName());
                            User user7 = (User) ((BaseResponse) success.getData()).getData();
                            mmkv.m("realName", (user7 == null || (userInfo5 = user7.getUserInfo()) == null) ? null : userInfo5.getNickName());
                            User user8 = (User) ((BaseResponse) success.getData()).getData();
                            mmkv.m("countryCode", (user8 == null || (userInfo4 = user8.getUserInfo()) == null) ? null : userInfo4.getCountryCode());
                            User user9 = (User) ((BaseResponse) success.getData()).getData();
                            mmkv.m(TmpConstant.KEY_SIGN_VALUE, (user9 == null || (userInfo3 = user9.getUserInfo()) == null) ? null : userInfo3.getSign());
                            User user10 = (User) ((BaseResponse) success.getData()).getData();
                            mmkv.m("refreshToken", user10 != null ? user10.getRefreshToken() : null);
                            User user11 = (User) ((BaseResponse) success.getData()).getData();
                            mmkv.m("pic", (user11 == null || (userInfo2 = user11.getUserInfo()) == null) ? null : userInfo2.getPic());
                            Lazy lazy2 = T.f28953a;
                            C0209l c0209l = loginActivity.f28906i;
                            if (c0209l == null) {
                                kotlin.jvm.internal.h.n("binding");
                                throw null;
                            }
                            String strValueOf = String.valueOf(((UStateInputView) c0209l.f1950l).getText());
                            if (kotlin.text.q.N0(strValueOf)) {
                                User user12 = (User) ((BaseResponse) success.getData()).getData();
                                String account = (user12 == null || (userInfo = user12.getUserInfo()) == null) ? null : userInfo.getAccount();
                                strValueOf = account != null ? account : "";
                            }
                            T.b(strValueOf, kotlin.jvm.internal.h.b(loginActivity.c, "CN"));
                            UserInfo userInfo9 = user2.getUserInfo();
                            String userId = userInfo9 != null ? userInfo9.getUserId() : null;
                            UserInfo userInfo10 = user2.getUserInfo();
                            String nickName = userInfo10 != null ? userInfo10.getNickName() : null;
                            UserInfo userInfo11 = user2.getUserInfo();
                            String account2 = userInfo11 != null ? userInfo11.getAccount() : null;
                            UserInfo userInfo12 = user2.getUserInfo();
                            loginActivity.C("Login.loginSuccess.afterWriteUserInfo", androidx.compose.foundation.text.o.u(androidx.media3.common.d.o("responseUserId=", userId, ", responseNickName=", nickName, ", responseAccount="), account2, ", responseCountryCode=", userInfo12 != null ? userInfo12.getCountryCode() : null));
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("login_result", Boolean.TRUE);
                            bVar.d(loginActivity);
                            R5.a.q(loginActivity, "user_login", linkedHashMap);
                            loginActivity.s(loginActivity.c, loginActivity.f28353d, loginActivity.f28355f);
                            MMKV mmkvI = AbstractC1141j.i(loginActivity.B().f29237d.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q());
                            mmkvI.o(mmkvI.g(com.ugreen.common.g.f27643d), com.ugreen.common.g.f27644e);
                            mmkvI.o(mmkvI.g(com.ugreen.common.g.f27648i), com.ugreen.common.g.j);
                            mmkvI.o(mmkvI.g(com.ugreen.common.g.f27651n), com.ugreen.common.g.f27652o);
                            mmkvI.o(mmkvI.g(com.ugreen.common.g.f27656s), com.ugreen.common.g.f27657t);
                            kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(loginActivity), null, null, new LoginActivity$toHomeFromLogin$1(loginActivity, null), 3);
                        }
                    } else {
                        int code = ((BaseResponse) success.getData()).getCode();
                        if (code == 200022) {
                            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                            com.ugreen.uikit.dialog.P pA = com.ugreen.uikit.dialog.e0.a(loginActivity.getString(R.string.tip), 0, false, 0, 0, loginActivity.getString(R.string.error_code_200022_tip), 0, loginActivity.getString(R.string.reset_password), 0, loginActivity.getString(R.string.cancel), null, 4191674);
                            AbstractC0924k0 supportFragmentManager = loginActivity.getSupportFragmentManager();
                            kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
                            com.ugreen.uikit.dialog.P.H(pA, supportFragmentManager, null, null, new C1599t(i10, ref$BooleanRef, loginActivity), 14);
                        } else if (code == 200036) {
                            com.ugreen.uikit.dialog.P pA2 = com.ugreen.uikit.dialog.e0.a(loginActivity.getString(R.string.tip), 0, false, 0, 0, loginActivity.getString(R.string.account_cancellation_notice), 0, loginActivity.getString(R.string.agree_and_continue), 0, loginActivity.getString(R.string.cancel), null, 4183486);
                            AbstractC0924k0 supportFragmentManager2 = loginActivity.getSupportFragmentManager();
                            kotlin.jvm.internal.h.f(supportFragmentManager2, "getSupportFragmentManager(...)");
                            com.ugreen.uikit.dialog.P.H(pA2, supportFragmentManager2, null, null, new L(loginActivity, 11), 14);
                        } else if (!loginActivity.F(((BaseResponse) success.getData()).getCode())) {
                            if (com.ugreen.iot.utils.b.c(((BaseResponse) success.getData()).getCode()) != 0) {
                                String string = loginActivity.getString(com.ugreen.iot.utils.b.c(((BaseResponse) success.getData()).getCode()));
                                kotlin.jvm.internal.h.f(string, "getString(...)");
                                loginActivity.u(string);
                            } else {
                                loginActivity.u(((BaseResponse) success.getData()).getMsg());
                            }
                        }
                    }
                } else {
                    if (!(httpResult instanceof HttpResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("login_result", Boolean.FALSE);
                    bVar.d(loginActivity);
                    R5.a.q(loginActivity, "user_login", linkedHashMap2);
                    String string2 = loginActivity.getString(R.string.no_network);
                    kotlin.jvm.internal.h.f(string2, "getString(...)");
                    loginActivity.u(string2);
                }
                return mVar;
            case 1:
                CharSequence charSequence = (CharSequence) obj;
                int i12 = LoginActivity.f28905u;
                C1613d0 c1613d0A = loginActivity.A();
                String string3 = charSequence != null ? charSequence.toString() : null;
                c1613d0A.f29200b.d(string3 != null ? string3 : "", "key_code_text");
                C0209l c0209l2 = loginActivity.f28906i;
                if (c0209l2 != null) {
                    LoginActivity.x((UStateInputView) c0209l2.j);
                    return mVar;
                }
                kotlin.jvm.internal.h.n("binding");
                throw null;
            case 2:
                LinearLayout it = (LinearLayout) obj;
                int i13 = LoginActivity.f28905u;
                kotlin.jvm.internal.h.g(it, "it");
                ((com.ugreen.iot.ui.dialog.u) loginActivity.f28913r.getValue()).b();
                return mVar;
            case 3:
                TextView it2 = (TextView) obj;
                int i14 = LoginActivity.f28905u;
                kotlin.jvm.internal.h.g(it2, "it");
                androidx.activity.result.f fVar = loginActivity.f28912q;
                boolean zBooleanValue = ((Boolean) loginActivity.f28908m.getValue()).booleanValue();
                boolean zBooleanValue2 = ((Boolean) loginActivity.f28909n.getValue()).booleanValue();
                Intent intent = new Intent(loginActivity, (Class<?>) RegisterActivity.class);
                intent.putExtra("login_flow_can_return_to_entry", zBooleanValue);
                intent.putExtra("login_flow_open_mine", zBooleanValue2);
                Intent intent2 = loginActivity.getIntent();
                if (intent2 == null || (uB = V.c(intent2)) == null) {
                    uB = V.b();
                }
                V.d(intent, uB);
                fVar.a(intent);
                return mVar;
            case 4:
                TextView it3 = (TextView) obj;
                int i15 = LoginActivity.f28905u;
                kotlin.jvm.internal.h.g(it3, "it");
                loginActivity.startActivity(new Intent(loginActivity, (Class<?>) ForgotPasswordActivity.class));
                return mVar;
            case 5:
                CharSequence charSequence2 = (CharSequence) obj;
                int i16 = LoginActivity.f28905u;
                C1613d0 c1613d0A2 = loginActivity.A();
                String string4 = charSequence2 != null ? charSequence2.toString() : null;
                c1613d0A2.f29200b.d(string4 != null ? string4 : "", "key_account_text");
                Lazy lazy3 = T.f28953a;
                T.c(loginActivity.A().i(), kotlin.jvm.internal.h.b(loginActivity.c, "CN"));
                C0209l c0209l3 = loginActivity.f28906i;
                if (c0209l3 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                LoginActivity.x((UStateInputView) c0209l3.f1950l);
                loginActivity.z().c(loginActivity.A().i(), !kotlin.jvm.internal.h.b(loginActivity.c, "CN"));
                return mVar;
            case 6:
                CharSequence charSequence3 = (CharSequence) obj;
                int i17 = LoginActivity.f28905u;
                C1613d0 c1613d0A3 = loginActivity.A();
                String string5 = charSequence3 != null ? charSequence3.toString() : null;
                c1613d0A3.f29200b.d(string5 != null ? string5 : "", "key_password_text");
                C0209l c0209l4 = loginActivity.f28906i;
                if (c0209l4 != null) {
                    LoginActivity.x((UStateInputView) c0209l4.k);
                    return mVar;
                }
                kotlin.jvm.internal.h.n("binding");
                throw null;
            case 7:
                ArrayList arrayList = (ArrayList) obj;
                int i18 = LoginActivity.f28905u;
                if (arrayList != null) {
                    loginActivity.f28352b.m("countryList", new Gson().toJson(arrayList));
                }
                return mVar;
            case 8:
                int i19 = LoginActivity.f28905u;
                if (((Boolean) obj).booleanValue()) {
                    AbstractC0924k0 supportFragmentManager3 = loginActivity.getSupportFragmentManager();
                    kotlin.jvm.internal.h.f(supportFragmentManager3, "getSupportFragmentManager(...)");
                    com.ugreen.uikit.dialog.e0.d(supportFragmentManager3, R.string.logging_in);
                } else {
                    com.ugreen.uikit.dialog.f0 f0Var = com.ugreen.uikit.dialog.e0.f29737a;
                    if (f0Var != null) {
                        f0Var.dismissAllowingStateLoss();
                    }
                    com.ugreen.uikit.dialog.e0.f29737a = null;
                }
                return mVar;
            case 9:
                HttpResult httpResult2 = (HttpResult) obj;
                int i20 = LoginActivity.f28905u;
                if (httpResult2 instanceof HttpResult.Success) {
                    HttpResult.Success success2 = (HttpResult.Success) httpResult2;
                    if (((BaseResponse) success2.getData()).getCode() == 100000) {
                        String string6 = loginActivity.getString(R.string.successfully_sent_verification_code);
                        kotlin.jvm.internal.h.f(string6, "getString(...)");
                        loginActivity.runOnUiThread(new com.ugreen.iot.base.e(loginActivity, string6, 1));
                    } else if (!loginActivity.F(((BaseResponse) success2.getData()).getCode())) {
                        if (com.ugreen.iot.utils.b.c(((BaseResponse) success2.getData()).getCode()) != 0) {
                            String string7 = loginActivity.getString(com.ugreen.iot.utils.b.c(((BaseResponse) success2.getData()).getCode()));
                            kotlin.jvm.internal.h.f(string7, "getString(...)");
                            loginActivity.u(string7);
                        } else {
                            loginActivity.u(((BaseResponse) success2.getData()).getMsg());
                        }
                    }
                } else {
                    if (!(httpResult2 instanceof HttpResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String string8 = loginActivity.getString(R.string.no_network);
                    kotlin.jvm.internal.h.f(string8, "getString(...)");
                    loginActivity.u(string8);
                }
                return mVar;
            case 10:
                String suggestion = (String) obj;
                int i21 = LoginActivity.f28905u;
                kotlin.jvm.internal.h.g(suggestion, "suggestion");
                C0209l c0209l5 = loginActivity.f28906i;
                if (c0209l5 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                ((UStateInputView) c0209l5.f1950l).setText(suggestion);
                C0209l c0209l6 = loginActivity.f28906i;
                if (c0209l6 != null) {
                    ((UStateInputView) c0209l6.f1950l).getEditText().setSelection(suggestion.length());
                    return mVar;
                }
                kotlin.jvm.internal.h.n("binding");
                throw null;
            case 11:
                C1713l show = (C1713l) obj;
                int i22 = LoginActivity.f28905u;
                kotlin.jvm.internal.h.g(show, "$this$show");
                show.f29763a = new J(loginActivity, 5);
                return mVar;
            default:
                ImageButton it4 = (ImageButton) obj;
                int i23 = LoginActivity.f28905u;
                kotlin.jvm.internal.h.g(it4, "it");
                loginActivity.finish();
                return mVar;
        }
    }
}
