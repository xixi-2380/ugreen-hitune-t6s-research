package com.ugreen.iot.ui.user;

import android.content.pm.PackageManager;
import androidx.p011lifecycle.C0963v;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.AppVersionBean;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.C1606a;
import com.ugreen.uikit.dialog.C1713l;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.ugreen.iot.ui.user.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1582b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AboutActivity f28983b;

    public /* synthetic */ C1582b(AboutActivity aboutActivity, int i3) {
        this.f28982a = i3;
        this.f28983b = aboutActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i3;
        int i10 = this.f28982a;
        kotlin.m mVar = kotlin.m.f33901a;
        AboutActivity aboutActivity = this.f28983b;
        switch (i10) {
            case 0:
                ((Boolean) obj).getClass();
                int i11 = AboutActivity.f28843v;
                AboutActivity aboutActivity2 = this.f28983b;
                Boolean bool = (Boolean) aboutActivity2.H().f29191b.b("key_is_share_log");
                if (!(bool != null ? bool.booleanValue() : false)) {
                    String string = aboutActivity2.getString(R.string.tip);
                    kotlin.jvm.internal.h.f(string, "getString(...)");
                    String string2 = aboutActivity2.getString(R.string.tip_logs);
                    kotlin.jvm.internal.h.f(string2, "getString(...)");
                    String string3 = aboutActivity2.getString(R.string.confirm);
                    kotlin.jvm.internal.h.f(string3, "getString(...)");
                    C0963v c0963vH = androidx.p011lifecycle.A.h(aboutActivity2);
                    Zc.e eVar = kotlinx.coroutines.L.f35054a;
                    kotlinx.coroutines.D.A(c0963vH, kotlinx.coroutines.internal.m.f35302a, null, new AboutActivity$showTipLogDialog$1(string, string2, string3, aboutActivity2, null), 2);
                }
                return mVar;
            case 1:
                return AboutActivity$showTipLogDialog$1.invokeSuspend$lambda$1(aboutActivity, (C1713l) obj);
            default:
                HttpResult httpResult = (HttpResult) obj;
                int i12 = AboutActivity.f28843v;
                if (httpResult instanceof HttpResult.Success) {
                    HttpResult.Success success = (HttpResult.Success) httpResult;
                    if (((BaseResponse) success.getData()).getData() == null || ((BaseResponse) success.getData()).getCode() != 100000) {
                        aboutActivity.H().f29191b.d(Boolean.FALSE, "key_is_upgrade");
                        aboutActivity.I();
                    } else {
                        AppVersionBean appVersionBean = (AppVersionBean) ((BaseResponse) success.getData()).getData();
                        Integer versionCode = appVersionBean != null ? appVersionBean.getVersionCode() : null;
                        kotlin.jvm.internal.h.d(versionCode);
                        int iIntValue = versionCode.intValue();
                        MMKV mmkv = aboutActivity.f28352b;
                        try {
                            i3 = aboutActivity.getPackageManager().getPackageInfo(aboutActivity.getPackageName(), 0).versionCode;
                        } catch (PackageManager.NameNotFoundException unused) {
                            i3 = -1;
                        }
                        if (iIntValue > i3) {
                            C1606a c1606aH = aboutActivity.H();
                            AppVersionBean appVersionBean2 = (AppVersionBean) ((BaseResponse) success.getData()).getData();
                            c1606aH.f29191b.d(appVersionBean2 != null ? appVersionBean2.getFileUrl() : null, "key_file_url");
                            C1606a c1606aH2 = aboutActivity.H();
                            AppVersionBean appVersionBean3 = (AppVersionBean) ((BaseResponse) success.getData()).getData();
                            c1606aH2.f29191b.d(appVersionBean3 != null ? appVersionBean3.getVersionName() : null, "key_version_name");
                            C1606a c1606aH3 = aboutActivity.H();
                            AppVersionBean appVersionBean4 = (AppVersionBean) ((BaseResponse) success.getData()).getData();
                            c1606aH3.f29191b.d(appVersionBean4 != null ? appVersionBean4.getChangeList() : null, "key_change_list");
                            aboutActivity.H().f29191b.d(Boolean.TRUE, "key_is_upgrade");
                            mmkv.m("AppUpdateFileUrl", (String) aboutActivity.H().f29191b.b("key_file_url"));
                        } else {
                            aboutActivity.H().f29191b.d(Boolean.FALSE, "key_is_upgrade");
                            mmkv.m("AppUpdateFileUrl", "");
                        }
                        aboutActivity.I();
                    }
                    break;
                } else {
                    if (!(httpResult instanceof HttpResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    aboutActivity.H().f29191b.d(Boolean.FALSE, "key_is_upgrade");
                    aboutActivity.I();
                    String string4 = aboutActivity.getString(R.string.no_network);
                    kotlin.jvm.internal.h.f(string4, "getString(...)");
                    aboutActivity.v(string4);
                }
                return mVar;
        }
    }
}
