package com.aliyun.alink.linksdk.alcs.lpbs.bridge.a;

import com.aliyun.alink.linksdk.alcs.data.ica.ICADeviceInfo;
import com.aliyun.alink.linksdk.alcs.data.ica.ICADiscoveryDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.api.AlcsPalConst;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.data.ica.ICAPalDiscoveryDevInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalDiscoveryListener;
import com.aliyun.alink.linksdk.alcs.pal.ica.ICADiscoveryListener;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class i implements ICADiscoveryListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15258a = "[AlcsLPBS]ICADisHandlerWrapper";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PalDiscoveryListener f15259b;
    private c c;

    public i(c cVar, PalDiscoveryListener palDiscoveryListener) {
        this.f15259b = palDiscoveryListener;
        this.c = cVar;
    }

    public String a(ICADiscoveryDeviceInfo iCADiscoveryDeviceInfo) {
        return iCADiscoveryDeviceInfo.isDataNeedConvert() ? AlcsPalConst.DATA_FORMAT_CUNSTOM : "ALINK_FORMAT";
    }

    public String b(ICADiscoveryDeviceInfo iCADiscoveryDeviceInfo) {
        return (ICADiscoveryListener.PAL_LINKKIT_RAW.equalsIgnoreCase(iCADiscoveryDeviceInfo.pal) || ICADiscoveryListener.PAL_LINKKIT_ICA.equalsIgnoreCase(iCADiscoveryDeviceInfo.pal) || !ICADiscoveryListener.PAL_DLCP_RAW.equalsIgnoreCase(iCADiscoveryDeviceInfo.pal)) ? "1" : "3";
    }

    @Override // com.aliyun.alink.linksdk.alcs.pal.ica.ICADiscoveryListener
    public void onDiscoveryDevice(String str, int i3, String str2, ICADeviceInfo iCADeviceInfo) {
        if (iCADeviceInfo == null) {
            ALog.e(f15258a, "onDiscoveryDevice deviceInfo null");
            return;
        }
        StringBuilder sbQ = D0.c.q("onDiscoveryDevice addr:", i3, str, " port:", " deviceInfo:");
        sbQ.append(iCADeviceInfo.toString());
        sbQ.append(" pal:");
        sbQ.append(str2);
        ALog.d(f15258a, sbQ.toString());
        ICADiscoveryDeviceInfo iCADiscoveryDeviceInfo = new ICADiscoveryDeviceInfo(iCADeviceInfo, str, i3, str2);
        this.c.a(iCADeviceInfo.getDevId(), iCADiscoveryDeviceInfo);
        ICADeviceInfo iCADeviceInfo2 = iCADiscoveryDeviceInfo.deviceInfo;
        ICAPalDiscoveryDevInfo iCAPalDiscoveryDevInfo = new ICAPalDiscoveryDevInfo(new PalDeviceInfo(iCADeviceInfo2.productKey, iCADeviceInfo2.deviceName), iCADiscoveryDeviceInfo.isPkDnNeedConvert());
        iCAPalDiscoveryDevInfo.modelType = b(iCADiscoveryDeviceInfo);
        iCAPalDiscoveryDevInfo.dataFormat = a(iCADiscoveryDeviceInfo);
        iCAPalDiscoveryDevInfo.isDataToCloud = iCADiscoveryDeviceInfo.isDataToCloud();
        iCAPalDiscoveryDevInfo.tslData = iCADiscoveryDeviceInfo.tslData;
        iCAPalDiscoveryDevInfo.deviceInfo.ip = iCADiscoveryDeviceInfo.addr;
        PalDiscoveryListener palDiscoveryListener = this.f15259b;
        if (palDiscoveryListener != null) {
            palDiscoveryListener.onDiscoveryDevice(iCAPalDiscoveryDevInfo);
        }
    }

    @Override // com.aliyun.alink.linksdk.alcs.pal.ica.ICADiscoveryListener
    public void onDiscoveryFinish() {
        ALog.d(f15258a, "onDiscoveryFinish mListener:" + this.f15259b);
        PalDiscoveryListener palDiscoveryListener = this.f15259b;
        if (palDiscoveryListener != null) {
            palDiscoveryListener.onDiscoveryFinish();
        }
    }
}
