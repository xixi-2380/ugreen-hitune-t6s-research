package com.aliyun.alink.linksdk.alcs.lpbs.bridge;

import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalInitData;
import com.aliyun.alink.linksdk.alcs.lpbs.data.group.PalGroupInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IPalBridge {
    void deInitBridge();

    IPalGroupConnect getGroupConnect(PalGroupInfo palGroupInfo);

    IPalAuthRegister getPalAuthRegister();

    IPalConnect getPalConnect(PalDeviceInfo palDeviceInfo);

    IPalDiscovery getPalDiscovery();

    IPalProbe getPalProbe();

    void initBridge(PalInitData palInitData);
}
