package com.aliyun.alink.linksdk.alcs.lpbs.component.cloud;

import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDiscoveryDeviceInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IDevInfoTrans {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface IDevInfoTransListener {
        void onComplete(boolean z10, Object obj);
    }

    void init(PalDiscoveryDeviceInfo palDiscoveryDeviceInfo, IDevInfoTransListener iDevInfoTransListener);

    PalDeviceInfo toAliIoTDeviceInfo(PalDeviceInfo palDeviceInfo, String str);

    PalDeviceInfo toPrivateDeviceInfo(PalDeviceInfo palDeviceInfo, String str);
}
