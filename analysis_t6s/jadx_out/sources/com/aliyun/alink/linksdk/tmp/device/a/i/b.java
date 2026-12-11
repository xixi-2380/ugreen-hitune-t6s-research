package com.aliyun.alink.linksdk.tmp.device.a.i;

import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.connect.a.n;
import com.aliyun.alink.linksdk.tmp.connect.c;
import com.aliyun.alink.linksdk.tmp.connect.e;
import com.aliyun.alink.linksdk.tmp.data.auth.AccessInfo;
import com.aliyun.alink.linksdk.tmp.data.auth.SetupData;
import com.aliyun.alink.linksdk.tmp.device.a.d;
import com.aliyun.alink.linksdk.tmp.device.payload.setup.SetupRequestPayload;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import com.aliyun.alink.linksdk.tmp.utils.AuthInfoCreater;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tools.ALog;
import com.google.gson.reflect.TypeToken;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b extends d<com.aliyun.alink.linksdk.tmp.device.a.h.a> implements c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f15660o = "[Tmp]SetupTask";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected SetupData f15661n;

    public b(Object obj, DeviceBasicData deviceBasicData, com.aliyun.alink.linksdk.tmp.device.a aVar, IDevListener iDevListener) {
        super(aVar, iDevListener);
        a(obj);
        a(deviceBasicData);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
        SetupData setupData = this.f15661n;
        if (setupData != null && "ServerAuthInfo".equalsIgnoreCase(setupData.configType)) {
            ALog.d(f15660o, "setup success change provisioner key");
            for (int i3 = 0; i3 < this.f15661n.configValue.size(); i3++) {
                AccessInfo accessInfoCreateAccessInfo = AuthInfoCreater.getInstance().createAccessInfo(this.f15661n.configValue.get(i3).authCode, this.f15661n.configValue.get(i3).authSecret, "2");
                TmpStorage.getInstance().saveAccessInfo(this.j.getDevId(), accessInfoCreateAccessInfo.mAccessKey, accessInfoCreateAccessInfo.mAccessToken, true, TmpStorage.FLAG_PROVISIONER);
            }
        }
        super.a(dVar, eVar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
        if (eVar == null || !eVar.b()) {
            ALog.d(f15660o, "SetupTask onLoad onError");
            a(dVar, new ErrorInfo(300, "errror"));
        } else {
            ALog.d(f15660o, "SetupTask onLoad taskSuccess");
            a(dVar, eVar);
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, ErrorInfo errorInfo) {
        ALog.d(f15660o, "SetupTask onError");
        b(dVar, errorInfo);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    public boolean a() {
        super.a();
        SetupRequestPayload setupRequestPayload = new SetupRequestPayload(this.j.getProductKey(), this.j.getDeviceName());
        setupRequestPayload.setParams(this.f15661n);
        boolean zA = this.f15589i.a(n.a(this.j.getProductKey(), this.j.getDeviceName()).a(this.j.getAddr()).a(this.j.getPort()).a(this.f15585e).k(this.j.getProductKey()).l(this.j.getDeviceName()).a(true).b(setupRequestPayload).c(), this);
        ALog.d(f15660o, "SetupTask action bRet：" + zA + " ConfigData:" + this.f15661n.toString());
        return zA;
    }

    public void b(Object obj) {
        this.f15661n = (SetupData) GsonUtils.fromJson(String.valueOf(obj), new TypeToken<SetupData>() { // from class: com.aliyun.alink.linksdk.tmp.device.a.i.b.1
        }.getType());
    }
}
