package com.aliyun.alink.linksdk.cmp.core.listener;

import com.aliyun.alink.linksdk.cmp.core.base.AMessage;
import com.aliyun.alink.linksdk.cmp.core.base.ConnectState;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IConnectNotifyListener {
    void onConnectStateChange(String str, ConnectState connectState);

    void onNotify(String str, String str2, AMessage aMessage);

    boolean shouldHandle(String str, String str2);
}
