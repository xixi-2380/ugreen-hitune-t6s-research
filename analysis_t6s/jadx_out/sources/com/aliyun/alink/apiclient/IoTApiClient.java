package com.aliyun.alink.apiclient;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IoTApiClient {
    void deinit();

    void init(InitializeConfig initializeConfig);

    void send(CommonRequest commonRequest, IoTCallback ioTCallback);
}
