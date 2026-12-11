package com.aliyun.alink.linksdk.cmp.core.listener;

import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.base.DiscoveryConfig;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IConnectDiscovery {
    void discoveryCertainDevice(ARequest aRequest, IDiscoveryListener iDiscoveryListener);

    void startDiscovery(int i3, DiscoveryConfig discoveryConfig, IDiscoveryListener iDiscoveryListener);

    void startDiscovery(int i3, IDiscoveryListener iDiscoveryListener);

    void startDiscovery(IDiscoveryListener iDiscoveryListener);

    void startNotifyMonitor(IDiscoveryListener iDiscoveryListener);

    void stopDiscovery();

    void stopNotifyMonitor();
}
