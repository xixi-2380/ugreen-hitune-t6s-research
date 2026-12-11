package com.aliyun.alink.linksdk.tmp.device.request.DeviceExtended;

import com.aliyun.alink.linksdk.tmp.device.request.GateWayRequest;
import com.quick.qt.commonsdk.BuildConfig;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class SetDeviceExtendRequest extends GateWayRequest {
    public String dataKey;
    public String dataValue;
    public String iotId;

    public SetDeviceExtendRequest(String str, String str2, String str3) {
        this.path = "/thing/extended/property/set";
        this.version = BuildConfig.VERSION_NAME;
        this.iotId = str;
        this.dataKey = str2;
        this.dataValue = str3;
    }
}
