package com.aliyun.alink.linksdk.tmp.device.a.d;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.config.DeviceConfig;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b extends com.aliyun.alink.linksdk.tmp.device.a.d<b> implements IDevListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected static final String f15602p = "[Tmp]CreateConnectTask";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected String f15603q;

    public b(com.aliyun.alink.linksdk.tmp.device.a aVar, DeviceBasicData deviceBasicData, DeviceConfig deviceConfig, IDevListener iDevListener) {
        super(aVar, iDevListener);
        a(aVar);
        a(deviceBasicData);
        a(deviceConfig);
    }

    public void a(String str, String str2) {
        com.aliyun.alink.linksdk.tmp.device.a aVar = this.f15588h;
        if (aVar != null) {
            aVar.a(str, str2);
        }
    }

    public void c() {
        if (this.f15589i != null) {
            onSuccess(null, null);
            return;
        }
        this.f15603q = com.aliyun.alink.linksdk.tmp.connect.a.a(this.j, this.f15591m, this);
        com.aliyun.alink.linksdk.tmp.device.a aVar = this.f15588h;
        androidx.media3.common.d.C(new StringBuilder("create connect connectId:"), this.f15603q, f15602p);
        if (aVar == null || TextUtils.isEmpty(this.f15603q)) {
            return;
        }
        String str = this.f15603q;
        DeviceBasicData deviceBasicData = this.j;
        aVar.a(com.aliyun.alink.linksdk.tmp.connect.a.a(str, deviceBasicData == null ? null : deviceBasicData.productKey, deviceBasicData != null ? deviceBasicData.deviceName : null));
    }

    public void onFail(Object obj, ErrorInfo errorInfo) {
        ALog.d(f15602p, "onFail errorInfo:" + errorInfo);
        if (errorInfo != null && (errorInfo.getErrorCode() == 502 || errorInfo.getErrorCode() == 506 || errorInfo.getErrorCode() == 501)) {
            ALog.d(f15602p, "onFail AUTH_ACCESS_TOKEN_INVALID clear storage");
            if (TextUtils.isEmpty(this.f15591m.getBasicData().getDevId())) {
                TmpStorage.DeviceInfo deviceInfo = TmpStorage.getInstance().getDeviceInfo(this.f15591m.getBasicData().getIotId());
                if (deviceInfo != null) {
                    TmpStorage.getInstance().saveAccessInfo(deviceInfo.getId(), "", "");
                }
            } else {
                TmpStorage.getInstance().saveAccessInfo(this.f15591m.getBasicData().getDevId(), "", "");
            }
        }
        b((Object) null, errorInfo);
    }

    public void onSuccess(Object obj, OutputParams outputParams) {
        StringBuilder sb2 = new StringBuilder("onSuccess returnValue:");
        sb2.append(outputParams);
        sb2.append(" this :");
        sb2.append(this);
        sb2.append(" mConnectId:");
        androidx.media3.common.d.C(sb2, this.f15603q, f15602p);
        com.aliyun.alink.linksdk.tmp.device.a aVar = this.f15588h;
        if (aVar != null) {
            if (!TextUtils.isEmpty(this.f15603q)) {
                androidx.media3.common.d.C(new StringBuilder("onSuccess mConnectId:"), this.f15603q, f15602p);
            } else {
                if (!TextUtils.isEmpty(this.f15603q) || outputParams == null) {
                    onFail(null, new ErrorInfo(300, "param is invalid"));
                    ALog.e(f15602p, "create connect fail");
                    return;
                }
                this.f15603q = String.valueOf(outputParams.get(com.aliyun.alink.linksdk.tmp.connect.a.f15424b).getValue());
            }
            androidx.media3.common.d.C(new StringBuilder("create connect connectId:"), this.f15603q, f15602p);
            String str = this.f15603q;
            DeviceBasicData deviceBasicData = this.j;
            aVar.a(com.aliyun.alink.linksdk.tmp.connect.a.a(str, deviceBasicData == null ? null : deviceBasicData.productKey, deviceBasicData == null ? null : deviceBasicData.deviceName));
        }
        a((Object) null, (Object) null);
    }
}
