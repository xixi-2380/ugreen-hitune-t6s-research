package com.aliyun.alink.linksdk.alcs.lpbs.bridge;

import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDiscoveryConfig;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalDiscoveryListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IPalDiscovery {
    public static final int DISCOVERY_TYPE_FINISH = 0;
    public static final int DISCOVERY_TYPE_FOUND = 1;

    boolean startDiscovery(int i3, PalDiscoveryConfig palDiscoveryConfig, PalDiscoveryListener palDiscoveryListener);

    boolean startDiscovery(int i3, PalDiscoveryListener palDiscoveryListener);

    boolean startNotifyMonitor(PalDiscoveryListener palDiscoveryListener);

    boolean stopDiscovery();

    boolean stopNotifyMonitor();
}
