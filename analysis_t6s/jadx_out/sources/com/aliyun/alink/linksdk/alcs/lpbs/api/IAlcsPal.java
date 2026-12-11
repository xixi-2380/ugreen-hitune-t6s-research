package com.aliyun.alink.linksdk.alcs.lpbs.api;

import com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalConnect;
import com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalDiscovery;
import com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalProbe;
import com.aliyun.alink.linksdk.alcs.lpbs.component.auth.IAuthProvider;
import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.ICloudChannelFactory;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalInitData;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class IAlcsPal implements IPalConnect, IPalDiscovery, IPalProbe {
    public abstract void deInitAlcs();

    public abstract void initAlcs(PalInitData palInitData);

    public abstract boolean regAuthProvider(String str, IAuthProvider iAuthProvider);

    public abstract void regCloudChannelFactory(ICloudChannelFactory iCloudChannelFactory);
}
