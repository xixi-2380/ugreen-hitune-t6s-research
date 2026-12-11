package com.aliyun.alink.linkkit.api;

import com.aliyun.alink.dm.api.IOta;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class IoTDMConfig {
    public IOta.OtaListener otaListener;
    public boolean enableLocalCommunication = false;
    public boolean enableThingModel = false;
    public boolean enableLogPush = false;
    public boolean enableGateway = false;
    public boolean enableOta = true;
    public String otaFilePath = "";
    public String otaVersion = "";

    @Deprecated
    public boolean enableNotify = false;
}
