package com.aliyun.alink.linksdk.tmp.device.c;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.config.ProvisionReceiver;
import com.aliyun.alink.linksdk.tmp.data.auth.ProvisionAuthData;
import com.aliyun.alink.linksdk.tmp.data.auth.SetupData;
import com.aliyun.alink.linksdk.tmp.data.config.LocalConfigData;
import com.aliyun.alink.linksdk.tmp.device.payload.setup.SetupRequestPayload;
import com.aliyun.alink.linksdk.tmp.listener.IProvisionListener;
import com.aliyun.alink.linksdk.tmp.listener.IProvisionResponser;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.gson.reflect.TypeToken;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f15671a = "Xtau@iot";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f15672b = "Yx3DdsyetbSezlvc";
    private static final String c = "[Tmp]ConfigMgr";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LocalConfigData f15673d;

    /* JADX INFO: renamed from: com.aliyun.alink.linksdk.tmp.device.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class C0071a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static a f15676a = new a();
    }

    public static a a() {
        return C0071a.f15676a;
    }

    public void b() {
        ProvisionReceiver.getInstance().addListener(new IProvisionListener() { // from class: com.aliyun.alink.linksdk.tmp.device.c.a.1
            @Override // com.aliyun.alink.linksdk.tmp.listener.IProvisionListener
            public void onMsg(String str, String str2, Object obj, IProvisionResponser iProvisionResponser) {
                if (TextUtils.isEmpty(str2) || !str2.endsWith(TmpConstant.PATH_SETUP)) {
                    return;
                }
                SetupRequestPayload setupRequestPayload = (SetupRequestPayload) GsonUtils.fromJson(String.valueOf(obj), new TypeToken<SetupRequestPayload>() { // from class: com.aliyun.alink.linksdk.tmp.device.c.a.1.1
                }.getType());
                if (a.this.a(setupRequestPayload.getParams())) {
                    if (setupRequestPayload.getParams().configType.equalsIgnoreCase("ServerAuthInfo")) {
                        for (int i3 = 0; i3 < setupRequestPayload.getParams().configValue.size(); i3++) {
                            com.aliyun.alink.linksdk.tmp.connect.a.b(setupRequestPayload.getParams().configValue.get(i3).authCode, setupRequestPayload.getParams().configValue.get(i3).authSecret);
                            com.aliyun.alink.linksdk.tmp.connect.a.b("Xtau@iot");
                        }
                    }
                    iProvisionResponser.onComplete(str, null, null);
                }
            }
        });
    }

    public LocalConfigData c() {
        return this.f15673d;
    }

    private a() {
    }

    public void a(LocalConfigData localConfigData) {
        this.f15673d = localConfigData;
    }

    public boolean a(SetupData setupData) {
        List<ProvisionAuthData> list;
        int i3 = 0;
        if (setupData == null || (list = setupData.configValue) == null || list.isEmpty() || TextUtils.isEmpty(setupData.configType)) {
            return false;
        }
        if (setupData.configType.equalsIgnoreCase(TmpConstant.CONFIG_TYPE_CLIENT)) {
            while (i3 < setupData.configValue.size()) {
                ProvisionAuthData provisionAuthData = setupData.configValue.get(i3);
                TmpStorage.getInstance().saveAccessInfo(provisionAuthData.getId(), provisionAuthData.accessKey, provisionAuthData.accessToken, true, TmpStorage.FLAG_LOCAL);
                i3++;
            }
            return true;
        }
        if (!setupData.configType.equalsIgnoreCase("ServerAuthInfo")) {
            return true;
        }
        while (i3 < setupData.configValue.size()) {
            ProvisionAuthData provisionAuthData2 = setupData.configValue.get(i3);
            TmpStorage.getInstance().saveServerEnptInfo(provisionAuthData2.getId(), provisionAuthData2.authCode, provisionAuthData2.authSecret, TmpStorage.FLAG_LOCAL);
            i3++;
        }
        return true;
    }
}
