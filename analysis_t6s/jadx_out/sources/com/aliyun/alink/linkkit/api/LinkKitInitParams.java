package com.aliyun.alink.linkkit.api;

import com.alibaba.fastjson.JSON;
import com.aliyun.alink.dm.api.DeviceInfo;
import com.aliyun.alink.dm.api.IoTApiClientConfig;
import com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LinkKitInitParams {
    public String tsl;
    public DeviceInfo deviceInfo = null;
    public Map<String, ValueWrapper> propertyValues = null;
    public IoTApiClientConfig connectConfig = null;
    public IoTMqttClientConfig mqttClientConfig = null;
    public IoTDMConfig ioTDMConfig = null;
    public IoTH2Config iotH2InitParams = null;

    public String toString() {
        return JSON.toJSONString(this);
    }
}
