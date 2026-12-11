package com.aliyun.alink.linksdk.cmp.core.listener;

import com.aliyun.alink.linksdk.cmp.core.base.AResource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IConnectResourceRegister {
    void publishResource(AResource aResource, IBaseListener iBaseListener);

    void registerResource(AResource aResource, IResourceRequestListener iResourceRequestListener);

    void unregisterResource(AResource aResource, IBaseListener iBaseListener);
}
