package com.aliyun.alink.linksdk.channel.gateway.api;

import com.aliyun.alink.linksdk.cmp.core.base.ConnectState;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public enum GatewayConnectState {
    CONNECTED,
    DISCONNECTED,
    CONNECTING,
    CONNECTFAIL;

    public static GatewayConnectState toGatewayConnectState(ConnectState connectState) {
        if (connectState == ConnectState.CONNECTED) {
            return CONNECTED;
        }
        if (connectState == ConnectState.DISCONNECTED) {
            return DISCONNECTED;
        }
        return connectState == ConnectState.CONNECTING ? CONNECTING : CONNECTFAIL;
    }
}
