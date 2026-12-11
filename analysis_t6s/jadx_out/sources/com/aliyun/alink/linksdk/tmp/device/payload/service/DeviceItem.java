package com.aliyun.alink.linksdk.tmp.device.payload.service;

import android.support.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class DeviceItem {
    public String iotId;

    public DeviceItem(String str) {
        this.iotId = str;
    }

    public boolean equals(@Nullable Object obj) {
        return obj instanceof String ? obj.equals(this.iotId) : super.equals(obj);
    }
}
