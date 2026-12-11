package com.aliyun.alink.linksdk.cmp.connect.alcs;

import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDiscoveryConfig;
import com.aliyun.alink.linksdk.cmp.core.base.DiscoveryConfig;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AlcsDiscoveryConfig extends DiscoveryConfig {
    public int mDiscoveryStrategy;
    public List<String> mPluginIdList;
    public final int DISCOVERY_STRATEGY_LOWLATENCY = 1;
    public final int DISCOVERY_STRATEGY_LOWENERGY = 2;

    public PalDiscoveryConfig transform() {
        PalDiscoveryConfig palDiscoveryConfig = new PalDiscoveryConfig();
        palDiscoveryConfig.mDiscoveryStrategy = this.mDiscoveryStrategy;
        palDiscoveryConfig.mPluginIdList = this.mPluginIdList;
        return palDiscoveryConfig;
    }
}
