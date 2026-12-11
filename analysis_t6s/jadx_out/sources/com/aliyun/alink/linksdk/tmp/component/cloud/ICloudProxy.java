package com.aliyun.alink.linksdk.tmp.component.cloud;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface ICloudProxy {
    void queryAccessInfo(String str, ICloudProxyListener iCloudProxyListener);

    void queryDevNameFromDevId(String str, ICloudProxyListener iCloudProxyListener);

    void queryDeviceDetail(String str, ICloudProxyListener iCloudProxyListener);

    void queryProdtKeyFromProdtId(String str, ICloudProxyListener iCloudProxyListener);

    void queryProductInfo(String str, ICloudProxyListener iCloudProxyListener);

    void queryProtocolScript(String str, String str2, String str3, ICloudProxyListener iCloudProxyListener);

    void queryTslData(String str, ICloudProxyListener iCloudProxyListener);
}
