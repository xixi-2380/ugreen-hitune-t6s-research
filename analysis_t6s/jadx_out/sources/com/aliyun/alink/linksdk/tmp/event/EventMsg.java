package com.aliyun.alink.linksdk.tmp.event;

import com.aliyun.alink.linksdk.tmp.device.payload.EventNotifyData;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class EventMsg {
    protected String deviceId;
    protected EventNotifyData eventNotifyData;
    protected long timeStamp;

    public String getDeviceId() {
        return this.deviceId;
    }

    public EventNotifyData getEventNotifyData() {
        return this.eventNotifyData;
    }

    public long getTimeStamp() {
        return this.timeStamp;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setEventNotifyData(EventNotifyData eventNotifyData) {
        this.eventNotifyData = eventNotifyData;
    }

    public void setTimeStamp(long j) {
        this.timeStamp = j;
    }
}
