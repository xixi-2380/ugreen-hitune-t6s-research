package com.aliyun.alink.linksdk.tmp.device.a.i;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.cmp.api.ConnectSDK;
import com.aliyun.alink.linksdk.cmp.connect.channel.PersistentConnectInfo;
import com.aliyun.alink.linksdk.cmp.core.base.AConnectInfo;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.config.DefaultProvisionConfig;
import com.aliyun.alink.linksdk.tmp.config.DeviceConfig;
import com.aliyun.alink.linksdk.tmp.connect.d;
import com.aliyun.alink.linksdk.tmp.connect.e;
import com.aliyun.alink.linksdk.tmp.data.auth.AuthPairData;
import com.aliyun.alink.linksdk.tmp.data.auth.ProvisionAuthData;
import com.aliyun.alink.linksdk.tmp.data.auth.SetupData;
import com.aliyun.alink.linksdk.tmp.device.payload.cloud.PrefixGetPayload;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.utils.AuthInfoCreater;
import com.aliyun.alink.linksdk.tmp.utils.CloudUtils;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;
import com.google.gson.reflect.TypeToken;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f15655o = "[Tmp]ChgPrvsRcerAuthTask";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AuthPairData f15656p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private DefaultProvisionConfig f15657q;

    public a(com.aliyun.alink.linksdk.tmp.device.a aVar, Object obj, DeviceBasicData deviceBasicData, DeviceConfig deviceConfig, IDevListener iDevListener) {
        super(obj, deviceBasicData, aVar, iDevListener);
        a(aVar);
        if (DeviceConfig.DeviceType.PROVISION == deviceConfig.getDeviceType()) {
            this.f15657q = (DefaultProvisionConfig) deviceConfig;
        }
    }

    public boolean b() {
        SetupData setupData = new SetupData();
        this.f15661n = setupData;
        setupData.configType = "ServerAuthInfo";
        ProvisionAuthData provisionAuthData = new ProvisionAuthData();
        AuthPairData authPairData = this.f15656p;
        provisionAuthData.authCode = authPairData.authCode;
        provisionAuthData.authSecret = authPairData.authSecret;
        provisionAuthData.productKey = this.j.getProductKey();
        provisionAuthData.deviceName = this.j.getDeviceName();
        this.f15661n.configValue.add(provisionAuthData);
        return super.a();
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.i.b, com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    public boolean a() {
        ALog.d(f15655o, "ChgPrvsRcerAuthTask action");
        DefaultProvisionConfig defaultProvisionConfig = this.f15657q;
        if (defaultProvisionConfig == null || !defaultProvisionConfig.IsAutoChangeAuth()) {
            ALog.d(f15655o, "action config not IsAutoChangeAuth or not default");
            a((d) null, (e) null);
            return true;
        }
        if (DefaultProvisionConfig.AuthChangeType.LocalAuth == this.f15657q.getAuthChangeType()) {
            AuthPairData authPairDataCreateAuthInfo = AuthInfoCreater.getInstance().createAuthInfo(this.j.getProductKey(), this.j.getDeviceName(), "0");
            this.f15656p = authPairDataCreateAuthInfo;
            if (authPairDataCreateAuthInfo != null) {
                return b();
            }
            ALog.d(f15655o, "action mAuthInfo null");
            a((d) null, (e) null);
            return true;
        }
        if (DefaultProvisionConfig.AuthChangeType.CloudAuth == this.f15657q.getAuthChangeType()) {
            CloudUtils.registerPersistentConnect(null, null, null, null);
            AConnectInfo connectInfo = ConnectSDK.getInstance().getConnectInfo(ConnectSDK.getInstance().getPersistentConnectId());
            if (connectInfo == null || !(connectInfo instanceof PersistentConnectInfo)) {
                ALog.e(f15655o, "PersistentConnectInfo empty");
                b((Object) null, new ErrorInfo(301, "param is invalid"));
                return false;
            }
            PersistentConnectInfo persistentConnectInfo = (PersistentConnectInfo) connectInfo;
            CloudUtils.queryPrefixSecret(persistentConnectInfo.productKey, persistentConnectInfo.deviceName, this.f15657q.getBasicData().getProductKey(), this.f15657q.getBasicData().getDeviceName(), new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.tmp.device.a.i.a.1
                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                public void onFailure(ARequest aRequest, AError aError) {
                    ALog.e(a.f15655o, "queryPrefx onResponse  error:" + aError);
                    a.this.b((Object) null, aError == null ? null : new ErrorInfo(aError.getCode(), aError.getMsg()));
                }

                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                public void onResponse(ARequest aRequest, AResponse aResponse) {
                    Object obj;
                    PrefixGetPayload.PrefixGetData prefixGetData;
                    ALog.d(a.f15655o, "registerPersistentConnect queryPrefixSecret send onResponse:" + aResponse);
                    if (aResponse == null || (obj = aResponse.data) == null) {
                        a.this.b((Object) null, new ErrorInfo(300, "param is invalid"));
                        return;
                    }
                    PrefixGetPayload prefixGetPayload = (PrefixGetPayload) GsonUtils.fromJson(obj.toString(), new TypeToken<PrefixGetPayload>() { // from class: com.aliyun.alink.linksdk.tmp.device.a.i.a.1.1
                    }.getType());
                    if (prefixGetPayload == null || (prefixGetData = prefixGetPayload.data) == null || TextUtils.isEmpty(prefixGetData.prefix) || TextUtils.isEmpty(prefixGetPayload.data.deviceSecret)) {
                        a.this.b((Object) null, new ErrorInfo(300, "param is invalid"));
                        return;
                    }
                    a aVar = a.this;
                    PrefixGetPayload.PrefixGetData prefixGetData2 = prefixGetPayload.data;
                    aVar.f15656p = new AuthPairData(null, null, prefixGetData2.prefix, prefixGetData2.deviceSecret);
                    a.this.b();
                }
            });
        } else {
            ALog.e(f15655o, "ChgPrvsRcerAuthTask action getAuthChangeType error :" + this.f15657q.getAuthChangeType());
            a((d) null, (e) null);
        }
        return true;
    }
}
