package com.aliyun.alink.linksdk.tmp.device.a.a;

import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.connect.a.i;
import com.aliyun.alink.linksdk.tmp.connect.e;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c extends com.aliyun.alink.linksdk.tmp.device.a.d<a> implements com.aliyun.alink.linksdk.tmp.connect.c {
    public c(com.aliyun.alink.linksdk.tmp.device.a aVar, com.aliyun.alink.linksdk.tmp.connect.b bVar, DeviceBasicData deviceBasicData, IDevListener iDevListener) {
        super(aVar, iDevListener);
        a(deviceBasicData);
        a(bVar);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    public boolean a() {
        super.a();
        if (this.j == null) {
            ALog.w("[Tmp]DeviceAsyncTask", "ProbeTask action mDeviceBasicData: null");
            return false;
        }
        com.aliyun.alink.linksdk.tmp.connect.d dVarC = i.d().k(this.j.getProductKey()).l(this.j.getDeviceName()).c();
        StringBuilder sb2 = new StringBuilder("ProbeTask action mDeviceBasicData:");
        DeviceBasicData deviceBasicData = this.j;
        androidx.media3.common.d.C(sb2, deviceBasicData == null ? TmpConstant.GROUP_ROLE_UNKNOWN : deviceBasicData.toString(), "[Tmp]DeviceAsyncTask");
        return this.f15589i.c(dVarC, this);
    }

    public void b() {
        ALog.d("[Tmp]DeviceAsyncTask", "stop set mDeviceHandler null");
        this.f15586f = null;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
        ALog.d("[Tmp]DeviceAsyncTask", "ProbeTask onLoad online  mDeviceBasicData:" + this.j.getDevId());
        a(dVar, eVar);
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.c
    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, ErrorInfo errorInfo) {
        ALog.d("[Tmp]DeviceAsyncTask", "ProbeTask onError offline mDeviceBasicData:" + this.j.getDevId());
        b(dVar, errorInfo);
    }
}
