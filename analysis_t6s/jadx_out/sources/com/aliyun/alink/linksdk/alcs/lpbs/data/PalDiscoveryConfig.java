package com.aliyun.alink.linksdk.alcs.lpbs.data;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PalDiscoveryConfig {
    public static final String DISCOVERY_PLUGINID_BREEZE = "com.aliyun.iot.breeze.lpbs";
    public static final String DISCOVERY_PLUGINID_ICA = "iot_ica";
    public static final int DISCOVERY_STRATEGY_LOWENERGY = 2;
    public static final int DISCOVERY_STRATEGY_LOWLATENCY = 1;
    public int mDiscoveryStrategy;
    public List<String> mPluginIdList;
}
