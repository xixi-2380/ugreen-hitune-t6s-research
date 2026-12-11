package com.aliyun.alink.linksdk.tmp.api;

import com.aliyun.alink.linksdk.tmp.listener.IDevListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IProvision {
    void provisionInit(Object obj, IDevListener iDevListener);

    boolean setConfiData(Object obj, Object obj2, IDevListener iDevListener);

    void unInit();
}
