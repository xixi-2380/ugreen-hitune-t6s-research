package com.ugreen.iot.ui.user;

import F9.C0218v;
import android.os.CountDownTimer;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.android.exoplayer2.AbstractC1141j;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.EnvData;
import com.ugreen.data.HttpResult;
import com.ugreen.data.User;
import com.ugreen.data.UserInfo;
import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.C1617f0;
import com.ugreen.iot.viewModel.s0;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RegisterActivity f29005b;

    public /* synthetic */ g0(RegisterActivity registerActivity, int i3) {
        this.f29004a = i3;
        this.f29005b = registerActivity;
    }

    /* JADX WARN: Code duplicated, block: B:159:0x046d  */
    /* JADX WARN: Code duplicated, block: B:161:0x047d  */
    /* JADX WARN: Code duplicated, block: B:163:0x048d  */
    /* JADX WARN: Code duplicated, block: B:164:0x04a6  */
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
        int i3 = this.f29004a;
        kotlin.m mVar = kotlin.m.f33901a;
        RegisterActivity registerActivity = this.f29005b;
        switch (i3) {
            case 0:
                com.ugreen.iot.utils.b bVar = com.ugreen.iot.utils.b.f29075a;
                HttpResult httpResult = (HttpResult) obj;
                int i10 = RegisterActivity.f28943v;
                if (httpResult instanceof HttpResult.Success) {
                    HttpResult.Success success = (HttpResult.Success) httpResult;
                    if (((BaseResponse) success.getData()).getCode() == 100000) {
                        User user = (User) ((BaseResponse) success.getData()).getData();
                        if ((user != null ? user.getToken() : null) != null) {
                            User user2 = (User) ((BaseResponse) success.getData()).getData();
                            Lazy lazy = com.ugreen.common.session.c.f27675e;
                            com.ugreen.common.session.c cVarM = p000a.a.M();
                            C1617f0 c1617f0K = registerActivity.K();
                            MMKV mmkv = registerActivity.f28352b;
                            Object value = c1617f0K.f29215g.getValue();
                            kotlin.jvm.internal.h.d(value);
                            cVarM.d((EnvData) value, user2.getToken(), user2.getRefreshToken(), user2.getUserInfo());
                            User user3 = (User) ((BaseResponse) success.getData()).getData();
                            mmkv.m("token", user3 != null ? user3.getToken() : null);
                            User user4 = (User) ((BaseResponse) success.getData()).getData();
                            mmkv.m("refreshToken", user4 != null ? user4.getRefreshToken() : null);
                            User user5 = (User) ((BaseResponse) success.getData()).getData();
                            mmkv.m("userId", (user5 == null || (userInfo8 = user5.getUserInfo()) == null) ? null : userInfo8.getUserId());
                            User user6 = (User) ((BaseResponse) success.getData()).getData();
                            mmkv.m("account", (user6 == null || (userInfo7 = user6.getUserInfo()) == null) ? null : userInfo7.getAccount());
                            User user7 = (User) ((BaseResponse) success.getData()).getData();
                            mmkv.m("nickName", (user7 == null || (userInfo6 = user7.getUserInfo()) == null) ? null : userInfo6.getNickName());
                            User user8 = (User) ((BaseResponse) success.getData()).getData();
                            mmkv.m("realName", (user8 == null || (userInfo5 = user8.getUserInfo()) == null) ? null : userInfo5.getNickName());
                            User user9 = (User) ((BaseResponse) success.getData()).getData();
                            mmkv.m("countryCode", (user9 == null || (userInfo4 = user9.getUserInfo()) == null) ? null : userInfo4.getCountryCode());
                            User user10 = (User) ((BaseResponse) success.getData()).getData();
                            mmkv.m(TmpConstant.KEY_SIGN_VALUE, (user10 == null || (userInfo3 = user10.getUserInfo()) == null) ? null : userInfo3.getSign());
                            User user11 = (User) ((BaseResponse) success.getData()).getData();
                            mmkv.m("pic", (user11 == null || (userInfo2 = user11.getUserInfo()) == null) ? null : userInfo2.getPic());
                            Lazy lazy2 = T.f28953a;
                            String strValueOf = String.valueOf(((C0218v) registerActivity.B()).f2033g.getText());
                            if (kotlin.text.q.N0(strValueOf)) {
                                User user12 = (User) ((BaseResponse) success.getData()).getData();
                                String account = (user12 == null || (userInfo = user12.getUserInfo()) == null) ? null : userInfo.getAccount();
                                strValueOf = account != null ? account : "";
                            }
                            T.b(strValueOf, kotlin.jvm.internal.h.b(registerActivity.c, "CN"));
                            UserInfo userInfo9 = user2.getUserInfo();
                            String userId = userInfo9 != null ? userInfo9.getUserId() : null;
                            UserInfo userInfo10 = user2.getUserInfo();
                            String nickName = userInfo10 != null ? userInfo10.getNickName() : null;
                            UserInfo userInfo11 = user2.getUserInfo();
                            String account2 = userInfo11 != null ? userInfo11.getAccount() : null;
                            UserInfo userInfo12 = user2.getUserInfo();
                            registerActivity.L("Register.registerSuccess.afterWriteUserInfo", androidx.compose.foundation.text.o.u(androidx.media3.common.d.o("responseUserId=", userId, ", responseNickName=", nickName, ", responseAccount="), account2, ", responseCountryCode=", userInfo12 != null ? userInfo12.getCountryCode() : null));
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("register_result", Boolean.TRUE);
                            bVar.d(registerActivity);
                            R5.a.q(registerActivity, "user_register", linkedHashMap);
                            registerActivity.s(registerActivity.c, registerActivity.f28353d, registerActivity.f28355f);
                            kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(registerActivity), null, null, new RegisterActivity$toHomeFromRegister$1(registerActivity, null), 3);
                        } else if (!registerActivity.N(((BaseResponse) success.getData()).getCode())) {
                            if (com.ugreen.iot.utils.b.c(((BaseResponse) success.getData()).getCode()) != 0) {
                                String string = registerActivity.getString(com.ugreen.iot.utils.b.c(((BaseResponse) success.getData()).getCode()));
                                kotlin.jvm.internal.h.f(string, "getString(...)");
                                registerActivity.u(string);
                            } else {
                                registerActivity.u(((BaseResponse) success.getData()).getMsg());
                            }
                        }
                    } else if (!registerActivity.N(((BaseResponse) success.getData()).getCode())) {
                        if (com.ugreen.iot.utils.b.c(((BaseResponse) success.getData()).getCode()) != 0) {
                            String string2 = registerActivity.getString(com.ugreen.iot.utils.b.c(((BaseResponse) success.getData()).getCode()));
                            kotlin.jvm.internal.h.f(string2, "getString(...)");
                            registerActivity.u(string2);
                        } else {
                            registerActivity.u(((BaseResponse) success.getData()).getMsg());
                        }
                    }
                } else {
                    if (!(httpResult instanceof HttpResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("register_result", Boolean.FALSE);
                    bVar.d(registerActivity);
                    R5.a.q(registerActivity, "user_register", linkedHashMap2);
                    String string3 = registerActivity.getString(R.string.no_network);
                    kotlin.jvm.internal.h.f(string3, "getString(...)");
                    registerActivity.u(string3);
                }
                return mVar;
            case 1:
                CharSequence charSequence = (CharSequence) obj;
                int i11 = RegisterActivity.f28943v;
                s0 s0VarJ = registerActivity.J();
                String string4 = charSequence != null ? charSequence.toString() : null;
                s0VarJ.f29266b.d(string4 != null ? string4 : "", "key_account_text");
                Lazy lazy3 = T.f28953a;
                T.c(registerActivity.J().i(), kotlin.jvm.internal.h.b(registerActivity.c, "CN"));
                RegisterActivity.H(((C0218v) registerActivity.B()).f2033g);
                ((C1603x) registerActivity.f28950t.getValue()).c(registerActivity.J().i(), !kotlin.jvm.internal.h.b(registerActivity.c, "CN"));
                return mVar;
            case 2:
                CharSequence charSequence2 = (CharSequence) obj;
                int i12 = RegisterActivity.f28943v;
                s0 s0VarJ2 = registerActivity.J();
                String string5 = charSequence2 != null ? charSequence2.toString() : null;
                s0VarJ2.f29266b.d(string5 != null ? string5 : "", "key_password_text");
                RegisterActivity.H(((C0218v) registerActivity.B()).f2035i);
                return mVar;
            case 3:
                CharSequence charSequence3 = (CharSequence) obj;
                int i13 = RegisterActivity.f28943v;
                s0 s0VarJ3 = registerActivity.J();
                String string6 = charSequence3 != null ? charSequence3.toString() : null;
                s0VarJ3.f29266b.d(string6 != null ? string6 : "", "key_code_text");
                RegisterActivity.H(((C0218v) registerActivity.B()).f2034h);
                return mVar;
            case 4:
                String suggestion = (String) obj;
                int i14 = RegisterActivity.f28943v;
                kotlin.jvm.internal.h.g(suggestion, "suggestion");
                ((C0218v) registerActivity.B()).f2033g.setText(suggestion);
                ((C0218v) registerActivity.B()).f2033g.getEditText().setSelection(suggestion.length());
                return mVar;
            case 5:
                HttpResult httpResult2 = (HttpResult) obj;
                int i15 = RegisterActivity.f28943v;
                if (httpResult2 instanceof HttpResult.Success) {
                    HttpResult.Success success2 = (HttpResult.Success) httpResult2;
                    if (((BaseResponse) success2.getData()).getCode() == 100000) {
                        String string7 = registerActivity.getString(R.string.register_success);
                        kotlin.jvm.internal.h.f(string7, "getString(...)");
                        registerActivity.runOnUiThread(new com.ugreen.iot.base.e(registerActivity, string7, 1));
                        com.ugreen.iot.base.f.i();
                        registerActivity.K().s(0, registerActivity.c, AbstractC1141j.m(((C0218v) registerActivity.B()).f2033g), AbstractC1141j.m(((C0218v) registerActivity.B()).f2035i), "", 0);
                    } else if (!registerActivity.N(((BaseResponse) success2.getData()).getCode())) {
                        if (com.ugreen.iot.utils.b.c(((BaseResponse) success2.getData()).getCode()) != 0) {
                            String string8 = registerActivity.getString(com.ugreen.iot.utils.b.c(((BaseResponse) success2.getData()).getCode()));
                            kotlin.jvm.internal.h.f(string8, "getString(...)");
                            registerActivity.u(string8);
                        } else {
                            registerActivity.u(((BaseResponse) success2.getData()).getMsg());
                        }
                    }
                } else {
                    if (!(httpResult2 instanceof HttpResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String string9 = registerActivity.getString(R.string.no_network);
                    kotlin.jvm.internal.h.f(string9, "getString(...)");
                    registerActivity.u(string9);
                }
                return mVar;
            default:
                HttpResult httpResult3 = (HttpResult) obj;
                int i16 = RegisterActivity.f28943v;
                if (httpResult3 instanceof HttpResult.Success) {
                    HttpResult.Success success3 = (HttpResult.Success) httpResult3;
                    if (((BaseResponse) success3.getData()).getCode() == 100000) {
                        registerActivity.J().f29266b.d(Long.valueOf(System.currentTimeMillis()), "key_code_sent_at_ms");
                        long j = registerActivity.J().c;
                        CountDownTimer countDownTimer = registerActivity.f28949s;
                        if (countDownTimer != null) {
                            countDownTimer.cancel();
                        }
                        registerActivity.f28949s = new CountDownTimerC1592l(j, registerActivity, 4).start();
                        String string10 = registerActivity.getString(R.string.successfully_sent_verification_code);
                        kotlin.jvm.internal.h.f(string10, "getString(...)");
                        registerActivity.runOnUiThread(new com.ugreen.iot.base.e(registerActivity, string10, 1));
                    } else if (!registerActivity.N(((BaseResponse) success3.getData()).getCode())) {
                        if (com.ugreen.iot.utils.b.c(((BaseResponse) success3.getData()).getCode()) != 0) {
                            String string11 = registerActivity.getString(com.ugreen.iot.utils.b.c(((BaseResponse) success3.getData()).getCode()));
                            kotlin.jvm.internal.h.f(string11, "getString(...)");
                            registerActivity.u(string11);
                        } else {
                            registerActivity.u(((BaseResponse) success3.getData()).getMsg());
                        }
                    }
                } else {
                    if (!(httpResult3 instanceof HttpResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String string12 = registerActivity.getString(R.string.no_network);
                    kotlin.jvm.internal.h.f(string12, "getString(...)");
                    registerActivity.u(string12);
                }
                return mVar;
        }
    }
}
