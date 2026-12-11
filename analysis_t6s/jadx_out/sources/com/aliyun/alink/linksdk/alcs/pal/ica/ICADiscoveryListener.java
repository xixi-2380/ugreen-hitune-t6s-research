package com.aliyun.alink.linksdk.alcs.pal.ica;

import com.aliyun.alink.linksdk.alcs.data.ica.ICADeviceInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface ICADiscoveryListener {
    public static final String PAL_DLCP_RAW = "dlcp-raw";
    public static final String PAL_LINKKIT_ICA = "ali-ica";
    public static final String PAL_LINKKIT_RAW = "linkkit-raw";

    void onDiscoveryDevice(String str, int i3, String str2, ICADeviceInfo iCADeviceInfo);

    void onDiscoveryFinish();
}
