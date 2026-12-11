package com.aliyun.alink.linksdk.tmp.device.a.a;

import com.aliyun.alink.linksdk.cmp.manager.discovery.DiscoveryMessage;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.api.DeviceManager;
import com.aliyun.alink.linksdk.tmp.connect.b.a.j;
import com.aliyun.alink.linksdk.tmp.connect.e;
import com.aliyun.alink.linksdk.tmp.event.INotifyHandler;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.utils.LogCat;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d extends com.aliyun.alink.linksdk.tmp.device.a.d<a> implements INotifyHandler {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected static final String f15558n = "[Tmp]RecNotifyTask";

    public d(com.aliyun.alink.linksdk.tmp.connect.b bVar, IDevListener iDevListener) {
        super(null, iDevListener);
        a(bVar);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    public boolean a() {
        super.a();
        ALog.d(f15558n, "action startNotifyMonitor");
        com.aliyun.alink.linksdk.tmp.connect.b bVar = this.f15589i;
        if (bVar == null) {
            return true;
        }
        bVar.a(this);
        return true;
    }

    public boolean b() {
        com.aliyun.alink.linksdk.tmp.connect.b bVar = this.f15589i;
        if (bVar == null) {
            return true;
        }
        bVar.c();
        return true;
    }

    @Override // com.aliyun.alink.linksdk.tmp.event.INotifyHandler
    public void onMessage(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
        a(dVar, eVar);
    }

    public void a(com.aliyun.alink.linksdk.tmp.connect.d dVar, e eVar) {
        ALog.d(f15558n, "onDeviceFound response:" + eVar + " mDeviceHandler:" + this.f15586f);
        if (eVar != null && eVar.a() != null) {
            DiscoveryMessage discoveryMessage = (DiscoveryMessage) ((j) eVar).a().data;
            if (discoveryMessage == null) {
                ALog.e(f15558n, "onDeviceFound discoveryMessage or deviceInfo null");
            }
            DeviceBasicData deviceBasicData = new DeviceBasicData(true);
            deviceBasicData.setProductKey(discoveryMessage.productKey);
            deviceBasicData.setDeviceName(discoveryMessage.deviceName);
            deviceBasicData.setModelType(discoveryMessage.modelType);
            DeviceManager.getInstance().addDeviceBasicData(deviceBasicData);
            return;
        }
        LogCat.e(f15558n, "addDevice error response null or unsuccess");
    }
}
