package com.aliyun.alink.dm.api;

import com.alibaba.fastjson.JSON;
import com.aliyun.alink.linksdk.cmp.connect.channel.PersistentConnectConfig;
import com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class DMConfigParams {
    public String tsl;
    public boolean enableLocalCommunication = false;
    public boolean enableThingModel = false;
    public boolean enableSDKLogPush = false;
    public boolean enableGateway = false;
    public DeviceInfo deviceInfo = null;
    public Map<String, ValueWrapper> propertyValues = null;
    public IoTApiClientConfig connectConfig = null;
    public PersistentConnectConfig persistentConnectConfig = null;

    public String toString() {
        return JSON.toJSONString(this);
    }
}
