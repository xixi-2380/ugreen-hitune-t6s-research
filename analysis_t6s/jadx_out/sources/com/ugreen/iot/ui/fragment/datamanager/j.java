package com.ugreen.iot.ui.fragment.datamanager;

import android.os.Handler;
import android.os.Looper;
import androidx.p011lifecycle.g0;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsForTests;
import com.google.gson.Gson;
import com.ugreen.aiaudio.vendor.sparkchain.B;
import com.ugreen.iot.repository.r;
import com.ugreen.iot.ui.fragment.home.s;
import com.ugreen.iot.ui.user.AboutActivity;
import com.ugreen.iot.ui.user.CancelWithdrawActivity;
import com.ugreen.iot.ui.user.ChangePasswordActivity;
import com.ugreen.iot.ui.user.ConnectUsActivity;
import com.ugreen.iot.ui.user.EnvActivity;
import com.ugreen.iot.ui.user.ForgotPasswordActivity;
import com.ugreen.iot.ui.user.LoginActivity;
import com.ugreen.iot.ui.user.O;
import com.ugreen.iot.ui.user.PersonalCenterActivityNew;
import com.ugreen.iot.ui.user.PersonalInformationActivity;
import com.ugreen.iot.ui.user.RegisterActivity;
import com.ugreen.iot.ui.user.UserWebViewActivity;
import com.ugreen.iot.viewModel.C1640y;
import com.ugreen.iot.viewModel.F;
import com.ugreen.webview.bridge.BaseDataManagerBridge;
import java.util.concurrent.TimeUnit;
import kotlin.text.CharDirectionality;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28707a;

    public /* synthetic */ j(int i3) {
        this.f28707a = i3;
    }

    @Override // p051dc.a
    public final Object invoke() {
        com.ugreen.rnmodule.ear.controller.n nVar;
        String str;
        String str2;
        int i3 = 0;
        switch (this.f28707a) {
            case 0:
                return new g0();
            case 1:
                return F.f29120v;
            case 2:
                boolean z10 = s.c;
                if (com.th3rdwave.safeareacontext.g.f26798e == null) {
                    com.th3rdwave.safeareacontext.g.f26798e = new He.d();
                }
                He.d dVar = com.th3rdwave.safeareacontext.g.f26798e;
                if (dVar != null && (nVar = (com.ugreen.rnmodule.ear.controller.n) dVar.f2555e) != null) {
                    nVar.invoke();
                }
                return kotlin.m.f33901a;
            case 3:
                return new Gson();
            case 4:
                int i10 = AboutActivity.f28843v;
                return new O(new r(), i3);
            case 5:
                int i11 = CancelWithdrawActivity.f28858s;
                return new O(new r(), i3);
            case 6:
                int i12 = ChangePasswordActivity.f28864s;
                return new O(new r(), i3);
            case 7:
                int i13 = ConnectUsActivity.f28870r;
                return new O(new r(), i3);
            case 8:
                int i14 = EnvActivity.f28878l;
                return C1640y.f29289l;
            case 9:
                int i15 = ForgotPasswordActivity.f28881r;
                return new O(new r(), i3);
            case 10:
                int i16 = LoginActivity.f28905u;
                return new O(new r(), i3);
            case 11:
                int i17 = LoginActivity.f28905u;
                return new O(new r(), 1);
            case 12:
                return com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
            case 13:
                int i18 = PersonalCenterActivityNew.x;
                return new O(new r(), i3);
            case 14:
                int i19 = PersonalInformationActivity.f28937r;
                return new O(new r(), i3);
            case 15:
                int i20 = RegisterActivity.f28943v;
                return new O(new r(), i3);
            case 16:
                int i21 = UserWebViewActivity.w;
                return new O((com.ugreen.care.domain.repo.h) p087g9.h.f30633a.e(com.ugreen.care.domain.repo.h.class), 2);
            case 17:
                return com.ugreen.net.a.f29380d;
            case 18:
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                return builder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit).build();
            case 19:
                if (com.th3rdwave.safeareacontext.g.f26797d == null) {
                    com.th3rdwave.safeareacontext.g.f26797d = new S9.b();
                }
                S9.b bVar = com.th3rdwave.safeareacontext.g.f26797d;
                if (bVar != null) {
                    if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                        com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                    }
                    S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
                    String str3 = "";
                    if (aVar == null || (str = aVar.f4692a) == null) {
                        str = "";
                    }
                    if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                        com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                    }
                    S9.a aVar2 = com.th3rdwave.safeareacontext.g.f26796b;
                    if (aVar2 != null && (str2 = aVar2.f4693b) != null) {
                        str3 = str2;
                    }
                    B b10 = bVar.f4704d;
                    if (b10 != null) {
                        b10.invoke(str, str3);
                    }
                }
                return kotlin.m.f33901a;
            case 20:
                return BaseDataManagerBridge.recordOperation_delegate$lambda$0();
            case 21:
                return BaseDataManagerBridge.translationOperation_delegate$lambda$1();
            case 22:
                return new androidx.core.util.e(12);
            case 23:
                return new Handler(Looper.getMainLooper());
            case 24:
                return new Handler(Looper.getMainLooper());
            case 25:
                return CharDirectionality.directionalityMap_delegate$lambda$1();
            case 26:
                return ReactNativeFeatureFlags.accessorProvider$lambda$0();
            case 27:
                return ReactNativeFeatureFlagsForTests.setUp$lambda$0();
            default:
                return com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
        }
    }
}
