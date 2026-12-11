package com.aliyun.linksdk.alcs;

import com.aliyun.alink.linksdk.alcs.lpbs.data.PalRspMessage;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IClientNotify {
    void onNotify(String str, PalRspMessage palRspMessage);

    void onServerStateChange(boolean z10);
}
