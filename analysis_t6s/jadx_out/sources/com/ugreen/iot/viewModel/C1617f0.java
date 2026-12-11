package com.ugreen.iot.viewModel;

import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.DeviceBean;
import com.ugreen.data.HttpResult;
import com.ugreen.data.MergeExpiryQueryResult;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.Regex;
import kotlinx.coroutines.flow.T0;

/* JADX INFO: renamed from: com.ugreen.iot.viewModel.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1617f0 extends C1620h {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29206A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29207B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29208C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29209D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29210E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29211F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public String f29212G;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.ugreen.iot.repository.r f29213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.ugreen.care.domain.repo.e f29214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final T0 f29215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29216h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29217i;
    public final androidx.p011lifecycle.N j;
    public final androidx.p011lifecycle.N k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29218l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29219m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29220n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29221o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29222p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29223q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29224r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29225s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29226t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29227u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29228v;
    public final androidx.p011lifecycle.N w;
    public final androidx.p011lifecycle.N x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29229y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final androidx.p011lifecycle.N f29230z;

    public C1617f0(com.ugreen.iot.repository.r rVar, com.ugreen.care.domain.repo.e eVar) {
        this.f29213e = rVar;
        this.f29214f = eVar;
        this.f29215g = eVar.d();
        androidx.p011lifecycle.N n6 = new androidx.p011lifecycle.N();
        this.f29216h = n6;
        this.f29217i = n6;
        androidx.p011lifecycle.N n8 = new androidx.p011lifecycle.N();
        this.j = n8;
        this.k = n8;
        androidx.p011lifecycle.N n10 = new androidx.p011lifecycle.N();
        this.f29218l = n10;
        this.f29219m = n10;
        androidx.p011lifecycle.N n11 = new androidx.p011lifecycle.N();
        this.f29220n = n11;
        this.f29221o = n11;
        androidx.p011lifecycle.N n12 = new androidx.p011lifecycle.N();
        this.f29222p = n12;
        this.f29223q = n12;
        androidx.p011lifecycle.N n13 = new androidx.p011lifecycle.N();
        this.f29224r = n13;
        this.f29225s = n13;
        androidx.p011lifecycle.N n14 = new androidx.p011lifecycle.N();
        this.f29226t = n14;
        this.f29227u = n14;
        androidx.p011lifecycle.N n15 = new androidx.p011lifecycle.N();
        this.f29228v = n15;
        this.w = n15;
        androidx.p011lifecycle.N n16 = new androidx.p011lifecycle.N();
        this.x = n16;
        this.f29229y = n16;
        androidx.p011lifecycle.N n17 = new androidx.p011lifecycle.N();
        this.f29230z = n17;
        this.f29206A = n17;
        androidx.p011lifecycle.N n18 = new androidx.p011lifecycle.N();
        this.f29207B = n18;
        this.f29208C = n18;
        androidx.p011lifecycle.N n19 = new androidx.p011lifecycle.N();
        this.f29209D = n19;
        this.f29210E = n19;
        this.f29211F = new androidx.p011lifecycle.N();
        this.f29212G = "";
    }

    public final void A() {
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new LoginViewModel$revokeConsentSendCode$1(this, null), 3);
    }

    public final void B() {
        MMKV mmkvI = AbstractC1141j.i(this.f29237d.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q());
        mmkvI.o(mmkvI.g(com.ugreen.common.g.f27643d), com.ugreen.common.g.f27644e);
        mmkvI.o(mmkvI.g(com.ugreen.common.g.f27648i), com.ugreen.common.g.j);
        mmkvI.o(mmkvI.g(com.ugreen.common.g.f27651n), com.ugreen.common.g.f27652o);
        mmkvI.o(mmkvI.g(com.ugreen.common.g.f27656s), com.ugreen.common.g.f27657t);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C(String str, ContinuationImpl continuationImpl) throws Throwable {
        LoginViewModel$upAudioFile$1 loginViewModel$upAudioFile$1;
        if (continuationImpl instanceof LoginViewModel$upAudioFile$1) {
            loginViewModel$upAudioFile$1 = (LoginViewModel$upAudioFile$1) continuationImpl;
            int i3 = loginViewModel$upAudioFile$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                loginViewModel$upAudioFile$1.label = i3 - Integer.MIN_VALUE;
            } else {
                loginViewModel$upAudioFile$1 = new LoginViewModel$upAudioFile$1(this, continuationImpl);
            }
        } else {
            loginViewModel$upAudioFile$1 = new LoginViewModel$upAudioFile$1(this, continuationImpl);
        }
        Object objN = loginViewModel$upAudioFile$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = loginViewModel$upAudioFile$1.label;
        if (i10 == 0) {
            kotlin.f.b(objN);
            Zc.d dVar = kotlinx.coroutines.L.f35055b;
            LoginViewModel$upAudioFile$result$1 loginViewModel$upAudioFile$result$1 = new LoginViewModel$upAudioFile$result$1(this, str, null);
            loginViewModel$upAudioFile$1.label = 1;
            objN = kotlinx.coroutines.D.N(dVar, loginViewModel$upAudioFile$result$1, loginViewModel$upAudioFile$1);
            if (objN == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objN);
        }
        Object value = ((Result) objN).getValue();
        this.x.h(Result.m707boximpl(value));
        this.f29230z.h(Boolean.valueOf(Result.m715isSuccessimpl(value)));
        return kotlin.m.f33901a;
    }

    public final void D(String countryCode, String str) {
        kotlin.jvm.internal.h.g(countryCode, "countryCode");
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new LoginViewModel$updatePwdSendMobileEMailCode$1(this, countryCode, null), 3);
    }

    public final void E(String nickName, String str) {
        kotlin.jvm.internal.h.g(nickName, "nickName");
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new LoginViewModel$updateUserInfo$1(nickName, this, str, null), 3);
    }

    public final void F(int i3, String userId, String str) {
        kotlin.jvm.internal.h.g(userId, "userId");
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new LoginViewModel$versionCheckUpgrade$1(this, userId, i3, str, null), 3);
    }

    public final void l(String str) {
        String str2;
        MMKV mmkv = this.f29237d;
        String strI = mmkv.i(ak.f23976a);
        w2.c cVar = com.ugreen.common.h.f27662b;
        String strJ = AbstractC1141j.i(strI, "-info", cVar.q()).j(com.ugreen.common.g.f27661z, "");
        Type type = new C1615e0().getType();
        kotlin.jvm.internal.h.f(type, "getType(...)");
        ArrayList<DeviceBean> arrayList = (ArrayList) new Gson().fromJson(strJ, type);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        String strI2 = mmkv.i("userId");
        if (strI2 == null || strI2.length() == 0) {
            strI2 = "";
        }
        for (DeviceBean deviceBean : arrayList) {
            String typeName = deviceBean.getTypeName();
            if (typeName == null) {
                typeName = "";
            }
            if (com.ugreen.common.a.f27546g.contains(typeName)) {
                str2 = "Speaker";
            } else {
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.w("ReactNativeBundleMapper", "无法匹配到设备，默认使用 耳机 bundle");
                str2 = "Headphones";
            }
            int i3 = 4;
            String strReplace = new Regex("[/:*?\"<>|\\\\]").replace(str2, new B(i3));
            String strReplace2 = new Regex("[/:*?\"<>|\\\\]").replace(strI2, new B(i3));
            String mac = deviceBean.getMac();
            if (mac == null) {
                mac = "";
            }
            MMKV mmkvB = com.ugreen.common.h.b(cVar.q(), strReplace + ":" + strReplace2 + ":" + new Regex("[/:*?\"<>|\\\\]").replace(mac, new B(i3)));
            mmkvB.clearAll();
            mmkvB.b();
        }
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new LoginViewModel$destoryUser$1(this, str, null), 3);
    }

    public final void m() {
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new LoginViewModel$destoryUserSendCode$1(this, null), 3);
    }

    public final void n(String countryCode, String accountNum, String verifyCode, String password) {
        kotlin.jvm.internal.h.g(countryCode, "countryCode");
        kotlin.jvm.internal.h.g(accountNum, "accountNum");
        kotlin.jvm.internal.h.g(verifyCode, "verifyCode");
        kotlin.jvm.internal.h.g(password, "password");
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new LoginViewModel$findPasswordMobileEmail$1(this, countryCode, accountNum, verifyCode, password, null), 3);
    }

    public final void o(String countryCode, String accountNum) {
        kotlin.jvm.internal.h.g(countryCode, "countryCode");
        kotlin.jvm.internal.h.g(accountNum, "accountNum");
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new LoginViewModel$findPwdSendMobileEmailCode$1(this, countryCode, accountNum, null), 3);
    }

    public final void p() {
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new LoginViewModel$getCountryList$1(this, null), 3);
    }

    public final void q() {
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new LoginViewModel$getUploadUrl$1(this, null), 3);
    }

    public final void r() {
        i(kotlin.reflect.full.a.H(new LoginViewModel$initData$1(this, null)));
    }

    public final void s(int i3, String countryCode, String username, String passwordCode, String verificationCode, int i10) {
        kotlin.jvm.internal.h.g(countryCode, "countryCode");
        kotlin.jvm.internal.h.g(username, "username");
        kotlin.jvm.internal.h.g(passwordCode, "passwordCode");
        kotlin.jvm.internal.h.g(verificationCode, "verificationCode");
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new LoginViewModel$loginByMobileOrEmail$1(this, countryCode, i3, username, passwordCode, i10, verificationCode, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(String str, String str2, ContinuationImpl continuationImpl) throws Throwable {
        LoginViewModel$loginSendMobileEmailCode$1 loginViewModel$loginSendMobileEmailCode$1;
        if (continuationImpl instanceof LoginViewModel$loginSendMobileEmailCode$1) {
            loginViewModel$loginSendMobileEmailCode$1 = (LoginViewModel$loginSendMobileEmailCode$1) continuationImpl;
            int i3 = loginViewModel$loginSendMobileEmailCode$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                loginViewModel$loginSendMobileEmailCode$1.label = i3 - Integer.MIN_VALUE;
            } else {
                loginViewModel$loginSendMobileEmailCode$1 = new LoginViewModel$loginSendMobileEmailCode$1(this, continuationImpl);
            }
        } else {
            loginViewModel$loginSendMobileEmailCode$1 = new LoginViewModel$loginSendMobileEmailCode$1(this, continuationImpl);
        }
        Object objN = loginViewModel$loginSendMobileEmailCode$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = loginViewModel$loginSendMobileEmailCode$1.label;
        if (i10 == 0) {
            kotlin.f.b(objN);
            Zc.d dVar = kotlinx.coroutines.L.f35055b;
            LoginViewModel$loginSendMobileEmailCode$result$1 loginViewModel$loginSendMobileEmailCode$result$1 = new LoginViewModel$loginSendMobileEmailCode$result$1(str, str2, this, null);
            loginViewModel$loginSendMobileEmailCode$1.label = 1;
            objN = kotlinx.coroutines.D.N(dVar, loginViewModel$loginSendMobileEmailCode$result$1, loginViewModel$loginSendMobileEmailCode$1);
            if (objN == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objN);
        }
        HttpResult httpResult = (HttpResult) objN;
        this.f29222p.h(httpResult);
        return httpResult;
    }

    public final void u() {
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new LoginViewModel$logout$1(this, null), 3);
    }

    public final void v(String countryCode, String verifyCode, String password) {
        kotlin.jvm.internal.h.g(countryCode, "countryCode");
        kotlin.jvm.internal.h.g(verifyCode, "verifyCode");
        kotlin.jvm.internal.h.g(password, "password");
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new LoginViewModel$mobileEMailUpdatePassword$1(this, countryCode, verifyCode, password, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(boolean z10, ContinuationImpl continuationImpl) throws Throwable {
        LoginViewModel$queryMergeExpiry$1 loginViewModel$queryMergeExpiry$1;
        if (continuationImpl instanceof LoginViewModel$queryMergeExpiry$1) {
            loginViewModel$queryMergeExpiry$1 = (LoginViewModel$queryMergeExpiry$1) continuationImpl;
            int i3 = loginViewModel$queryMergeExpiry$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                loginViewModel$queryMergeExpiry$1.label = i3 - Integer.MIN_VALUE;
            } else {
                loginViewModel$queryMergeExpiry$1 = new LoginViewModel$queryMergeExpiry$1(this, continuationImpl);
            }
        } else {
            loginViewModel$queryMergeExpiry$1 = new LoginViewModel$queryMergeExpiry$1(this, continuationImpl);
        }
        Object objN = loginViewModel$queryMergeExpiry$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = loginViewModel$queryMergeExpiry$1.label;
        androidx.p011lifecycle.N n6 = this.j;
        if (i10 == 0) {
            kotlin.f.b(objN);
            if (z10) {
                n6.h(Boolean.TRUE);
            }
            Zc.d dVar = kotlinx.coroutines.L.f35055b;
            LoginViewModel$queryMergeExpiry$result$1 loginViewModel$queryMergeExpiry$result$1 = new LoginViewModel$queryMergeExpiry$result$1(this, null);
            loginViewModel$queryMergeExpiry$1.Z$0 = z10;
            loginViewModel$queryMergeExpiry$1.label = 1;
            objN = kotlinx.coroutines.D.N(dVar, loginViewModel$queryMergeExpiry$result$1, loginViewModel$queryMergeExpiry$1);
            if (objN == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = loginViewModel$queryMergeExpiry$1.Z$0;
            kotlin.f.b(objN);
        }
        HttpResult httpResult = (HttpResult) objN;
        if (z10) {
            n6.h(Boolean.FALSE);
        }
        if (httpResult instanceof HttpResult.Success) {
            HttpResult.Success success = (HttpResult.Success) httpResult;
            if (((BaseResponse) success.getData()).getCode() == 100000) {
                return (MergeExpiryQueryResult) ((BaseResponse) success.getData()).getData();
            }
        } else if (!(httpResult instanceof HttpResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        return null;
    }

    public final void x(String countryCode, String accountNum, String verifyCode, String password) {
        kotlin.jvm.internal.h.g(countryCode, "countryCode");
        kotlin.jvm.internal.h.g(accountNum, "accountNum");
        kotlin.jvm.internal.h.g(verifyCode, "verifyCode");
        kotlin.jvm.internal.h.g(password, "password");
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new LoginViewModel$registerMobileEmail$1(this, countryCode, accountNum, verifyCode, password, null), 3);
    }

    public final void y(String countryCode, String accountNum) {
        kotlin.jvm.internal.h.g(countryCode, "countryCode");
        kotlin.jvm.internal.h.g(accountNum, "accountNum");
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new LoginViewModel$registerSendMobileEmailCode$1(this, countryCode, accountNum, null), 3);
    }

    public final void z(String str) {
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new LoginViewModel$revokeConsent$1(this, str, null), 3);
    }
}
