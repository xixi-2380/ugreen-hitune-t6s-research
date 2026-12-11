package com.aliyun.alink.linksdk.tmp.api;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.utils.TextHelper;
import com.aliyun.alink.linksdk.tmp.utils.TmpEnum;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class DeviceBasicData implements Cloneable {
    private static final String TAG = "[Tmp]DeviceBasicData";
    public transient String addr;
    public transient String desc;
    public transient String deviceModelJson;
    public String deviceName;
    public Map<String, Object> extraData;
    public transient String iotId;
    public transient boolean isLocal;
    public boolean isPluginFound;
    public transient int localDiscoveryType;
    public transient String mac;
    public String modelType;
    public transient int port;
    public String productKey;
    public transient int supportedNetType;

    public DeviceBasicData() {
        this.isPluginFound = false;
        this.isLocal = false;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public String getAddr() {
        return this.addr;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getDevId() {
        return TextHelper.combineStr(getProductKey(), getDeviceName());
    }

    public String getDeviceModelJson() {
        return this.deviceModelJson;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public String getIotId() {
        return this.iotId;
    }

    public String getModelType() {
        return this.modelType;
    }

    public int getPort() {
        return this.port;
    }

    @Deprecated
    public String getProdKey() {
        return getProductKey();
    }

    public String getProductKey() {
        return this.productKey;
    }

    public int getSupportedNetType() {
        return this.supportedNetType;
    }

    public boolean isBleMeshDevice() {
        return this.supportedNetType == TmpEnum.DeviceNetType.NET_BLE_MESH.getValue();
    }

    public boolean isLocal() {
        return this.isLocal;
    }

    public void setAddr(String str) {
        this.addr = str;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setDeviceModelJson(String str) {
        this.deviceModelJson = str;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setIotId(String str) {
        this.iotId = str;
    }

    public void setLocal(boolean z10) {
        this.isLocal = z10;
    }

    public void setModelType(String str) {
        this.modelType = str;
    }

    public void setPort(int i3) {
        this.port = i3;
    }

    @Deprecated
    public void setProdKey(String str) {
        setProductKey(str);
    }

    public void setProductKey(String str) {
        this.productKey = str;
    }

    public void setSupportedNetType(int i3) {
        this.supportedNetType = i3;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(TextUtils.isEmpty(this.productKey) ? " pk null" : this.productKey);
        sb2.append(TextUtils.isEmpty(this.deviceName) ? " dn null" : this.deviceName);
        if (TextUtils.isEmpty(this.mac)) {
            str = " mac null";
        } else {
            str = "mac:" + this.mac;
        }
        sb2.append(str);
        sb2.append("moduleType:" + this.modelType);
        sb2.append(" localDiscoveryType: " + this.localDiscoveryType);
        sb2.append(" supportednetType: " + this.supportedNetType);
        sb2.append(" isPluginFound:" + this.isPluginFound);
        StringBuilder sb3 = new StringBuilder(" extraData:");
        Object obj = this.extraData;
        if (obj == null) {
            obj = " null";
        }
        sb3.append(obj);
        sb2.append(sb3.toString());
        return sb2.toString();
    }

    public DeviceBasicData(boolean z10) {
        this.isPluginFound = false;
        this.isLocal = z10;
    }

    public DeviceBasicData(DeviceBasicData deviceBasicData) {
        this.isPluginFound = false;
        if (deviceBasicData == null) {
            ALog.e(TAG, "DeviceBasicData basicData empty");
            return;
        }
        this.modelType = deviceBasicData.modelType;
        this.productKey = deviceBasicData.getProductKey();
        this.deviceName = deviceBasicData.getDeviceName();
        this.desc = deviceBasicData.getDesc();
        this.addr = deviceBasicData.getAddr();
        this.deviceModelJson = deviceBasicData.getDeviceModelJson();
        this.iotId = deviceBasicData.getIotId();
        this.port = deviceBasicData.getPort();
        this.isLocal = deviceBasicData.isLocal;
        setSupportedNetType(deviceBasicData.getSupportedNetType());
        this.mac = deviceBasicData.mac;
        this.localDiscoveryType = deviceBasicData.localDiscoveryType;
        this.isPluginFound = deviceBasicData.isPluginFound;
        this.extraData = deviceBasicData.extraData;
    }
}
