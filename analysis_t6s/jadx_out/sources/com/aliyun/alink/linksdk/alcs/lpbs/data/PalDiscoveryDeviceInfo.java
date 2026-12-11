package com.aliyun.alink.linksdk.alcs.lpbs.data;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PalDiscoveryDeviceInfo {
    public static final String EXTRA_KEY_BREEZE_RESET = "breezeReset";
    public static final String EXTRA_KEY_BREEZE_SUB_TYPE = "breezeSubType";
    public String dataFormat;
    public PalDeviceInfo deviceInfo;
    public Map<String, Object> extraData;
    public boolean isDataToCloud;
    public String modelType;
    public String pluginId;
    public String tslData;

    public PalDiscoveryDeviceInfo() {
        this.isDataToCloud = true;
        this.modelType = "0";
        this.extraData = new HashMap();
    }

    public String getDevId() {
        PalDeviceInfo palDeviceInfo = this.deviceInfo;
        if (palDeviceInfo != null) {
            return palDeviceInfo.getDevId();
        }
        return null;
    }

    public boolean isPkDnNeedConvert() {
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("deviceInfo:");
        Object obj = this.deviceInfo;
        if (obj == null) {
            obj = TmpConstant.GROUP_ROLE_UNKNOWN;
        }
        sb2.append(obj);
        sb2.append("pluginId:");
        sb2.append(this.pluginId);
        sb2.append("modelType:");
        sb2.append(this.modelType);
        sb2.append("extradata:");
        sb2.append(this.extraData);
        return sb2.toString();
    }

    public PalDiscoveryDeviceInfo(PalDeviceInfo palDeviceInfo) {
        this();
        this.deviceInfo = palDeviceInfo;
    }
}
