package com.aliyun.alink.linksdk.alcs.api;

import com.aliyun.alink.linksdk.alcs.data.ica.ICADeviceInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface ICAProbeListener {
    public static final int ALCS_SEND_OK = 0;
    public static final int ALCS_SEND_RSPERROR = 2;
    public static final int ALCS_SEND_TIMEOUT = 1;

    void onComplete(ICADeviceInfo iCADeviceInfo, int i3);
}
