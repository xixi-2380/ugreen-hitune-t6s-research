package com.aliyun.alink.linksdk.tmp.device.a.d;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.cmp.api.ConnectSDK;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.config.DefaultServerConfig;
import com.aliyun.alink.linksdk.tmp.config.DeviceConfig;
import com.aliyun.alink.linksdk.tmp.data.auth.ServerEncryptInfo;
import com.aliyun.alink.linksdk.tmp.device.payload.cloud.PrefixGetPayload;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import com.aliyun.alink.linksdk.tmp.utils.CloudUtils;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.TextHelper;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;
import com.google.gson.reflect.TypeToken;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class f extends b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected String f15606n;

    public f(com.aliyun.alink.linksdk.tmp.device.a aVar, DeviceBasicData deviceBasicData, DeviceConfig deviceConfig, IDevListener iDevListener) {
        super(aVar, deviceBasicData, deviceConfig, iDevListener);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d.b, com.aliyun.alink.linksdk.tmp.listener.IDevListener
    public void onSuccess(Object obj, OutputParams outputParams) {
        StringBuilder sb2 = new StringBuilder("onSuccess returnValue:");
        sb2.append(outputParams);
        sb2.append(" this :");
        sb2.append(this);
        sb2.append(" mConnectId:");
        androidx.media3.common.d.C(sb2, this.f15603q, "[Tmp]CreateConnectTask");
        com.aliyun.alink.linksdk.tmp.device.a aVar = this.f15588h;
        if (aVar != null) {
            if (outputParams != null) {
                if (TextUtils.isEmpty(this.f15603q)) {
                    this.f15603q = String.valueOf(outputParams.get(com.aliyun.alink.linksdk.tmp.connect.a.f15424b).getValue());
                } else {
                    this.f15606n = String.valueOf(outputParams.get(com.aliyun.alink.linksdk.tmp.connect.a.f15424b).getValue());
                }
            } else if (TextUtils.isEmpty(this.f15603q) && outputParams == null) {
                onFail(null, new ErrorInfo(300, "param is invalid"));
                ALog.e("[Tmp]CreateConnectTask", "create connect fail");
                return;
            }
            StringBuilder sb3 = new StringBuilder("create connect connectId:");
            sb3.append(this.f15603q);
            sb3.append(" mSecondConnectId:");
            androidx.media3.common.d.C(sb3, this.f15606n, "[Tmp]CreateConnectTask");
            aVar.a(com.aliyun.alink.linksdk.tmp.connect.a.a(this.f15603q, this.f15606n));
        }
        a((Object) null, (Object) null);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    public boolean a() {
        DefaultServerConfig defaultServerConfig = (DefaultServerConfig) this.f15591m;
        if (defaultServerConfig == null) {
            b((Object) null, (ErrorInfo) null);
            return true;
        }
        ALog.d("[Tmp]CreateConnectTask", "getConnectType:" + defaultServerConfig.getConnectType());
        if (defaultServerConfig.getConnectType() == DefaultServerConfig.ConnectType.COAP) {
            if (TextUtils.isEmpty(((DefaultServerConfig) this.f15591m).mIotProductKey) || (!(TextUtils.isEmpty(((DefaultServerConfig) this.f15591m).getPrefix()) || TextUtils.isEmpty(((DefaultServerConfig) this.f15591m).getSecret())) || TextUtils.isEmpty(((DefaultServerConfig) this.f15591m).mIotDeviceName))) {
                onFail(this.f15585e, null);
            } else {
                b();
            }
        } else if (defaultServerConfig.getConnectType() == DefaultServerConfig.ConnectType.MQTT) {
            this.f15603q = ConnectSDK.getInstance().getPersistentConnectId();
            onSuccess(this.f15585e, null);
        } else if (defaultServerConfig.getConnectType() == DefaultServerConfig.ConnectType.COAP_AND_MQTT) {
            this.f15603q = ConnectSDK.getInstance().getPersistentConnectId();
            if (TextUtils.isEmpty(((DefaultServerConfig) this.f15591m).mIotProductKey) || (!(TextUtils.isEmpty(((DefaultServerConfig) this.f15591m).getPrefix()) || TextUtils.isEmpty(((DefaultServerConfig) this.f15591m).getSecret())) || TextUtils.isEmpty(((DefaultServerConfig) this.f15591m).mIotDeviceName))) {
                onFail(this.f15585e, null);
            } else {
                b();
            }
        } else {
            c();
        }
        return true;
    }

    public void b() {
        ALog.d("[Tmp]CreateConnectTask", "queryPrefx start");
        DefaultServerConfig defaultServerConfig = (DefaultServerConfig) this.f15591m;
        final String strCombineStr = TextHelper.combineStr(defaultServerConfig.mIotProductKey, defaultServerConfig.mIotDeviceName);
        ServerEncryptInfo serverEnptInfo = TmpStorage.getInstance().getServerEnptInfo(strCombineStr);
        if (serverEnptInfo == null) {
            CloudUtils.queryPrefixSecret(this.f15591m.getBasicData().getProductKey(), this.f15591m.getBasicData().getDeviceName(), new IConnectSendListener() { // from class: com.aliyun.alink.linksdk.tmp.device.a.d.f.1
                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                public void onFailure(ARequest aRequest, AError aError) {
                    ALog.e("[Tmp]CreateConnectTask", "queryPrefx onResponse  error:" + aError);
                    ServerEncryptInfo serverEnptInfo2 = TmpStorage.getInstance().getServerEnptInfo(((com.aliyun.alink.linksdk.tmp.device.a.d) f.this).f15591m.getDevId(), TmpStorage.FLAG_LOCAL);
                    if (serverEnptInfo2 != null && !TextUtils.isEmpty(serverEnptInfo2.mPrefix) && !TextUtils.isEmpty(serverEnptInfo2.mSecret)) {
                        DefaultServerConfig defaultServerConfig2 = (DefaultServerConfig) ((com.aliyun.alink.linksdk.tmp.device.a.d) f.this).f15591m;
                        defaultServerConfig2.setPrefix(serverEnptInfo2.mPrefix);
                        defaultServerConfig2.setSecret(serverEnptInfo2.mSecret);
                    }
                    f.this.c();
                }

                @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener
                public void onResponse(ARequest aRequest, AResponse aResponse) {
                    Object obj;
                    ALog.d("[Tmp]CreateConnectTask", "registerPersistentConnect send onResponse:" + aResponse);
                    if (aResponse == null || (obj = aResponse.data) == null) {
                        ALog.e("[Tmp]CreateConnectTask", "registerPersistentConnect send onResponse error");
                        ServerEncryptInfo serverEnptInfo2 = TmpStorage.getInstance().getServerEnptInfo(((com.aliyun.alink.linksdk.tmp.device.a.d) f.this).f15591m.getDevId(), TmpStorage.FLAG_LOCAL);
                        if (serverEnptInfo2 != null && !TextUtils.isEmpty(serverEnptInfo2.mPrefix) && !TextUtils.isEmpty(serverEnptInfo2.mSecret)) {
                            DefaultServerConfig defaultServerConfig2 = (DefaultServerConfig) ((com.aliyun.alink.linksdk.tmp.device.a.d) f.this).f15591m;
                            defaultServerConfig2.setPrefix(serverEnptInfo2.mPrefix);
                            defaultServerConfig2.setSecret(serverEnptInfo2.mSecret);
                        }
                    } else {
                        PrefixGetPayload prefixGetPayload = (PrefixGetPayload) GsonUtils.fromJson(obj.toString(), new TypeToken<PrefixGetPayload>() { // from class: com.aliyun.alink.linksdk.tmp.device.a.d.f.1.1
                        }.getType());
                        if (prefixGetPayload != null && prefixGetPayload.data != null) {
                            DefaultServerConfig defaultServerConfig3 = (DefaultServerConfig) ((com.aliyun.alink.linksdk.tmp.device.a.d) f.this).f15591m;
                            defaultServerConfig3.setPrefix(prefixGetPayload.data.prefix);
                            defaultServerConfig3.setSecret(prefixGetPayload.data.deviceSecret);
                            TmpStorage tmpStorage = TmpStorage.getInstance();
                            String str = strCombineStr;
                            PrefixGetPayload.PrefixGetData prefixGetData = prefixGetPayload.data;
                            tmpStorage.saveServerEnptInfo(str, prefixGetData.prefix, prefixGetData.deviceSecret);
                        }
                    }
                    f.this.c();
                }
            });
            return;
        }
        defaultServerConfig.setPrefix(serverEnptInfo.mPrefix);
        defaultServerConfig.setSecret(serverEnptInfo.mSecret);
        c();
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d.b
    public void c() {
        if (this.f15589i != null) {
            onSuccess(null, null);
            return;
        }
        ALog.d("[Tmp]CreateConnectTask", "createConnect this :" + this);
        if (TextUtils.isEmpty(this.f15603q)) {
            this.f15603q = com.aliyun.alink.linksdk.tmp.connect.a.a(this.j, this.f15591m, this);
        } else {
            this.f15606n = com.aliyun.alink.linksdk.tmp.connect.a.a(this.j, this.f15591m, this);
        }
    }
}
