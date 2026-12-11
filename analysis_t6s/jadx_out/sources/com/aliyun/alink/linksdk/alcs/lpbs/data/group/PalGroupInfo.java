package com.aliyun.alink.linksdk.alcs.lpbs.data.group;

import com.aliyun.alink.linksdk.alcs.data.ica.ICADeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PalGroupInfo {
    public PalDeviceInfo[] deviceArray;
    public String groupId;

    public ICADeviceInfo[] getIcaGroupInfo() {
        PalDeviceInfo[] palDeviceInfoArr = this.deviceArray;
        if (palDeviceInfoArr == null || palDeviceInfoArr.length <= 0) {
            return null;
        }
        ICADeviceInfo[] iCADeviceInfoArr = new ICADeviceInfo[palDeviceInfoArr.length];
        int i3 = 0;
        while (true) {
            PalDeviceInfo[] palDeviceInfoArr2 = this.deviceArray;
            if (i3 >= palDeviceInfoArr2.length) {
                return iCADeviceInfoArr;
            }
            PalDeviceInfo palDeviceInfo = palDeviceInfoArr2[i3];
            iCADeviceInfoArr[i3] = new ICADeviceInfo(palDeviceInfo.productModel, palDeviceInfo.deviceId, palDeviceInfo.ip);
            i3++;
        }
    }
}
