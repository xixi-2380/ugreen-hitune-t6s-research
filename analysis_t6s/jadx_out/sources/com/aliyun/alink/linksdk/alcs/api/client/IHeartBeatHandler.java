package com.aliyun.alink.linksdk.alcs.api.client;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IHeartBeatHandler {
    void onBeat(String str, int i3);

    void onTimeout(String str, int i3);
}
