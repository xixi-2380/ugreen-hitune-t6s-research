package com.aliyun.alink.linksdk.channel.gateway.api.subdevice;

import com.aliyun.alink.linksdk.cmp.core.base.AMessage;
import com.aliyun.alink.linksdk.tools.AError;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface ISubDeviceConnectListener {
    String getClientId();

    Map<String, Object> getSignExtraData();

    String getSignMethod();

    String getSignValue();

    void onConnectResult(boolean z10, ISubDeviceChannel iSubDeviceChannel, AError aError);

    void onDataPush(String str, AMessage aMessage);
}
