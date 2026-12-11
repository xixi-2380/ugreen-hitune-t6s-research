package com.aliyun.alink.linksdk.alcs.lpbs.data;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PalReqMessage<ExtraReqData> {
    public PalDeviceInfo deviceInfo;
    public ExtraReqData extraReqData;
    public String iotId;
    public Object palOptions;
    public byte[] payload;
    public String topic;

    public String getDevId() {
        PalDeviceInfo palDeviceInfo = this.deviceInfo;
        if (palDeviceInfo != null) {
            return palDeviceInfo.getDevId();
        }
        return null;
    }

    public String toString() {
        return "deviceInfo:" + this.deviceInfo + "topic:" + this.topic;
    }
}
