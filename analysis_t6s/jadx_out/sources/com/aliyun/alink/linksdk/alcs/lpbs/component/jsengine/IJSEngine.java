package com.aliyun.alink.linksdk.alcs.lpbs.component.jsengine;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IJSEngine {
    public static final String PROTOCAL_TO_RAWDATA_FUNCNAME = "protocolToRawData";
    public static final String RAWDATA_TO_PROTOCAL_FUNCNAME = "rawDataToProtocol";

    byte[] protocolToRawData(String str, String str2);

    String rawDataToProtocol(String str, byte[] bArr);
}
